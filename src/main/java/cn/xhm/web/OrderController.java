package cn.xhm.web;

import cn.xhm.mapper.OrderMapper;
import cn.xhm.vo.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderMapper orderMapper;

    @RequestMapping("/findAll")
    public R findAll(){
        System.out.println("1");
        return R.ok(orderMapper.findAll());
    }
}
