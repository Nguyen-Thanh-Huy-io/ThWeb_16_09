
package vn.iostar.controller;

import java.io.File;
import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import vn.iostar.entity.Category;
import vn.iostar.entity.Video;
import vn.iostar.service.CategoryService;
import vn.iostar.service.VideoService;

@Controller
@RequestMapping("/admin/categories")
public class CategoryController {

    @Autowired
    private VideoService videoService;

    // Thêm video cho category (upload file)
    @PostMapping("/add-video")
    public String addVideo(@ModelAttribute Video newVideo, @RequestParam("videoFile") MultipartFile videoFile, ModelMap model) {
        Long categoryId = newVideo.getCategory() != null ? newVideo.getCategory().getId() : null;
        if (videoFile != null && !videoFile.isEmpty()) {
            try {
                String uploadDir = "src/main/resources/static/video/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();
                String fileName = System.currentTimeMillis() + "_" + videoFile.getOriginalFilename();
                File dest = new File(uploadDir + fileName);
                videoFile.transferTo(dest);
                newVideo.setSource("/video/" + fileName);
            } catch (IOException e) {
                model.addAttribute("error", "Lỗi upload file: " + e.getMessage());
                // Luôn nạp lại category và newVideo vào model khi lỗi
                if (categoryId != null) {
                    Category category = categoryService.findById(categoryId);
                    model.addAttribute("category", category);
                    Video emptyVideo = new Video();
                    emptyVideo.setCategory(category);
                    model.addAttribute("newVideo", emptyVideo);
                }
                return "admin/categories/view";
            }
        }
        videoService.save(newVideo);
        // Sau khi thêm xong, nạp lại category và newVideo vào model (không redirect)
        if (categoryId != null) {
            Category category = categoryService.findById(categoryId);
            model.addAttribute("category", category);
            Video emptyVideo = new Video();
            emptyVideo.setCategory(category);
            model.addAttribute("newVideo", emptyVideo);
        }
        return "admin/categories/view";
    }

    // Xóa video khỏi category
    @GetMapping("/delete-video/{id}")
    public String deleteVideo(@PathVariable Long id) {
        Video video = videoService.findById(id);
        Long categoryId = video.getCategory().getId();
        videoService.deleteById(id);
        return "redirect:/admin/categories/view/" + categoryId + "#video-section";
    }

    @Autowired
    private CategoryService categoryService;

    @GetMapping("add")
    public String add(ModelMap model) {
        model.addAttribute("category", new Category());
        return "admin/categories/add";
    }

    @PostMapping("saveOrUpdate")
    public String saveOrUpdate(@ModelAttribute Category category,
                               @RequestParam(value = "videoCode", required = false) String videoCode,
                               @RequestParam(value = "videoDescription", required = false) String videoDescription,
                               @RequestParam(value = "videoFile", required = false) MultipartFile videoFile) {
        Category savedCategory = categoryService.save(category);
        // Nếu có thông tin video thì tạo video đầu tiên cho category
        if (videoCode != null && !videoCode.isBlank() && videoFile != null && !videoFile.isEmpty()) {
            Video video = new Video();
            video.setCode(videoCode);
            video.setDescription(videoDescription);
            video.setCategory(savedCategory);
            boolean uploadSuccess = false;
            try {
                String uploadDir = "E:/upload/video/";
                File dir = new File(uploadDir);
                if (!dir.exists()) dir.mkdirs();
                String fileName = System.currentTimeMillis() + "_" + videoFile.getOriginalFilename();
                File dest = new File(uploadDir + fileName);
                videoFile.transferTo(dest);
                video.setSource("/video/" + fileName);
                uploadSuccess = true;
            } catch (IOException e) {
                e.printStackTrace();
                System.err.println("[ERROR] Upload video failed: " + e.getMessage());
            }
            if (uploadSuccess) {
                videoService.save(video);
            }
        }
        return "redirect:/admin/categories";
    }

    @GetMapping("")
    public String list(ModelMap model, 
                      @RequestParam(name = "page", defaultValue = "1") int page) {
    int pageSize = 5;
    org.springframework.data.domain.Pageable pageable = org.springframework.data.domain.PageRequest.of(page - 1, pageSize);
    org.springframework.data.domain.Page<Category> categoryPage = categoryService.findAll(pageable);
    model.addAttribute("categories", categoryPage.getContent());
    model.addAttribute("currentPage", page);
    model.addAttribute("totalPages", categoryPage.getTotalPages());
    model.addAttribute("totalItems", categoryPage.getTotalElements());
    return "admin/categories/list";
    }

    @GetMapping("delete/{id}")
    public String delete(@PathVariable("id") long id) {
        categoryService.deleteById(id);
        return "redirect:/admin/categories";
    }

    @RequestMapping("search")
    public String search(ModelMap model, @RequestParam(name = "name", required = false) String name) {
        List<Category> list = StringUtils.hasText(name) ?
                categoryService.findByCategoryNameContaining(name) :
                categoryService.findAll();
        model.addAttribute("categories", list);
        return "admin/categories/list";
    }

    // --- Mới thêm: Xem chi tiết ---
    @GetMapping("view/{id}")
    public String view(@PathVariable("id") long id, ModelMap model) {
        Category category = categoryService.findById(id);
        model.addAttribute("category", category);
        // Khởi tạo newVideo để binding cho form thêm video
        Video newVideo = new Video();
        newVideo.setCategory(category);
        model.addAttribute("newVideo", newVideo);
        return "admin/categories/view";
    }

    // --- Mới thêm: Sửa category ---
    @GetMapping("edit/{id}")
    public String edit(@PathVariable("id") long id, ModelMap model) {
        Category category = categoryService.findById(id);
        model.addAttribute("category", category);
        return "admin/categories/add"; // sử dụng lại form add nhưng sẽ điền dữ liệu sẵn
    }
}
