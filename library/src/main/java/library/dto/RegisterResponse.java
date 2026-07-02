package library.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 註冊成功回傳資料
 */
@Getter
@AllArgsConstructor
public class RegisterResponse {
    private Long userId;
    private String userName;
    private String phoneNumber;
}