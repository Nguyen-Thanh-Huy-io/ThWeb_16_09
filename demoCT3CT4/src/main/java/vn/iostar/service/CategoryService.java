package vn.iostar.service;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import vn.iostar.entity.Category;

public interface CategoryService {
    List<Category> findByCategoryNameContaining(String name);
    Page<Category> findByCategoryNameContaining(String name, Pageable pageable);
    Category save(Category category);
    void deleteById(Long id);
    Category findById(Long id);
    List<Category> findAll();
    Page<Category> findAll(Pageable pageable);
}
