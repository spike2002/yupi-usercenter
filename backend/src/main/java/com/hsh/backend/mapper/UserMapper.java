package com.hsh.backend.mapper;

import com.hsh.backend.domain.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

/**
* @author 24496
* @description 针对表【user(用户)】的数据库操作Mapper
* @createDate 2026-01-09 18:45:59
* @Entity com.hsh.backend.generate.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

}




