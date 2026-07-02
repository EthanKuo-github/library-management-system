package library.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginRequest {

    @NotBlank(message = "手機號碼不可為空")
    private String phoneNumber;

    @NotBlank(message = "密碼不可為空")
    private String password;
}