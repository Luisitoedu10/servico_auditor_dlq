package com.trabalho.arquitetura.infrastructure.adapters.in.messaging.mapper;

import java.util.ArrayList;
import java.util.List;

import com.trabalho.arquitetura.core.domain.bo.OrderItemBo;
import com.trabalho.arquitetura.infrastructure.adapters.in.messaging.dto.OrderItemDto;

public class ErroDtoMapper {
    
    private ErroDtoMapper() {
    }

    public static List<OrderItemBo> toOrderItemBoList(List<OrderItemDto> dtoList) {
        List<OrderItemBo> boList = new ArrayList<>();
        
        if (dtoList != null) {
            
            for (OrderItemDto dto : dtoList) {
                OrderItemBo bo = new OrderItemBo();
                
                bo.setSku(dto.getSku());
                bo.setAmount(dto.getAmount());
                
                boList.add(bo);
            }
        }
        
        return boList;
    }
}