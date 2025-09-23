package vn.iostar.service;

import vn.iostar.entity.Video;
import java.util.List;

public interface VideoService {
    Video save(Video video);
    List<Video> findByCategoryId(Long categoryId);
    Video findById(Long id);
    void deleteById(Long id);
}
