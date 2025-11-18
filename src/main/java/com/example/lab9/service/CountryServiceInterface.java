package com.example.lab9.service;

import com.example.lab9.dto.CountryDto;

import java.util.List;

public interface CountryServiceInterface {
    List<CountryDto> getAll();
    CountryDto getById(Long id);
    CountryDto create(CountryDto dto);
    CountryDto update(Long id, CountryDto dto);
    boolean delete(Long id);
}
