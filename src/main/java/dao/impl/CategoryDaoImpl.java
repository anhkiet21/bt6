package dao.impl;

import dao.CategoryDao;
import entity.Category;
import config.JpaConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class CategoryDaoImpl implements CategoryDao {

    private EntityManager em;

    public CategoryDaoImpl() {
        // Sử dụng JpaConfig
        em = JpaConfig.getEntityManager();
    }

    @Override
    public List<Category> findAll() {
    	em.clear();
        return em.createQuery("SELECT c FROM Category c", Category.class).getResultList();
    }

    @Override
    public void create(Category category) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(category);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void update(Category category) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(category);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Category category) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Category c = em.find(Category.class, category.getId());
            if (c != null) {
                em.remove(c);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public Category findById(int id) {
        return em.find(Category.class, id);
    }

    @Override
    public List<Category> findAllByUserId(int id) {
        return em.createQuery("SELECT c FROM Category c WHERE c.user.id = :userId", Category.class)
                .setParameter("userId", id)
                .getResultList();
    }
}
