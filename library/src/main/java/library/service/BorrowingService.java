package library.service;

import library.dto.BorrowResult;
import library.dto.BorrowingRecordResponse;
import library.dto.ReturnResult;

import java.util.List;

public interface BorrowingService {

    BorrowResult borrowBook(Long userId, String isbn);

    ReturnResult returnBook(Long userId, Long inventoryId);

    List<BorrowingRecordResponse> getMyBorrowingRecords(Long userId);
}