package library;

import library.dto.BorrowResult;
import library.dto.ReturnResult;
import library.repository.BorrowingProcedureRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class BorrowingProcedureRepositoryTest {

    @Autowired
    private BorrowingProcedureRepository repository;

    @Test
    void testBorrowAndReturn() {

        BorrowResult borrowResult = repository.borrowBook(1L, "9789571234567");
        System.out.println("借書結果：" + borrowResult.getMessage() + "，庫存ID：" + borrowResult.getInventoryId());

        if (borrowResult.isSuccess()) {
            ReturnResult returnResult = repository.returnBook(borrowResult.getInventoryId());
            System.out.println("還書結果：" + returnResult.getMessage());
        }
    }
}