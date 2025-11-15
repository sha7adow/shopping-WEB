package com.leshop.shopping.Dao.sign;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface SignUp_interface {
    @Insert("insert into user(username,passwor,created_at) values(#{username},#{password},NOW())")
    int signUp(String username,String password);

}
