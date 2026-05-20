package com.example.demo.mapper;

import com.example.demo.dto.AssetRequestDto;
import com.example.demo.entity.AssetRequest;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AssetRequestMapper {

	   @Autowired
	    private ModelMapper modelMapper;

	    public AssetRequest toEntity(AssetRequestDto dto) {
	        return modelMapper.map(dto, AssetRequest.class);
	    }

	    public AssetRequestDto toDto(AssetRequest request) {
	        return modelMapper.map(request, AssetRequestDto.class);
	    }
}