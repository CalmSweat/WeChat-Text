package cn.xhm.mapper;

import cn.xhm.pojo.User;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
* @author hou
* @description 针对表【user(用户表)】的数据库操作Mapper
* @createDate 2026-02-27 10:06:52
* @Entity cn.xhm.pojo.User
*/
public interface UserMapper {

    List<User> findLike(User user);
    List<User> findLike2(User user);
    int update1(User user);
    int insert1(@Param("list") List<User> userList);
    List<User> selectByPhoneInt(@Param("list") List<String> phoneList);

}




