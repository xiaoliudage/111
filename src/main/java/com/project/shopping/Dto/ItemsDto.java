package com.project.shopping.Dto;


import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ItemsDto {

    @TableId(value = "item_id",type = IdType.AUTO)
    private Long itemId;          // 商品ID
    private Long userId;          // 发布者ID
    private String title;         // 商品标题
    private String description;   // 商品描述
    private BigDecimal price;    // 现金价格
    private String wantItems;     // 想交换的物品描述
    private BigDecimal latitude;  // 纬度
    private BigDecimal longitude; // 经度
}
