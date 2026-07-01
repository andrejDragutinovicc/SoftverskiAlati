package com.prodaja.repository.impl;

import com.prodaja.entity.impl.Grad;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class GradRepository implements MyAppRepository<Grad, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Grad> findAll() {
        return entityManager.createQuery("SELECT g FROM Grad g", Grad.class).getResultList();
    }

    @Override
    public Grad findById(Long id) throws Exception {
        Grad g = entityManager.find(Grad.class, id);
        if (g == null) {
            throw new Exception("Grad nije pronadjen");
        }
        return g;
    }

    @Override
    @Transactional
    public void save(Grad entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Grad g = entityManager.find(Grad.class, id);
        if (g != null) {
            entityManager.remove(g);
        }
    }
}
