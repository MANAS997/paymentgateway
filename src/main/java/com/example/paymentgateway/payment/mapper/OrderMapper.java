package com.example.paymentgateway.payment.mapper;

import com.example.paymentgateway.payment.dto.response.OrderResponse;
import com.example.paymentgateway.payment.entity.OrderRecord;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface OrderMapper {

    OrderResponse toResponse(OrderRecord orderRecord);
}

