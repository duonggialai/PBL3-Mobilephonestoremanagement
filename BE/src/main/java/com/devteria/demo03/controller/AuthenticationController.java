package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.AuthenticationRequest;
import com.devteria.demo03.dto.request.IntrospectRequest;
import com.devteria.demo03.dto.response.AuthenticationResponse;
import com.devteria.demo03.dto.response.IntrospectResponse;
import com.devteria.demo03.service.AuthenticationService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@Slf4j
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class AuthenticationController {
    AuthenticationService authenticationService;

    @PostMapping("/log-in")
    ApiResponse<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request){
        var result=authenticationService.authenticate(request);
        return ApiResponse.<AuthenticationResponse>builder()
                .result(result)
                .build();
    }

    @PostMapping("/introspect")
    public ResponseEntity<IntrospectResponse> introspect(
            @RequestHeader(value = "Authorization", required = false) String authorizationHeader,
            @RequestBody(required = false) IntrospectRequest request
    ) {
        try {
            String token = null;

            if (request != null && request.getToken() != null) {
                token = request.getToken();
            } else if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
                token = authorizationHeader.replace("Bearer ", "");
            }

            if (token == null) {
                throw new IllegalArgumentException("Token is missing");
            }

            var response = authenticationService.introspect(new IntrospectRequest(token));
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            log.error("Lỗi khi introspect: ", e);
            return ResponseEntity.status(500).body(IntrospectResponse.builder().Valid(false).build());
        }
    }




}
