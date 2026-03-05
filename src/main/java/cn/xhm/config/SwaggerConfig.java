package cn.xhm.config;


import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    // 自定义接口文档的基础信息
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("接口文档")
                        .version("1.0.0")
                        .description("所有业务接口")
                        .contact(new Contact() // 联系人信息
                                .name("摆烂也要钱")
                                .email("tech@example.com")
                                .url("https://example.com")));
    }
}