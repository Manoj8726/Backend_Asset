package com.example.demo.mapper;


import com.example.demo.dto.AuditDto;
import com.example.demo.entity.Audit;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuditMapper {

    private final ModelMapper modelMapper;
    
    

   



	public Audit toEntity(AuditDto dto) {
        return modelMapper.map(dto, Audit.class);
    }
}
