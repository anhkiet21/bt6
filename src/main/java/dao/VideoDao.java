package dao;

import entity.Video;
import java.util.List;

public interface VideoDao {

    void insert(Video video);

    void update(Video video);

    void delete(Long id);

    Video findById(Long id);

    List<Video> findByCategoryId(long categoryId);
    
    List<Video> searchByNameAndCategory(String keyword, long categoryId);
}
