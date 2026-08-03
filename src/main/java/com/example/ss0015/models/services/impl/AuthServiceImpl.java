package com.example.ss0015.models.services.impl;//package com.example.ss015.models.services.impl;

import com.example.ss0015.exceptions.AuthException;
import com.example.ss0015.exceptions.NotFoundException;
import com.example.ss0015.models.constants.RoleName;
import com.example.ss0015.models.dto.req.LoginReq;
import com.example.ss0015.models.dto.req.RegisterReq;
import com.example.ss0015.models.dto.res.LoginRes;
import com.example.ss0015.models.entities.Role;
import com.example.ss0015.models.entities.User;
import com.example.ss0015.models.repositories.IRoleRepository;
import com.example.ss0015.models.repositories.IUserRepository;
import com.example.ss0015.models.services.IAuthService;
import com.example.ss0015.security.jwt.JWTUtils;
import com.example.ss0015.security.principal.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements IAuthService {
    private final IUserRepository userRepository;
    private final IRoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager manager;
    private final JWTUtils jwtUtils;

    @Override
    public LoginRes login(LoginReq req) {
        Authentication authentication;
        try {
            authentication = manager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword())
            );
        } catch (AuthenticationException e) {
            throw new AuthException("Email or password is incorrect");
        }

        SecurityContextHolder.getContext().setAuthentication(authentication);

        CustomUserDetails userDetails = (CustomUserDetails) authentication.getPrincipal();

        return LoginRes.builder()
                .accessToken(jwtUtils.generateToken(userDetails.getUsername()))
                .roles(
                        userDetails.getUser().getRoles()
                                .stream().map(role -> role.getRoleName().name())
                                .collect(Collectors.toSet())
                )
                .build();
    }

    @Override
    public void register(RegisterReq req) {
        Set<Role> roles = new HashSet<>();
        roles.add(
                roleRepository.findByRoleName(RoleName.ROLE_USER)
                        .orElseThrow(() -> new NotFoundException("Role not found"))
        );
        User user = User.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .roles(roles)
                .build();

        userRepository.save(user);

    }
}
