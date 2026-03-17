package org.example.springjwtgradle.user.application;

import lombok.RequiredArgsConstructor;
import org.example.springjwtgradle.infrastructure.config.EmailConfig;
import org.example.springjwtgradle.infrastructure.config.KafkaProducerService;
import org.example.springjwtgradle.infrastructure.security.JwtTokenProvider;
import org.example.springjwtgradle.sharedkernel.service.Response;
import org.example.springjwtgradle.user.application.dto.AuthEventMessage;
import org.example.springjwtgradle.user.application.dto.OtpInfo;
import org.example.springjwtgradle.user.application.dto.UserRequest;
import org.example.springjwtgradle.user.application.dto.UserResponse;
import org.example.springjwtgradle.user.domain.User;
import org.example.springjwtgradle.user.mapper.UserMapper;
import org.example.springjwtgradle.user.repository.JpaUserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;

@Service
@RequiredArgsConstructor
public class UserService {
    private final JwtTokenProvider jwtTokenProvider;
    private final JpaUserRepository jpaUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final EmailConfig emailConfig;
    Map<String, OtpInfo> otpStorage = new HashMap<>();
    KafkaProducerService  kafkaProducerService;

    @Transactional
    public Response<UserResponse> register(User user) {
        List<User> list = jpaUserRepository.findAll();
        Optional<String> optional = list.stream().filter(u -> u.getEmail().equals(user.getEmail())).map(User::getEmail).findFirst();
        if (optional.isPresent()) {
            return Response.notFound("User with email " + user.getEmail() + " already exists");
        }
        try {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            User save =  jpaUserRepository.save(user);
            UserResponse userResponse = userMapper.toUserResponse(save);
            return Response.created(userResponse);
        }catch (Exception e){
            return Response.notFound("User with email " + user.getEmail() + " not found");
        }
    }

    @Transactional(readOnly = true)
    public Response<String> login(UserRequest userRequest) {
        return jpaUserRepository.findAll().stream().filter( user -> user.getEmail().equals(userRequest.email()))
                .findFirst()
                .map(user -> {
                    if (!passwordEncoder.matches(userRequest.email(),user.getEmail())){
                        return  Response.<String>badRequest("Password is incorrect");
                    }
                    String otp = emailConfig.sendOtpEmail((userRequest.email()));
                    otpStorage.put(userRequest.email(),new OtpInfo(otp));
                    return Response.success("The OTP has been sent to your email, please check your account.\n");
                }).orElse(Response.badRequest("Email Not Found"));
    }

    @Transactional
    public Response<UserResponse> verifyOtp(String otpInput){
        String email = otpStorage.entrySet().stream()
                .filter(entry -> entry.getValue().getOtp().equals(otpInput))
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(null);
        if (email == null) {
            return Response.notFound("OTP does not merge");
        }
        OtpInfo otp = otpStorage.get(email);
        if (otp == null || otp.isExpired()) {
            otpStorage.remove(email);
            return Response.notFound("The OTP has expired, please request a new code.");
        }
        if (!otp.getOtp().equals(otpInput)){
            return Response.notFound("OTP wrong");
        }
        otpStorage.remove(email);

        User user = jpaUserRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User Not Found"));

        String token = jwtTokenProvider.createToken(user.getEmail());

        UserResponse response = new UserResponse(user.getPublicId(),user.getEmp());

        AuthEventMessage event = new AuthEventMessage("Login in Success",token);
        kafkaProducerService.sendAuthResponse(event);

        return Response.success(response);
    }

    @Transactional
    public Response<UserResponse> tokenToUser(String token){
        UUID publicId = jwtTokenProvider.getPublicIdFromToken(token);
        System.out.println("PublicId : " + publicId);
        User user = jpaUserRepository.findByPublicId(publicId)
                .orElseThrow(() -> new RuntimeException("User not found for token"));
        UserResponse response = new UserResponse(
                user.getPublicId(),user.getEmp()
        );
        return Response.success(response);
    }

//    @Transactional
//    public Response<UserResponse> updateUser(String token,UserResponse user){
//
//    }
}
