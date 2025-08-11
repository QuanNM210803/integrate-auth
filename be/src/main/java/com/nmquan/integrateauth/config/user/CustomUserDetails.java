package com.nmquan.integrateauth.config.user;

import com.nmquan.integrateauth.entity.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;

import java.util.Collection;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class CustomUserDetails implements UserDetails, OAuth2User {

    private Long id;
    private String email;
    private String password;
    private Collection<? extends GrantedAuthority> authorities;
    private Map<String, Object> attributes; // dùng cho Google OAuth2
    private String provider;

    public CustomUserDetails(User user, Map<String, Object> attributes) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.password = user.getPassword();
        this.provider = user.getProvider();
        this.authorities = Stream.of("ADMIN", "USER")
                .map(role -> (GrantedAuthority) () -> role)
                .collect(Collectors.toList());;
        this.attributes = attributes;
    }

    // ===== UserDetails =====
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    // ===== OAuth2User =====
    @Override
    public Map<String, Object> getAttributes() {
        return attributes;
    }

    @Override
    public String getName() {
        return String.valueOf(id); // hoặc email, tùy nhu cầu
    }

    // ===== Getter tùy chọn =====
    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public String getProvider() {
        return provider;
    }
}
