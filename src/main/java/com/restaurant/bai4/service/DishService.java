package com.restaurant.bai4.service;

import com.restaurant.bai4.model.Dish;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

/**
 * DishService – tầng Service cung cấp dữ liệu thực đơn.
 *
 * Trong thực tế tầng này gọi Repository / Database.
 * Ở bài học, dữ liệu được hard-code để minh họa đầy đủ 2 trạng thái:
 *   - isAvailable = true  → "Còn hàng"
 *   - isAvailable = false → "Hết hàng" (hiển thị chữ đỏ trên View)
 *
 * Để kiểm tra kịch bản "danh sách rỗng", đổi getAll() trả về List.of()
 * hoặc null là View sẽ tự động hiển thị thông báo cập nhật thực đơn.
 */
@Service
public class DishService {

    /**
     * Trả về toàn bộ thực đơn hiện tại của nhà hàng.
     * @return List<Dish> – có thể rỗng, không bao giờ null (tránh NPE).
     */
    public List<Dish> getAll() {
        return Arrays.asList(
                new Dish(1L, "Phở bò tái chín",         85_000, true),
                new Dish(2L, "Bún bò Huế",               75_000, true),
                new Dish(3L, "Cơm tấm sườn bì chả",      65_000, false),
                new Dish(4L, "Bánh mì thịt nướng",        35_000, true),
                new Dish(5L, "Gỏi cuốn tôm thịt",        45_000, false),
                new Dish(6L, "Lẩu thái hải sản (2 người)",220_000, true),
                new Dish(7L, "Chả cá Lã Vọng",           130_000, false),
                new Dish(8L, "Cháo lòng",                 50_000, true)
        );
    }
}