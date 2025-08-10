package com.project.shopping.Controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.project.shopping.Dto.ItemsDto;
import com.project.shopping.Entity.Items;
import com.project.shopping.Service.ItemsService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/shop")
@RequiredArgsConstructor
public class Shopcontroller {

    @Autowired
    private ItemsService itemsService;

    /**
     * 新增货物
     * */
    @PostMapping("/add")
    public ItemsDto addshop (@RequestBody ItemsDto itemsDto){
        Items items = new Items();
        items.setUserId(itemsDto.getUserId());
        items.setTitle(itemsDto.getTitle());
        items.setDescription(itemsDto.getDescription());
        items.setPrice(itemsDto.getPrice());
        items.setWantItems(itemsDto.getWantItems());
        items.setLatitude(itemsDto.getLatitude());
        items.setLongitude(itemsDto.getLongitude());
        itemsService.save(items);
        return itemsDto;
    }

    /**
     * 首页获取所有货物
     * */
    @GetMapping("/getAll")
    public Map<String, Object> getAll(@RequestParam int page, @RequestParam int pageSize){
        // 创建分页对象，MyBatis-Plus页码从1开始
        IPage<Items> itemsPage = new Page<>(page, pageSize);
        // 执行分页查询
        itemsService.page(itemsPage);

        // 转换分页数据为DTO
        List<ItemsDto> dtoList = itemsPage.getRecords().stream().map(items -> {
            ItemsDto itemsDto = new ItemsDto();
            BeanUtils.copyProperties(items, itemsDto);
            return itemsDto;
        }).collect(Collectors.toList());

        // 4. 返回分页结果（包含数据列表和分页信息）
        Map<String, Object> result = new HashMap<>();
        result.put("items", dtoList);               // 当前页数据
        result.put("total", itemsPage.getTotal());  // 总记录数
        result.put("pages", itemsPage.getPages());  // 总页数
        result.put("current", itemsPage.getCurrent()); // 当前页码
        result.put("size", itemsPage.getSize());    // 每页条数

        return result;
    }

    /**
     * 根据id获得货物详细信息
     * */
    @GetMapping("/getById")
    public ItemsDto getById(@RequestParam int itemId){
        LambdaQueryWrapper<Items> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(Items::getItemId,itemId);
        Items item = itemsService.getOne(queryWrapper);
        ItemsDto itemsDto = new ItemsDto();
        BeanUtils.copyProperties(item,itemsDto);
        return itemsDto;

    }


}
