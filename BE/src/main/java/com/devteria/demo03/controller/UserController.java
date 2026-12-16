package com.devteria.demo03.controller;

import com.devteria.demo03.dto.request.ApiResponse;
import com.devteria.demo03.dto.request.UserCreationRequest;
import com.devteria.demo03.dto.request.UserUpdateRequest;
import com.devteria.demo03.entity.Users;
import com.devteria.demo03.service.UserService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping
    public List<Users> getUsers() {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        List<String> roles = authentication.getAuthorities()
                .stream()
                .map(GrantedAuthority::getAuthority)
                .toList();
        return userService.getUsers();
    }

    @GetMapping("/{userId}")
    public Users getUser(@PathVariable Long userId) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();
        String role = authentication.getAuthorities()
                .stream()
                .findFirst()
                .map(GrantedAuthority::getAuthority)
                .orElse("NO_ROLE");
        return userService.getUser(userId);
    }

    @GetMapping("/myInfor")
    public Users myInfor(){
        return userService.myInfor();
    }

    @PutMapping("/{userID}")
    Users EditUser(@PathVariable Long userID, @RequestBody UserUpdateRequest request) {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        Users target = userService.getUser(userID);
        if (!authentication.getAuthorities().stream().anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"))
                && !target.getUsername().equals(authentication.getName()))
            throw new org.springframework.security.access.AccessDeniedException("Cannot edit another user");
        return userService.EditUser(userID, request);
    }

    @PostMapping
    ApiResponse<Users> createUser(@RequestBody @Valid UserCreationRequest request){
        Users user = userService.createUser(request);
        return new ApiResponse<>(1000, "Thành công", user);
    }

}
