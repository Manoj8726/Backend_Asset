package com.example.demo.mapper;

import com.example.demo.dto.AssetDto;
import com.example.demo.entity.Asset;

import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetMapper {

    private final ModelMapper modelMapper;
    
    
    


	public Asset toEntity(AssetDto dto) {
        return modelMapper.map(dto, Asset.class);
    }

    public AssetDto toDto(Asset asset) {
        return modelMapper.map(asset, AssetDto.class);
    }
}