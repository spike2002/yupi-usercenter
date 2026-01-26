package com.hsh.backend.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.hsh.backend.entity.User;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 24496
* @description 针对表【user(用户)】的数据库操作Mapper
* @createDate 2026-01-16 08:46:17
* @Entity .generate.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




