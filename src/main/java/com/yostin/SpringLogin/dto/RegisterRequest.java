package com.yostin.SpringLogin.dto;

import com.yostin.SpringLogin.entity.Role;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class RegisterRequest {
    private String username;
    private String password;
    private Role role;

}
