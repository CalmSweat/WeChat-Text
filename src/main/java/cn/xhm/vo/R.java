package cn.xhm.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class R {
    private Integer code;
    private String msg;
    private Object data;

    public static R ok(){
        return new R(200,"成功",null);
    }

    public static R ok(Object data){
        return new R(200,"ok",data);
    }

    public static R error(){
        return new R(-1,"error",null);
    }

    public static R error(Integer code,String msg){
        return new R(code,msg,null);
    }

}
