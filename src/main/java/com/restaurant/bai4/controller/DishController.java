package com.restaurant.bai4.controller;

import com.restaurant.bai4.model.Dish;
import com.restaurant.bai4.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

/**
 * DishController – xử lý các HTTP GET đến /bai2/dishes.
 *
 * Luồng I/O (chi tiết trong file phân tích):
 *   Browser  →  GET /bai2/dishes
 *            →  DishController.listDishes()
 *            →  DishService.getAll()  →  List<Dish>
 *            →  model.addAttribute("dishes", list)
 *            →  return "bai2/dish-list"
 *            →  Thymeleaf render /WEB-INF/templates/bai2/dish-list.html
 *            →  HTML response  →  Browser
 */
@Controller
@RequestMapping("/bai3")
public class DishController {

    private final DishService dishService;

    // Constructor injection – tốt hơn field injection (@Autowired)
    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    /**
     * GET /bai2/dishes – Trang danh sách món ăn.
     *
     * Attribute đưa vào Model:
     *   "dishes"      → List<Dish>  (có thể rỗng, không null)
     *   "pageTitle"   → String      (tiêu đề trang)
     */
    @GetMapping("/dishes")
    public String listDishes(Model model) {
        List<Dish> dishes = dishService.getAll();

        long availCount   = dishes.stream().filter(Dish::isAvailable).count();
        long unavailCount = dishes.size() - availCount;

        model.addAttribute("dishes",      dishes);
        model.addAttribute("availCount",  availCount);
        model.addAttribute("unavailCount",unavailCount);
        model.addAttribute("pageTitle",   "Thực Đơn Nhà Hàng");
        return "bai3/dish-list";
    }
}