package vn.iostar.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import vn.iostar.entity.Video;
import vn.iostar.repository.VideoRepository;
import java.util.List;
import java.util.Optional;

@Service
public class VideoServiceImpl implements VideoService {
    @Autowired
    private VideoRepository videoRepository;

    @Override
    public Video save(Video video) {
        return videoRepository.save(video);
    }

    @Override
    public List<Video> findByCategoryId(Long categoryId) {
        return videoRepository.findByCategoryId(categoryId);
    }

    @Override
    public Video findById(Long id) {
        Optional<Video> opt = videoRepository.findById(id);
        return opt.orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        videoRepository.deleteById(id);
    }
}
