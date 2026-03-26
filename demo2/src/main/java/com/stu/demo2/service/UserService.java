package com.stu.demo2.service;

import com.stu.demo2.common.Result;
import com.stu.demo2.dto.UserDTO;

public interface UserService {
    Result<String> register(UserDTO userDTO);
    Result<String> login(UserDTO userDTO);
}