package com.example.merchant_service.mapper;

import com.example.merchant_service.dto.response.ApiKeyCreateResponse;
import com.example.merchant_service.dto.response.ApiKeyResponse;
import com.example.merchant_service.entity.ApiKey;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ApiKeyMapper {

    ApiKeyCreateResponse toCreateResponse(ApiKey apiKey);

    List<ApiKeyResponse> toResponseList(List<ApiKey> apiKeyList);
}

//implicit mapping : when field name is same in source and target
//explicit mapping: @mapping: when the field name is different in source and target file.
