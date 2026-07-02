package library.repository;

import library.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface InventoryRepository extends JpaRepository<Inventory, Long>{
    /**
     * @param isbn
     * @param status
     * @return 在庫狀態實體書
     */
    List<Inventory> findByBook_IsbnAndStatus(String isbn, String status);

    Optional<Inventory> findFirstByBook_IsbnAndStatus(String isbn, String status);

    /**
     * 查詢目前哪些書還借得到
     */
    @Query("SELECT DISTINCT i.book.isbn FROM Inventory i WHERE i.status = :status")
    List<String> findDistinctIsbnsByStatus(@Param("status") String status);
}