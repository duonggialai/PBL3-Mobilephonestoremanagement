package com.devteria.demo03.service;

import com.devteria.demo03.dto.request.UserCreationRequest;
import com.devteria.demo03.dto.request.UserUpdateRequest;
import com.devteria.demo03.entity.Users;
import com.devteria.demo03.enums.Role;
import com.devteria.demo03.exception.AppException;
import com.devteria.demo03.exception.ErrorCode;
import com.devteria.demo03.responsitory.UserReponsitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserReponsitory userReponsitory;

   // @PreAuthorize("hasRole('ADMIN')")
    public List<Users> getUsers() {
        return userReponsitory.findAll();
    }
    //@PostAuthorize("returnObject.getUsername()== authentication.name")
    public Users getUser(Long UserID) {
        return userReponsitory.findById(UserID).orElseThrow(
                () -> new RuntimeException("User not exited"));
    }

    public Users createUser(UserCreationRequest request) {
        if (userReponsitory.existsByUsername(request.getUsername())) {
            throw new RuntimeException("User not exited");
        }
        Users users = new Users();
        users.setUsername(request.getUsername());
        users.setAddress(request.getAddress());
        users.setEmail(request.getEmail());
        users.setFullname(request.getFullname());
        users.setPhonenumber(request.getPhonenumber());
        users.setPasswordhash(new BCryptPasswordEncoder().encode(request.getPasswordhash()));
        int temp= Role.CUSTOMER.getId();
        users.setRoleId(temp);
        return userReponsitory.save(users);
    }

    public Users EditUser(Long userID, UserUpdateRequest request){
        Users users = getUser(userID);
        users.setUsername(request.getUsername());
        users.setAddress(request.getAddress());
        users.setEmail(request.getEmail());
        users.setFullname(request.getFullname());
        users.setPhonenumber(request.getPhonenumber());
        if (request.getPasswordhash() != null && !request.getPasswordhash().isBlank()) {
            users.setPasswordhash(new BCryptPasswordEncoder().encode(request.getPasswordhash()));
        }
        if (SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN")) && request.getRoleid() >= 1 && request.getRoleid() <= 3) {
            users.setRoleId(request.getRoleid());
        }
        return userReponsitory.save(users);
    }
    public Users myInfor(){
        var context = SecurityContextHolder.getContext();
        String username= context.getAuthentication().getName();

        Users users= userReponsitory.findByUsername(username).orElseThrow(()
                -> new AppException(ErrorCode.USER_NOT_EXITED));
        return users;
    }

}
