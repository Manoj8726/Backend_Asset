package com.example.demo.mapper;
import com.example.demo.dto.ServiceRequestDto;

import com.example.demo.entity.ServiceRequest;

import lombok.RequiredArgsConstructor;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ServiceRequestMapper {

    private final ModelMapper modelMapper;
    
    





	public ServiceRequest toEntity(ServiceRequestDto dto) {
        return modelMapper.map(dto, ServiceRequest.class);
    }
}
