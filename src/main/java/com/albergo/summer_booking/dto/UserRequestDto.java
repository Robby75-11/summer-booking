package com.albergo.summer_booking.dto;

import com.albergo.summer_booking.enumeration.Role;
import lombok.Data;

@Data
public class UserRequestDto {
    private String nome;
    private String cognome;
    private String email;
    private String telefono;
    private String username;
    private String password;
}
