package com.personal.website.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.personal.website.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
