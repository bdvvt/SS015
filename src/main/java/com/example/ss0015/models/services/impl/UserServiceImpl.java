package com.example.ss0015.models.services.impl;

import com.example.ss0015.exceptions.NotFoundException;
import com.example.ss0015.models.dto.req.UserReq;
import com.example.ss0015.models.entities.User;
import com.example.ss0015.models.repositories.IRoleRepository;
import com.example.ss0015.models.repositories.IUserRepository;
import com.example.ss0015.models.services.IUserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService {
    private final IUserRepository userRepository;
    private final IRoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User createUser(UserReq req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email đã được sử dụng");
        }
        log.info("Saving new User entity to database for email: {}", req.getEmail());
        User user = User.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .phone(req.getPhone())
                .roles(req.getRoles())
                .build();
        return userRepository.save(user);
    }

    @Override
    public void deleteUser(Long id) {
        log.info("Deleting user record with ID: {}", id);
        User deleteUser = userRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
        userRepository.delete(deleteUser);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
    }

    @Override
    public User updateUser(Long id, UserReq req) {
        if (userRepository.findByEmail(req.getEmail()).isPresent()) {
            throw new RuntimeException("Email đã được sử dụng");
        }
        User updateUser = userRepository.findById(id).orElseThrow(() -> new NotFoundException("Not found id " + id));
        log.info("Updating user record with ID: {}", id);
        updateUser.setEmail(req.getEmail());
        updateUser.setPhone(req.getPhone());
        updateUser.setRoles(req.getRoles());
        return userRepository.save(updateUser);
    }
}
