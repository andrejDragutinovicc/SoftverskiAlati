package com.prodaja.repository.impl;

import com.prodaja.entity.impl.Pice;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class PiceRepository implements MyAppRepository<Pice, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Pice> findAll() {
        return entityManager.createQuery("SELECT p FROM Pice p", Pice.class).getResultList();
    }

    @Override
    public Pice findById(Long id) throws Exception {
        Pice p = entityManager.find(Pice.class, id);
        if (p == null) {
            throw new Exception("Pice nije pronadjeno");
        }
        return p;
    }

    @Override
    @Transactional
    public void save(Pice entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Pice p = entityManager.find(Pice.class, id);
        if (p != null) {
            entityManager.remove(p);
        }
    }
}
