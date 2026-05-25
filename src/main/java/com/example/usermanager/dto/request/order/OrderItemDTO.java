package com.example.usermanager.dto.request.order;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrderItemDTO {
    @NotBlank(message = "ten san pham ko dc de trong")
    private String tenSanPham;

    @NotNull(message = "so luong ko dc de trong")
    @Min(value = 1, message = "so luong phai lon hon 0")
    private Integer soLuong;
}
