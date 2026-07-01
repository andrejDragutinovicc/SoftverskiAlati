package com.prodaja.repository.impl;

import com.prodaja.entity.impl.StrucnaSprema;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class StrucnaSpremaRepository implements MyAppRepository<StrucnaSprema, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<StrucnaSprema> findAll() {
        return entityManager.createQuery("SELECT s FROM StrucnaSprema s", StrucnaSprema.class).getResultList();
    }

    @Override
    public StrucnaSprema findById(Long id) throws Exception {
        StrucnaSprema s = entityManager.find(StrucnaSprema.class, id);
        if (s == null) {
            throw new Exception("Strucna sprema nije pronadjena");
        }
        return s;
    }

    @Override
    @Transactional
    public void save(StrucnaSprema entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        StrucnaSprema s = entityManager.find(StrucnaSprema.class, id);
        if (s != null) {
            entityManager.remove(s);
        }
    }
}
