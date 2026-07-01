package com.prodaja.repository.impl;

import com.prodaja.entity.impl.Racun;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class RacunRepository implements MyAppRepository<Racun, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<Racun> findAll() {
        return entityManager.createQuery("SELECT r FROM Racun r", Racun.class).getResultList();
    }

    @Override
    public Racun findById(Long id) throws Exception {
        Racun r = entityManager.find(Racun.class, id);
        if (r == null) {
            throw new Exception("Racun nije pronadjen");
        }
        return r;
    }

    @Override
    @Transactional
    public void save(Racun entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        Racun r = entityManager.find(Racun.class, id);
        if (r != null) {
            entityManager.remove(r);
        }
    }
}
