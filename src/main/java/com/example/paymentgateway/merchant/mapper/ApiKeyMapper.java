package com.example.paymentgateway.merchant.mapper;

import com.example.paymentgateway.merchant.dto.response.ApiKeyCreateResponse;
import com.example.paymentgateway.merchant.dto.response.ApiKeyResponse;
import com.example.paymentgateway.merchant.entity.ApiKey;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApiKeyMapper {

    ApiKeyCreateResponse toCreateResponse(ApiKey apiKey);

    List<ApiKeyResponse> toResponseList(List<ApiKey> apiKeyList);
}
