package com.prodaja.repository;

import com.prodaja.entity.MyEntity;
import java.util.List;

public interface MyAppRepository<E extends MyEntity, ID> {

    List<E> findAll();

    E findById(ID id) throws Exception;

    void save(E entity);

    void deleteById(ID id);
}
