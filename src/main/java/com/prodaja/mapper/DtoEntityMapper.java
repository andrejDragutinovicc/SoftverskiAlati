package com.prodaja.mapper;

import com.prodaja.dto.Dto;
import com.prodaja.entity.MyEntity;

public interface DtoEntityMapper<T extends Dto, E extends MyEntity> {

    T toDto(E e);

    E toEntity(T t);
}
