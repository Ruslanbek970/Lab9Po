package com.example.lab9.mapper;

import com.example.lab9.dto.ItemDto;
import com.example.lab9.model.Country;
import com.example.lab9.model.Item;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface ItemMapper {

    @Mapping(source = "manufacturer.id", target = "manufacturerId")
    @Mapping(source = "manufacturer.name", target = "manufacturerName")
    ItemDto toDto(Item item);

    @Mapping(target = "manufacturer", expression = "java(mapIdToCountry(dto.getManufacturerId()))")
    Item toEntity(ItemDto dto);

    default Country mapIdToCountry(Long id) {
        if (id == null) return null;
        Country c = new Country();
        c.setId(id);
        return c;
    }
}
