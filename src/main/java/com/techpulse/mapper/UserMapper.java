package com.techpulse.mapper;

import com.techpulse.entity.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserMapper {

    @Insert("""
                  insert into Users (name, email) values (#{name}, #{email})
            """)
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    @Select("""
                    select id, name, email from Users where id = #{id}
            """)
    User findById(Long id);


    @Select("""    
                select id, name, email from Users
            """)
    List<User> findAll();


    @Update("""
                update Users set name = #{name}, email = #{email} where id = #{id}
            """)
    int update(User user);


    @Delete("""
                delete from Users where id = #{id}
            """)
    int deleteById(Long id);
}
