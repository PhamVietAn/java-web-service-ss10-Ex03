package rikkei.edu.ex03.model.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WarehouseKeeperDTO {

    @NotBlank(message = "fullName không được để trống")
    private String fullName;

    @NotBlank(message = "staffCode không được để trống")
    private String staffCode;
}