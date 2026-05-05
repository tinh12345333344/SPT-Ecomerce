package com.springboot.SPT.Ecomerce.service;

import com.springboot.SPT.Ecomerce.dto.LoginRequest;
import com.springboot.SPT.Ecomerce.dto.Response;
import com.springboot.SPT.Ecomerce.dto.UserDto;

public interface UserService {
    Response registerUser(UserDto registrationRequest);
    Response loginUser(LoginRequest loginRequest);
    Response getMyInfo(String email);
}
