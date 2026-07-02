package library.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReturnRequest {

    @NotNull(message = "庫存ID不可為空")
    private Long inventoryId;
}