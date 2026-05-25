package rikkei.edu.ex03.model.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDTO {

    @NotBlank(message = "name không được để trống")
    private String name;

    @NotNull(message = "quantity không được null")
    @Min(value = 0, message = "quantity không được âm")
    private Long quantity;

    @NotBlank(message = "sku không được để trống")
    private String sku;
}