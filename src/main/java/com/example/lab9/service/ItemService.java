package com.example.lab9.service;

import com.example.lab9.dto.ItemDto;
import com.example.lab9.mapper.ItemMapper;
import com.example.lab9.model.Item;
import com.example.lab9.repository.CountryRepository;
import com.example.lab9.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ItemService implements ItemServiceInterface {

    private final ItemRepository itemRepository;
    private final CountryRepository countryRepository;
    private final ItemMapper itemMapper;

    @Override
    public List<ItemDto> getAll() {
        return itemRepository.findAll().stream().map(itemMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public ItemDto getById(Long id) {
        return itemRepository.findById(id).map(itemMapper::toDto).orElse(null);
    }

    @Override
    public ItemDto create(ItemDto dto) {
        Item entity = itemMapper.toEntity(dto);
        if (dto.getManufacturerId() != null) {
            entity.setManufacturer(countryRepository.findById(dto.getManufacturerId()).orElse(null));
        }
        return itemMapper.toDto(itemRepository.save(entity));
    }

    @Override
    public ItemDto update(Long id, ItemDto dto) {
        return itemRepository.findById(id).map(existing -> {
            existing.setName(dto.getName());
            existing.setPrice(dto.getPrice());
            existing.setQuantity(dto.getQuantity());
            if (dto.getManufacturerId() != null) {
                existing.setManufacturer(countryRepository.findById(dto.getManufacturerId()).orElse(null));
            } else {
                existing.setManufacturer(null);
            }
            return itemMapper.toDto(itemRepository.save(existing));
        }).orElse(null);
    }

    @Override
    public boolean delete(Long id) {
        if (!itemRepository.existsById(id)) return false;
        itemRepository.deleteById(id);
        return true;
    }
}
