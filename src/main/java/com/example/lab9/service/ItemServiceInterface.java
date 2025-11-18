package com.example.lab9.service;

import com.example.lab9.dto.ItemDto;

import java.util.List;

public interface ItemServiceInterface {
    List<ItemDto> getAll();
    ItemDto getById(Long id);
    ItemDto create(ItemDto dto);
    ItemDto update(Long id, ItemDto dto);
    boolean delete(Long id);
}
