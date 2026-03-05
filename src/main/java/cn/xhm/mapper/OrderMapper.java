package cn.xhm.mapper;

import cn.xhm.pojo.Order;

import java.util.List;

/**
* @author hou
* @description 针对表【order(订单表)】的数据库操作Mapper
* @createDate 2026-02-27 10:08:01
* @Entity cn.xhm.pojo.Order
*/
public interface OrderMapper {
    List<Order> findAll();
}




