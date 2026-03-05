package cn.xhm.web;

import cn.xhm.vo.R;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(Exception .class)
    public R error(Exception e){
        return R.error(500,e.getMessage());
    }
}
