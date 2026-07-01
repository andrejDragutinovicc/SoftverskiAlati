package com.prodaja.repository.impl;

import com.prodaja.entity.impl.Pss;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class PssRepository implements MyAppRepository<Pss, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Pss> findAll() {
        return entityManager.createQuery("SELECT p FROM Pss p", Pss.class).getResultList();
    }

    @Override
    public Pss findById(Long id) throws Exception {
        Pss p = entityManager.find(Pss.class, id);
        if (p == null) {
            throw new Exception("PSS zapis nije pronadjen");
        }
        return p;
    }

    @Override
    @Transactional
    public void save(Pss entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Pss p = entityManager.find(Pss.class, id);
        if (p != null) {
            entityManager.remove(p);
        }
    }
}
