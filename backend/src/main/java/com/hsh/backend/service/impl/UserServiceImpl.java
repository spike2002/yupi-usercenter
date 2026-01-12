package com.hsh.backend.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.hsh.backend.domain.User;
import com.hsh.backend.service.UserService;
import com.hsh.backend.mapper.UserMapper;
import org.springframework.stereotype.Service;

/**
* @author 24496
* @description 针对表【user(用户)】的数据库操作Service实现
* @createDate 2026-01-09 18:45:59
*/
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User>
    implements UserService{

}




