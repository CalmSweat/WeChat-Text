package cn.xhm.pojo;

import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

/**
 * 订单项表
 * @TableName order_item
 */
@Data
public class OrderItem implements Serializable {
    /**
     * 订单项ID
     */
    private Long id;

    /**
     * 关联订单ID
     */
    private Long orderId;

    /**
     * 商品名称
     */
    private String productName;

    /**
     * 商品单价
     */
    private BigDecimal price;

    /**
     * 购买数量
     */
    private Integer quantity;

    private static final long serialVersionUID = 1L;
}