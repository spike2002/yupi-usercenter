package com.hsh.backend.controller;

import com.hsh.backend.common.BaseResponse;
import com.hsh.backend.common.ResultUtils;
import com.hsh.backend.dto.UserLoginDto;
import com.hsh.backend.dto.UserRegisterDto;
import com.hsh.backend.entity.User;
import com.hsh.backend.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    final
    UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    /**
     * 用户注册
     *
     * @param userRegisterDto
     * @return
     */
    @PostMapping("/register")
    public BaseResponse<Long> userRegister(@RequestBody UserRegisterDto userRegisterDto) {
        long res = userService.userRegister(userRegisterDto);
        return ResultUtils.success(res, "用户注册成功");
    }

    @PostMapping("/login")
    public BaseResponse<User> userLogin(@RequestBody UserLoginDto userLoginDto, HttpServletRequest request) {
        User user = userService.userLogin(userLoginDto, request);
        return ResultUtils.success(user);
    }

    @PostMapping("/logout")
    public BaseResponse<Long> userLogout(HttpServletRequest request) {
        long res = userService.userLogout(request);
        return ResultUtils.success(res);
    }

    @GetMapping("/current")
    public BaseResponse<User> getCurrent(HttpServletRequest request) {
        User current = userService.getCurrent(request);
        return ResultUtils.success(current);
    }

    @GetMapping("/search")
    public BaseResponse<List<User>> searchUsers(String userAccount, HttpServletRequest request) {
        List<User> list=userService.searchUsers(userAccount,request);
        return ResultUtils.success(list);
    }

    @PostMapping("/delet")
    public BaseResponse<Long> deleteUser(@RequestBody Long id , HttpServletRequest request){
        Long res=userService.deleteUser(id,request);
        return ResultUtils.success(res);
    }
}
