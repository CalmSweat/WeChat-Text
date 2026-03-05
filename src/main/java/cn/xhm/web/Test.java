package cn.xhm.web;

import cn.xhm.mapper.UserMapper;
import cn.xhm.pojo.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.Reader;
import java.util.List;

public class Test {
    public static void main(String[] args) throws IOException {
        //一、读取mybatis配置文件
        Reader reader = Resources.getResourceAsReader("mybatis-config.xml");
        //二、创建sqlSessionFactory工厂
        SqlSessionFactory Factory=new SqlSessionFactoryBuilder().build(reader);
        //三、从工厂中获取开启sqlSession会话
        SqlSession session=Factory.openSession();
        //四、生成mapper接口
        UserMapper userMapper=session.getMapper(UserMapper.class);
        //五、调用mapper接口中的方法
        List<User> list=userMapper.findLike(new User());
        System.out.println(list);
        session.close();

        //清除缓存
//        session.clearCache();

        //三、从工厂中获取开启sqlSession会话
        SqlSession session2=Factory.openSession();
        //四、生成mapper接口
        UserMapper userMapper2=session2.getMapper(UserMapper.class);
        //五、调用mapper接口中的方法
        List<User> list2=userMapper2.findLike(new User());
        System.out.println(list2);
        session2.close();


        //三、从工厂中获取开启sqlSession会话
        SqlSession session3=Factory.openSession();
        //四、生成mapper接口
        UserMapper userMapper3=session3.getMapper(UserMapper.class);
        //五、调用mapper接口中的方法
        List<User> list3=userMapper3.findLike(new User());
        System.out.println(list3);

        //六、提交事务
//        session.commit();
        //七、关闭连接
        session3.close();
    }
}
