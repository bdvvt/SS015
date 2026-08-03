package com.example.ss0015.models.services;

import com.example.ss0015.models.dto.req.UserReq;
import com.example.ss0015.models.dto.res.UserRes;
import com.example.ss0015.models.entities.User;

import java.util.List;

public interface IUserService {
    User createUser(UserReq req);
    User updateUser(Long id, UserReq req);
    User findById(Long id);
    List<User> findAll();
    void deleteUser(Long id);
}
