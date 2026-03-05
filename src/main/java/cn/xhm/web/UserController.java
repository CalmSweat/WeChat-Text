package cn.xhm.web;

import cn.xhm.mapper.UserMapper;
import cn.xhm.pojo.User;
import cn.xhm.vo.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserMapper userMapper;

    @RequestMapping("/findLike")
    public R findLike(User user){
        return R.ok(userMapper.findLike(user));
    }

    @RequestMapping("/findLike2")
    public R findLike2(User user){
        return R.ok(userMapper.findLike2(user));
    }

    @RequestMapping("/update1")
    public R update1(User user){
        return R.ok(userMapper.update1(user));
    }

    @RequestMapping("/insert1")
    public R insert1(@RequestBody List<User> userList){
        return R.ok(userMapper.insert1(userList));
    }

    @RequestMapping("/sbp")
    public R selectByPhoneInt(@RequestBody List<String> list){
        return R.ok(userMapper.selectByPhoneInt(list));
    }
}
