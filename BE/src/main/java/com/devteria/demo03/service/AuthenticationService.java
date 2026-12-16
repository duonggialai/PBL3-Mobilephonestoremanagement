package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.AuthenticationRequest;
import com.devteria.demo03.dto.request.IntrospectRequest;
import com.devteria.demo03.dto.response.AuthenticationResponse;
import com.devteria.demo03.dto.response.IntrospectResponse;
import com.devteria.demo03.entity.Users;
import com.devteria.demo03.enums.Role;
import com.devteria.demo03.exception.AppException;
import com.devteria.demo03.exception.ErrorCode;
import com.devteria.demo03.responsitory.UserReponsitory;
import com.nimbusds.jose.*;
import com.nimbusds.jose.crypto.MACSigner;
import com.nimbusds.jose.crypto.MACVerifier;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.experimental.NonFinal;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.text.ParseException;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Slf4j
@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
public class AuthenticationService {
    UserReponsitory userReponsitory;
    @NonFinal

    protected static final String SIGNER_KEY=System.getenv("JWT_SIGNER_KEY");
    public IntrospectResponse introspect(IntrospectRequest request) throws JOSEException, ParseException {
        var token = request.getToken();
        JWSVerifier verifier= new MACVerifier(SIGNER_KEY.getBytes());

        SignedJWT signedJWT = SignedJWT.parse(token);

        Date exprityTime = signedJWT.getJWTClaimsSet().getExpirationTime();
        log.info("Thoi gian het token:{}",exprityTime);
        var verified = signedJWT.verify(verifier);
        log.info("Thoi gian verified  {}", verified);

        log.info("Thời gian hết token (exp): {}", exprityTime);
        log.info("Thời gian hiện tại     : {}", new Date());


        return  IntrospectResponse.builder()
                .Valid(verified&&exprityTime.after(new Date()))
                .build();
    }
    public AuthenticationResponse authenticate(AuthenticationRequest request){
        var user = userReponsitory.findByUsername(request.getUsername()).orElseThrow(()
                ->new AppException(ErrorCode.USER_NOT_EXITED));
        String savedPassword = user.getPasswordhash();
        boolean authenticated = savedPassword != null &&
                (savedPassword.startsWith("$2")
                        ? new BCryptPasswordEncoder().matches(request.getPassword(), savedPassword)
                        : request.getPassword().equals(savedPassword));

        if (!authenticated)
            throw new AppException(ErrorCode.AUTHENTICATED);

        // Upgrade existing plain-text passwords after a successful login.
        if (!savedPassword.startsWith("$2")) {
            user.setPasswordhash(new BCryptPasswordEncoder().encode(request.getPassword()));
            userReponsitory.save(user);
        }

        var token= generateToken(user);
        return AuthenticationResponse.builder()
                .token(token)
                .authenticated(true)
                .build();


    }

    private String generateToken(Users users){
        JWSHeader header= new JWSHeader(JWSAlgorithm.HS512);

        JWTClaimsSet jwtClaimsSet= new JWTClaimsSet.Builder()
                .subject(users.getUsername())
                .issuer("devteria.com")
                .issueTime(new Date())
                .expirationTime(Date.from(Instant.now().plus(1, ChronoUnit.HOURS)))  // ✅ Sửa ở đây
                .claim("role", Role.fromId(users.getRoleId()).name())
                .build();

        Instant expiry = Instant.now().plus(1, ChronoUnit.HOURS);
        log.info("Token sẽ hết hạn lúc (UTC): {}", expiry);
        log.info("Token sẽ hết hạn lúc (Local): {}", Date.from(expiry));


        Payload payload= new Payload(jwtClaimsSet.toJSONObject());

        JWSObject jwsObject= new JWSObject(header,payload);

        try {
            jwsObject.sign(new MACSigner(SIGNER_KEY.getBytes()));
            return jwsObject.serialize();
        } catch (JOSEException e) {
            log.error("Can not create:",e);
            throw new RuntimeException(e);
        }
    }

}
