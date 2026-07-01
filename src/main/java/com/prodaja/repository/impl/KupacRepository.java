package com.prodaja.repository.impl;

import com.prodaja.entity.impl.Kupac;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class KupacRepository implements MyAppRepository<Kupac, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Kupac> findAll() {
        return entityManager.createQuery("SELECT k FROM Kupac k", Kupac.class).getResultList();
    }

    @Override
    public Kupac findById(Long id) throws Exception {
        Kupac k = entityManager.find(Kupac.class, id);
        if (k == null) {
            throw new Exception("Kupac nije pronadjen");
        }
        return k;
    }

    @Override
    @Transactional
    public void save(Kupac entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Kupac k = entityManager.find(Kupac.class, id);
        if (k != null) {
            entityManager.remove(k);
        }
    }
}
