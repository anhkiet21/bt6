package dao.impl;

import dao.VideoDao;
import entity.Video;
import config.JpaConfig;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;

public class VideoDaoImpl implements VideoDao {

    private EntityManager em;

    public VideoDaoImpl() {
        em = JpaConfig.getEntityManager();
    }

    @Override
    public void insert(Video video) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(video);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void update(Video video) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(video);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public void delete(Long id) {
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Video v = em.find(Video.class, id);
            if (v != null) {
                em.remove(v);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
        }
    }

    @Override
    public Video findById(Long id) {
        return em.find(Video.class, id);
    }

    @Override
    public List<Video> findByCategoryId(long categoryId) {
    	em.clear();
        return em.createQuery("SELECT v FROM Video v WHERE v.category.id = :categoryId", Video.class)
                .setParameter("categoryId", categoryId)
                .getResultList();
    }
    @Override
    public List<Video> searchByNameAndCategory(String keyword, long categoryId) {
    	em.clear();
        return em.createQuery(
                "SELECT v FROM Video v WHERE v.category.id = :categoryId AND v.name LIKE :keyword", Video.class)
                .setParameter("categoryId", categoryId)
                .setParameter("keyword", "%" + keyword + "%")
                .getResultList();
    }

}
