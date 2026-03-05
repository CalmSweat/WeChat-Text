package cn.xhm.pojo;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class Student {
    @Valid
    @NotBlank
    @Size(min = 2,max = 6)
    private String username;
    @Max(100)@Min(14)
    private Integer age;
    @NotBlank @Pattern(regexp = "^1[23658][0-9]{9}$")
    private String phone;
}
