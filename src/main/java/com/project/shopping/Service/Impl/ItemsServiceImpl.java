package com.project.shopping.Service.Impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.project.shopping.Entity.Items;
import com.project.shopping.Mapper.ItemsMapper;
import com.project.shopping.Service.ItemsService;
import org.springframework.stereotype.Service;

@Service
public class ItemsServiceImpl extends ServiceImpl<ItemsMapper, Items> implements ItemsService {
}
