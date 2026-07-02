package library.repository;

import library.entity.BorrowingRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BorrowingRecordRepository extends JpaRepository<BorrowingRecord, Long>{
    /**
     * @param userId
     * @return BorrowingRecord
     */
    List<BorrowingRecord> findByUser_UserId(Long userId);

    /**
     * @param inventoryId
     * if return_time == NULL
     * @return return_time
     */
    Optional<BorrowingRecord> findByInventory_InventoryIdAndReturnTimeIsNull(Long inventoryId);
}