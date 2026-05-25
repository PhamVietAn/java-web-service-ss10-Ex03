package rikkei.edu.ex03.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryDTO {

    @NotBlank(message = "sku không được để trống")
    private String sku;

    @NotNull(message = "quantity không được null")
    @Min(value = 1, message = "quantity phải lớn hơn 0")
    private Long quantity;

    @NotNull(message = "keeperId không được null")
    private Long keeperId;
}