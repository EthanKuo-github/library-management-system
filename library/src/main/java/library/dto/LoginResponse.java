package library.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * 登入成功後回傳資料
 */
@Getter
@AllArgsConstructor
public class LoginResponse {
    private Long userId;
    private String userName;
    private String phoneNumber;
    private String token;
}