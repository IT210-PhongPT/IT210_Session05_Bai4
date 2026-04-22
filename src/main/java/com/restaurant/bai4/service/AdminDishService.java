package com.restaurant.bai4.service;

import com.restaurant.bai4.model.Dish;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * AdminDishService – tầng Service cho module quản trị (Bài 3).
 *
 * Khác với DishService (Bài 2) chỉ đọc dữ liệu, AdminDishService còn
 * hỗ trợ thao tác update (cập nhật tên, giá, trạng thái).
 *
 * Dữ liệu được lưu trong một List in-memory để minh họa;
 * thực tế sẽ thay bằng lời gọi xuống tầng Repository/Database.
 */
@Service
public class AdminDishService {

    /**
     * Kho dữ liệu in-memory – ArrayList để hỗ trợ cập nhật.
     * Khởi tạo cùng dữ liệu mẫu với Bài 2.
     */
    private final List<Dish> dishes = new ArrayList<>(List.of(
            new Dish(1L, "Phở bò tái chín",          85_000, true),
            new Dish(2L, "Bún bò Huế",                75_000, true),
            new Dish(3L, "Cơm tấm sườn bì chả",       65_000, false),
            new Dish(4L, "Bánh mì thịt nướng",         35_000, true),
            new Dish(5L, "Gỏi cuốn tôm thịt",         45_000, false),
            new Dish(6L, "Lẩu thái hải sản (2 người)", 220_000, true),
            new Dish(7L, "Chả cá Lã Vọng",             130_000, false),
            new Dish(8L, "Cháo lòng",                   50_000, true)
    ));

    /**
     * Lấy toàn bộ danh sách thực đơn.
     *
     * @return List<Dish> – không null, có thể rỗng
     */
    public List<Dish> getAll() {
        return dishes;
    }

    /**
     * Tìm một món ăn theo ID.
     *
     * Trả về Optional để buộc Controller xử lý cả trường hợp "không tìm thấy"
     * mà không cần ném ngoại lệ hay trả null.
     *
     * @param id ID của món ăn cần tìm
     * @return Optional<Dish> – có giá trị nếu tìm thấy, rỗng nếu không tồn tại
     */
    public Optional<Dish> findById(Long id) {
        return dishes.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst();
    }

    /**
     * Cập nhật thông tin một món ăn.
     *
     * Chỉ cập nhật ba trường được phép chỉnh sửa: name, price, isAvailable.
     * Trường id không thay đổi để đảm bảo tính toàn vẹn dữ liệu.
     *
     * @param id      ID của món ăn cần cập nhật
     * @param updated Đối tượng Dish chứa thông tin mới từ form
     * @return true nếu cập nhật thành công, false nếu không tìm thấy ID
     */
    public boolean update(Long id, Dish updated) {
        Optional<Dish> existing = findById(id);
        if (existing.isEmpty()) {
            return false;
        }

        Dish dish = existing.get();
        dish.setName(updated.getName());
        dish.setPrice(updated.getPrice());
        dish.setAvailable(updated.isAvailable());
        return true;
    }
}