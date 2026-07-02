package library.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;

/**
 * 註冊請求，不可為空
 */
@Getter
@Setter
public class RegisterRequest {

    @NotBlank(message = "手機號碼不可為空")
    @Pattern(regexp = "^09\\d{8}$", message = "手機號碼格式錯誤")
    private String phoneNumber;

    @NotBlank(message = "使用者名稱不可為空")
    private String userName;

    @NotBlank(message = "密碼不可為空")
    private String password;
}