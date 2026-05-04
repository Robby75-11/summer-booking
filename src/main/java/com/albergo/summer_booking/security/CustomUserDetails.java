package com.albergo.summer_booking.security;

import com.albergo.summer_booking.model.User;
import org.springframework.security.core.*;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {

    private final User user;

    public CustomUserDetails(User user) {
        this.user = user;
    }

    // 🔐 RUOLI
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(() -> "ROLE_" + user.getRole());
    }

    // 🔑 PASSWORD
    @Override
    public String getPassword() {
        return user.getPassword();
    }

    // 👤 USERNAME (email nel tuo caso)
    @Override
    public String getUsername() {
        return user.getEmail();
    }

    // 👇 sempre true nei progetti base
    @Override public boolean isAccountNonExpired() { return true; }
    @Override public boolean isAccountNonLocked() { return true; }
    @Override public boolean isCredentialsNonExpired() { return true; }
    @Override public boolean isEnabled() { return true; }
}