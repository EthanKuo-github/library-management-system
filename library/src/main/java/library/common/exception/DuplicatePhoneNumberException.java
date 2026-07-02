package library.common.exception;
/**
 * 註冊手機號碼已被使用
 */
public class DuplicatePhoneNumberException extends RuntimeException {
    public DuplicatePhoneNumberException(String message) {
        super(message);
    }
}