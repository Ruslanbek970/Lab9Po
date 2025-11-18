package com.example.lab9.mapper;

import com.example.lab9.dto.CountryDto;
import com.example.lab9.model.Country;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CountryMapper {
    CountryDto toDto(Country country);
    Country toEntity(CountryDto dto);
}
