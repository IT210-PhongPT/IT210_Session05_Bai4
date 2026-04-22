package com.restaurant.bai4.controller;

import com.restaurant.bai4.model.Dish;
import com.restaurant.bai4.service.AdminDishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Optional;

/**
 * AdminDishController – xử lý các request của module quản trị thực đơn (Bài 3).
 *
 * ┌──────────────────────────────────────────────────────────────────────┐
 * │  Endpoint       │ Method │ Mô tả                                     │
 * ├──────────────────────────────────────────────────────────────────────┤
 * │ /bai3/dishes    │ GET    │ Danh sách + nút Chỉnh sửa                 │
 * │ /bai3/edit/{id} │ GET    │ Mở form hiệu chỉnh, pre-fill dữ liệu cũ  │
 * │ /bai3/edit/{id} │ POST   │ Nhận dữ liệu form, lưu thay đổi          │
 * └──────────────────────────────────────────────────────────────────────┘
 */
@Controller
@RequestMapping("/bai4")
public class AdminDishController {

    private final AdminDishService adminDishService;

    public AdminDishController(AdminDishService adminDishService) {
        this.adminDishService = adminDishService;
    }

    // ────────────────────────────────────────────────────────────
    //  GET /bai3/dishes  –  Danh sách thực đơn (Bài 3)
    // ────────────────────────────────────────────────────────────

    /**
     * Hiển thị trang danh sách kèm cột "Hành động" (Chỉnh sửa).
     *
     * Flash attributes từ redirect (successMsg / errorMsg) được Spring tự động
     * đẩy vào Model nên template có thể dùng th:if="${successMsg}" trực tiếp.
     */
    @GetMapping("/dishes")
    public String listDishes(Model model) {
        List<Dish> dishes = adminDishService.getAll();

        long availCount   = dishes.stream().filter(Dish::isAvailable).count();
        long unavailCount = dishes.size() - availCount;

        model.addAttribute("dishes",       dishes);
        model.addAttribute("availCount",   availCount);
        model.addAttribute("unavailCount", unavailCount);
        model.addAttribute("pageTitle",    "Quản Lý Thực Đơn");

        // successMsg / errorMsg có thể đã có sẵn do flash attribute từ redirect
        // Spring tự merge vào Model, không cần addAttribute thêm ở đây.

        return "bai4/dish-list";
    }

    // ────────────────────────────────────────────────────────────
    //  GET /bai3/edit/{id}  –  Mở form chỉnh sửa
    // ────────────────────────────────────────────────────────────

    /**
     * Lấy thông tin món ăn theo ID rồi đổ vào form chỉnh sửa.
     *
     * Luồng xử lý:
     *   - Tìm thấy  → đưa đối tượng Dish vào Model với key "dish"
     *               → render template edit-dish.html
     *   - Không tìm thấy → flash error, redirect về danh sách
     *
     * @param id  PathVariable từ URL, ví dụ /bai3/edit/3
     * @param model  Spring MVC Model
     * @param ra  RedirectAttributes dùng để flash message qua redirect
     */
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id,
                               Model model,
                               RedirectAttributes ra) {

        Optional<Dish> optional = adminDishService.findById(id);

        // ── Bẫy dữ liệu: ID không tồn tại ──────────────────────
        if (optional.isEmpty()) {
            ra.addFlashAttribute("errorMsg",
                    "Không tìm thấy món ăn yêu cầu! (ID = " + id + ")");
            return "redirect:/bai3/dishes";
        }

        // ── Tìm thấy: đổ dữ liệu vào Model → View sẽ dùng th:object ──
        model.addAttribute("dish",      optional.get());
        model.addAttribute("pageTitle", "Chỉnh Sửa Món Ăn");
        return "bai3/edit-dish";
    }

    // ────────────────────────────────────────────────────────────
    //  POST /bai3/edit/{id}  –  Lưu thay đổi
    // ────────────────────────────────────────────────────────────

    /**
     * Nhận dữ liệu từ form submit, gọi Service để cập nhật.
     *
     * @param id    PathVariable xác định món ăn cần cập nhật
     * @param dish  @ModelAttribute: Spring tự động map dữ liệu form vào Dish
     * @param ra    RedirectAttributes để flash message qua redirect
     */
    @PostMapping("/edit/{id}")
    public String processEdit(@PathVariable Long id,
                              @ModelAttribute Dish dish,
                              RedirectAttributes ra) {

        boolean updated = adminDishService.update(id, dish);

        if (updated) {
            ra.addFlashAttribute("successMsg",
                    "✓ Cập nhật thành công món ăn: " + dish.getName());
        } else {
            // Trường hợp hiếm: ID tồn tại khi mở form nhưng bị xóa trước khi submit
            ra.addFlashAttribute("errorMsg",
                    "Không tìm thấy món ăn yêu cầu! (ID = " + id + ")");
        }

        return "redirect:/bai3/dishes";
    }
}