package vn.iostar.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminController {
    @GetMapping("/admin")
    public String adminHome(HttpSession session, Model model) {
        Object user = session.getAttribute("user");
        if (user == null || !"ADMIN".equalsIgnoreCase(((vn.iostar.entity.User)user).getRole())) {
            return "redirect:/login";
        }
        return "admin/categories/list";
    }
}
