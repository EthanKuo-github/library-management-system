package library.service.impl;

import library.common.exception.BorrowingUnavailableException;
import library.common.exception.ForbiddenOperationException;
import library.common.exception.ReturnRecordNotFoundException;
import library.dto.BorrowResult;
import library.dto.BorrowingRecordResponse;
import library.dto.ReturnResult;
import library.entity.BorrowingRecord;
import library.repository.BorrowingProcedureRepository;
import library.repository.BorrowingRecordRepository;
import library.service.BorrowingService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BorrowingServiceImpl implements BorrowingService {

    private final BorrowingProcedureRepository borrowingProcedureRepository;
    private final BorrowingRecordRepository borrowingRecordRepository;

    public BorrowingServiceImpl(
            BorrowingProcedureRepository borrowingProcedureRepository,
            BorrowingRecordRepository borrowingRecordRepository
    ) {
        this.borrowingProcedureRepository = borrowingProcedureRepository;
        this.borrowingRecordRepository = borrowingRecordRepository;
    }

    @Override
    public BorrowResult borrowBook(Long userId, String isbn) {
        BorrowResult result = borrowingProcedureRepository.borrowBook(userId, isbn);

        if (result.getResultCode() == 1) {
            //沒有可借閱的庫存
            throw new BorrowingUnavailableException(result.getMessage());
        } else if (result.getResultCode() != 0) {
            //-1:Stored Procedure 內部發生錯誤
            throw new RuntimeException(result.getMessage());
        }

        return result;
    }

    @Override
    public ReturnResult returnBook(Long userId, Long inventoryId) {

        BorrowingRecord activeRecord = borrowingRecordRepository
                .findByInventory_InventoryIdAndReturnTimeIsNull(inventoryId)
                .orElse(null);

        if (activeRecord != null && !activeRecord.getUser().getUserId().equals(userId)) {
            throw new ForbiddenOperationException("你沒有借閱此書，無法歸還");
        }

        ReturnResult result = borrowingProcedureRepository.returnBook(inventoryId);

        if (result.getResultCode() == 1) {
            throw new ReturnRecordNotFoundException(result.getMessage());
        } else if (result.getResultCode() != 0) {
            throw new RuntimeException(result.getMessage());
        }

        return result;
    }
    /**
     * 查詢借閱紀錄
     */
    @Override
    @Transactional(readOnly = true)
    public List<BorrowingRecordResponse> getMyBorrowingRecords(Long userId) {
        return borrowingRecordRepository.findByUser_UserId(userId).stream()
                .map(record -> new BorrowingRecordResponse(
                        record.getRecordId(),
                        record.getInventory().getBook().getIsbn(),
                        record.getInventory().getBook().getName(),
                        record.getInventory().getInventoryId(),
                        record.getInventory().getStatus(),
                        record.getBorrowingTime(),
                        record.getReturnTime()
                ))
                .collect(Collectors.toList());
    }
}