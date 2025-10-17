package com.example.jwtcustomauth.provider;

import org.springframework.security.authentication.*;
import org.springframework.security.core.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CustomAuthProvider implements AuthenticationProvider {

    @Override
    public Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();

        if ("admin".equals(username) && "admin123".equals(password)) {
            return new UsernamePasswordAuthenticationToken(username, password,
                    List.of(new SimpleGrantedAuthority("ROLE_ADMIN")));
        } else if ("user".equals(username) && "user123".equals(password)) {
            return new UsernamePasswordAuthenticationToken(username, password,
                    List.of(new SimpleGrantedAuthority("ROLE_USER")));
        }
        throw new BadCredentialsException("Invalid username or password!");
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }
}
