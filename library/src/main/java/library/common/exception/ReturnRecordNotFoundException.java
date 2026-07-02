package library.common.exception;

/**
 *還書失敗，查無尚未歸還的借閱紀錄
 */
public class ReturnRecordNotFoundException extends RuntimeException {
    public ReturnRecordNotFoundException(String message) {
        super(message);
    }
}