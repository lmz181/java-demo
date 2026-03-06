package com.example.mall.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体类
 */
@Data
@TableName("orders")
public class Order {
    @TableId(type = IdType.AUTO)
    private Long id;
    private Long userId;
    private String orderNumber;
    private BigDecimal totalPrice;
    private String orderStatus; // 订单状态：pending, paid, shipped, delivered, cancelled
    private String paymentMethod;
    private Long addressId;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
