package library.common.exception;
/**
 * 密碼錯誤
 */
public class InvalidCredentialException extends RuntimeException {
    public InvalidCredentialException(String message) {
        super(message);
    }
}