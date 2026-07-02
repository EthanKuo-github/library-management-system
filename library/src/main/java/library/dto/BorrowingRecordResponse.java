package library.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 *借閱紀錄的回應格式
 */
@Getter
@AllArgsConstructor
public class BorrowingRecordResponse {
    private Long recordId;
    private String isbn;
    private String bookName;
    private Long inventoryId;
    private String inventoryStatus;
    private LocalDateTime borrowingTime;
    private LocalDateTime returnTime;
}