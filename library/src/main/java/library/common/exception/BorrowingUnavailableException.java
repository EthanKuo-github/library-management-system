package library.common.exception;

/**
 *借書失敗，目前無可借閱的庫存
 */
public class BorrowingUnavailableException extends RuntimeException {
    public BorrowingUnavailableException(String message) {
        super(message);
    }
}