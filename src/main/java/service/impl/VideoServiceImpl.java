package service.impl;

import dao.VideoDao;
import dao.impl.VideoDaoImpl;
import entity.Video;
import service.VideoService;

import java.util.List;

public class VideoServiceImpl implements VideoService {

    private VideoDao videoDao;

    public VideoServiceImpl() {
        this.videoDao = new VideoDaoImpl();
    }

    @Override
    public void insert(Video video) {
        videoDao.insert(video);
    }

    @Override
    public void update(Video video) {
        videoDao.update(video);
    }

    @Override
    public void delete(Long id) {
        videoDao.delete(id);
    }

    @Override
    public Video findById(Long id) {
        return videoDao.findById(id);
    }

    @Override
    public List<Video> findByCategoryId(long categoryId) {
        return videoDao.findByCategoryId(categoryId);
    }

    @Override
    public List<Video> searchByNameAndCategory(String keyword, long categoryId) {
        return videoDao.searchByNameAndCategory(keyword, categoryId);
    }
}
