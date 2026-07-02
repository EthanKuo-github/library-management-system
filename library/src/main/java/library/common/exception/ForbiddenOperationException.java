package library.common.exception;

/**
 *嘗試操作他人借閱紀錄
 */
public class ForbiddenOperationException extends RuntimeException {
    public ForbiddenOperationException(String message) {
        super(message);
    }
}