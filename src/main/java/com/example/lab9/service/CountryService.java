package com.example.lab9.service;

import com.example.lab9.dto.CountryDto;
import com.example.lab9.mapper.CountryMapper;
import com.example.lab9.model.Country;
import com.example.lab9.repository.CountryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CountryService implements CountryServiceInterface {

    private final CountryRepository repository;
    private final CountryMapper mapper;

    @Override
    public List<CountryDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public CountryDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    @Override
    public CountryDto create(CountryDto dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Override
    public CountryDto update(Long id, CountryDto dto) {
        return repository.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setCode(dto.getCode());
            return mapper.toDto(repository.save(existing));
        }).orElse(null);
    }

    @Override
    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
