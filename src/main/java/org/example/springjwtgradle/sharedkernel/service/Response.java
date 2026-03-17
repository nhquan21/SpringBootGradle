package org.example.springjwtgradle.sharedkernel.service;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Response <T>{
    private int code;
    private String message;
    private T data;

    public static <T> Response<T> success(T data) {
        Response<T> r = new Response<>();
        r.setCode(HttpStatus.OK.value());
        r.setMessage("OK");
        r.setData(data);
        return r;
    }


    public static <T> Response<T> created(T data) {
        Response<T> r = new Response<>();
        r.setCode(201);
        r.setMessage("Created");
        r.setData(data);
        return r;
    }

    public static <T> Response<T> badRequest(String message) {
        Response<T> r = new Response<>();
        r.setCode(400);
        r.setMessage(message);
        r.setData(null);
        return r;
    }

    public static <T> Response<T> notFound(String message) {
        Response<T> r = new Response<>();
        r.setCode(404);
        r.setMessage(message);
        r.setData(null);
        return r;
    }

    public static <T> Response<T> serverError(String message) {
        Response<T> r = new Response<>();
        r.setCode(500);
        r.setMessage(message);
        r.setData(null);
        return r;
    }
}
