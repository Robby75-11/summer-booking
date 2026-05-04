package com.albergo.summer_booking.dto;

import com.albergo.summer_booking.enumeration.Role;
import lombok.Data;

@Data
public class UserResponseDto {
    private Long id;
    private String nome;
    private String cognome;
    private String email;
    private String username;
    private Role role;

}
