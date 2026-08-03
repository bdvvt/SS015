package com.example.ss0015.models.services;

import com.example.ss0015.models.dto.req.LoginReq;
import com.example.ss0015.models.dto.req.RegisterReq;
import com.example.ss0015.models.dto.res.LoginRes;

public interface IAuthService {
    void register(RegisterReq req);
    LoginRes login(LoginReq req);
}
