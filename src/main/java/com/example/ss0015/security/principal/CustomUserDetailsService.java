package com.example.ss0015.security.principal;

import com.example.ss0015.models.entities.User;
import com.example.ss0015.models.repositories.IUserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {
    private final IUserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));
        CustomUserDetails customUserDetails =  CustomUserDetails.builder()
                .user(user)
                .authorities(
                        user.getRoles().stream()
                                .map(role ->
                                        new SimpleGrantedAuthority(role.getRoleName().name()))
                                .toList()
                )
                .build();
        return customUserDetails;
    }
}
