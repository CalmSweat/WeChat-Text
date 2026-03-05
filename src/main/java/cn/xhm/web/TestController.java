package cn.xhm.web;

import cn.xhm.pojo.Student;
import cn.xhm.vo.R;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class TestController {

    @RequestMapping("/test1")
    public R test1(@Validated @NotBlank String username, @Email String email){
        System.out.println(1/0);
        System.out.println(username+"---"+email);
        return R.ok();
    }

    @RequestMapping("/test2")
    public R test2(@Valid Student student){
        System.out.println(student);
        return R.ok();
    }

//    只针对当前类的方法有效
//    @ExceptionHandler(Exception.class)
//    public R error(Exception e){
//        return R.error(500,e.getMessage());
//    }
}
