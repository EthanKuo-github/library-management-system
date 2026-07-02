package library.controller;

import jakarta.validation.Valid;
import library.dto.BorrowRequest;
import library.dto.BorrowResult;
import library.dto.BorrowingRecordResponse;
import library.dto.ReturnRequest;
import library.dto.ReturnResult;
import library.service.BorrowingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 借書還書API
 */
@RestController
@RequestMapping("/api/borrowing")
public class BorrowingController {

    private final BorrowingService borrowingService;

    public BorrowingController(BorrowingService borrowingService) {
        this.borrowingService = borrowingService;
    }

    /**
     * 借書
     */
    @PostMapping("/borrow")
    public ResponseEntity<BorrowResult> borrowBook(
            @AuthenticationPrincipal Long userId,
            @Valid @RequestBody BorrowRequest request
    ) {
        BorrowResult result = borrowingService.borrowBook(userId, request.getIsbn());
        return ResponseEntity.ok(result);
    }

    /**
     * 還書
     */
    @PostMapping("/return")
    public ResponseEntity<ReturnResult> returnBook(
            @AuthenticationPrincipal Long userId,
            @Valid @RequestBody ReturnRequest request
    ) {
        ReturnResult result = borrowingService.returnBook(userId, request.getInventoryId());
        return  ResponseEntity.ok(result);
    }

    /**
     * 查詢借閱紀錄
     */
    @GetMapping("/my-records")
    public ResponseEntity<List<BorrowingRecordResponse>> getMyBorrowingRecords(
            @AuthenticationPrincipal Long userId
    ) {
        return ResponseEntity.ok(borrowingService.getMyBorrowingRecords(userId));
    }
}