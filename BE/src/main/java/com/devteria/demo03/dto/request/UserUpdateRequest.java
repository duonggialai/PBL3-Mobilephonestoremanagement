package com.devteria.demo03.dto.request;

import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserUpdateRequest {
    String username;
    String passwordhash;
    String email;
    String fullname;
    String address;
    String phonenumber;
    int roleid;
}
