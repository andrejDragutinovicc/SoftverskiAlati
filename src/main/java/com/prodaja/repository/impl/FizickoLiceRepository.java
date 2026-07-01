package com.prodaja.repository.impl;

import com.prodaja.entity.impl.FizickoLice;
import com.prodaja.repository.MyAppRepository;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import java.util.List;
import org.springframework.stereotype.Repository;

@Repository
public class FizickoLiceRepository implements MyAppRepository<FizickoLice, Long> {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public List<FizickoLice> findAll() {
        return entityManager.createQuery("SELECT f FROM FizickoLice f", FizickoLice.class).getResultList();
    }

    @Override
    public FizickoLice findById(Long id) throws Exception {
        FizickoLice f = entityManager.find(FizickoLice.class, id);
        if (f == null) {
            throw new Exception("Fizicko lice nije pronadjeno");
        }
        return f;
    }

    @Override
    @Transactional
    public void save(FizickoLice entity) {
        if (entity.getId() == null) {
            entityManager.persist(entity);
        } else {
            entityManager.merge(entity);
        }
    }

    @Override
    @Transactional
    public void deleteById(Long id) {
        FizickoLice f = entityManager.find(FizickoLice.class, id);
        if (f != null) {
            entityManager.remove(f);
        }
    }
}
