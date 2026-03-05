package cn.xhm;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan(basePackages = "cn.xhm.mapper")
public class Mybatis03Application {

    public static void main(String[] args) {
        SpringApplication.run(Mybatis03Application.class, args);
    }

}
