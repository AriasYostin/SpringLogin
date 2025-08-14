package com.yostin.SpringLogin.dto;

import com.yostin.SpringLogin.entity.Role;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class JwtResponse {

    public String token;
    public Role role;
}
