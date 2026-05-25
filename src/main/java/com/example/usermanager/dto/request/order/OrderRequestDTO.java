package com.example.usermanager.dto.request.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class OrderRequestDTO {
    @NotEmpty(message = "don hang it nhat 1 san pham")
    @Valid
    private List<OrderItemDTO> danhSachSanPham;

    private String maGiamGia;
}
