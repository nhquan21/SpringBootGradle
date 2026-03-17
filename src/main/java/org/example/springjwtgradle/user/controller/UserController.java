package org.example.springjwtgradle.user.controller;

import jakarta.validation.Valid;
import org.example.springjwtgradle.sharedkernel.service.Response;
import org.example.springjwtgradle.user.application.UserService;
import org.example.springjwtgradle.user.application.dto.OtpInfo;
import org.example.springjwtgradle.user.application.dto.UserRequest;
import org.example.springjwtgradle.user.application.dto.UserResponse;
import org.example.springjwtgradle.user.domain.User;
import org.example.springjwtgradle.user.repository.JpaUserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/user")
public class UserController {
    private UserService userService;
    private JpaUserRepository jpaUserRepository;

    @PostMapping("/login")
    public ResponseEntity<Response<String>> login(@Valid @RequestBody UserRequest otp) {
        Response<String> response = userService.login(otp);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Response<UserResponse>> verifyOtp(
            @RequestBody OtpInfo otp) {

        String otpInput = otp.getOtp();
        Response<UserResponse> result = userService.verifyOtp(otpInput);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/sign-in-with-token")
    public ResponseEntity<Response<UserResponse>> signInWithToken(@RequestParam
                                                                  String accessToken
    ){
        Response<UserResponse> response = userService.tokenToUser(accessToken);
        return ResponseEntity.ok(response);
    }

}
