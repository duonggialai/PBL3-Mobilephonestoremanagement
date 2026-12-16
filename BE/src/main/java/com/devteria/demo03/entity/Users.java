package com.devteria.demo03.entity;

import com.devteria.demo03.enums.Role;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.Email;
import lombok.*;
import lombok.experimental.FieldDefaults;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;
    String username;
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    String passwordhash;
    @Email
    String email;
    String fullname;
    String address;
    String phonenumber;
    @Column(name = "roleid")
    private int roleId;

    public Role getRole() {
        return Role.fromId(this.roleId);
    }
}
