package com.prodaja.repository.impl;

import com.prodaja.entity.impl.Prodavac;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class ProdavacRepository implements MyAppRepository<Prodavac, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Prodavac> findAll() {
        return entityManager.createQuery("SELECT p FROM Prodavac p", Prodavac.class).getResultList();
    }

    @Override
    public Prodavac findById(Long id) throws Exception {
        Prodavac p = entityManager.find(Prodavac.class, id);
        if (p == null) {
            throw new Exception("Prodavac nije pronadjen");
        }
        return p;
    }

    @Override
    @Transactional
    public void save(Prodavac entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Prodavac p = entityManager.find(Prodavac.class, id);
        if (p != null) {
            entityManager.remove(p);
        }
    }
}
