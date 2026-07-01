package com.prodaja.repository.impl;

import com.prodaja.entity.impl.PravnoLice;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class PravnoLiceRepository implements MyAppRepository<PravnoLice, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<PravnoLice> findAll() {
        return entityManager.createQuery("SELECT p FROM PravnoLice p", PravnoLice.class).getResultList();
    }

    @Override
    public PravnoLice findById(Long id) throws Exception {
        PravnoLice p = entityManager.find(PravnoLice.class, id);
        if (p == null) {
            throw new Exception("Pravno lice nije pronadjeno");
        }
        return p;
    }

    @Override
    @Transactional
    public void save(PravnoLice entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        PravnoLice p = entityManager.find(PravnoLice.class, id);
        if (p != null) {
            entityManager.remove(p);
        }
    }
}
