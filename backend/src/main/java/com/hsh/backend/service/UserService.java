package com.hsh.backend.service;

import com.hsh.backend.dto.UserLoginDto;
import com.hsh.backend.dto.UserRegisterDto;
import com.hsh.backend.entity.User;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;

/**
 * @author 24496
 * @description 针对表【user(用户)】的数据库操作Service
 * @createDate 2026-01-16 08:46:17
 */
public interface UserService {

    long userRegister(UserRegisterDto userRegisterDto);

    User userLogin(UserLoginDto userLoginDto, HttpServletRequest request);

    long userLogout(HttpServletRequest request);

    User getCurrent(HttpServletRequest request);

    List<User> searchUsers(String userAccount, HttpServletRequest request);

    Long deleteUser(Long id, HttpServletRequest request);
}
