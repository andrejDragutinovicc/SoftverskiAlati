package com.prodaja.repository.impl;

import com.prodaja.entity.impl.StavkaRacuna;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class StavkaRacunaRepository implements MyAppRepository<StavkaRacuna, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<StavkaRacuna> findAll() {
        return entityManager.createQuery("SELECT s FROM StavkaRacuna s", StavkaRacuna.class).getResultList();
    }

    @Override
    public StavkaRacuna findById(Long id) throws Exception {
        StavkaRacuna s = entityManager.find(StavkaRacuna.class, id);
        if (s == null) {
            throw new Exception("Stavka racuna nije pronadjena");
        }
        return s;
    }

    @Override
    @Transactional
    public void save(StavkaRacuna entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        StavkaRacuna s = entityManager.find(StavkaRacuna.class, id);
        if (s != null) {
            entityManager.remove(s);
        }
    }
}
