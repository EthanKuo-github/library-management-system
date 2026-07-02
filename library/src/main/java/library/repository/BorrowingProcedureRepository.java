package library.repository;

import library.dto.BorrowResult;
import library.dto.ReturnResult;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.SqlOutParameter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.stereotype.Component;

import java.sql.Types;
import java.util.HashMap;
import java.util.Map;

@Component
public class BorrowingProcedureRepository {

    private final SimpleJdbcCall borrowBookCall;
    private final SimpleJdbcCall returnBookCall;

    private BorrowingProcedureRepository(JdbcTemplate jdbcTemplate){

        //宣告sp_borrow_book的參數，必須與procedures.sql中一致
        this.borrowBookCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("sp_borrow_book")
                .withoutProcedureColumnMetaDataAccess()
                .useInParameterNames("p_user_id", "p_isbn")
                .declareParameters(
                        new SqlParameter("p_user_id", Types.BIGINT),
                        new SqlParameter("p_isbn", Types.VARCHAR),
                        new SqlOutParameter("p_inventory_id", Types.BIGINT),
                        new SqlOutParameter("p_result_code", Types.INTEGER),
                        new SqlOutParameter("p_message", Types.VARCHAR)
                );

        this.returnBookCall = new SimpleJdbcCall(jdbcTemplate)
                .withProcedureName("sp_return_book")
                .withoutProcedureColumnMetaDataAccess()
                .useInParameterNames("p_inventory_id")
                .declareParameters(
                        new SqlParameter("p_inventory_id", Types.BIGINT),
                        new SqlOutParameter("p_result_code", Types.INTEGER),
                        new SqlOutParameter("p_message", Types.VARCHAR)
                );
    }

    public BorrowResult borrowBook(Long userId, String isbn){
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("p_user_id", userId);
        inParams.put("p_isbn", isbn);

        Map<String, Object> result = borrowBookCall.execute(inParams);

        Long inventoryId = result.get("p_inventory_id") == null
                ? null
                : ((Number) result.get("p_inventory_id")).longValue();
        int resultCode = ((Number) result.get("p_result_code")).intValue();
        String message = (String) result.get("p_message");

        return new BorrowResult(inventoryId, resultCode, message);
    }

    public ReturnResult returnBook(Long inventoryID){
        Map<String, Object> inParams = new HashMap<>();
        inParams.put("p_inventory_id", inventoryID);

        Map<String, Object> result = returnBookCall.execute(inParams);

        int resultCode = ((Number) result.get("p_result_code")).intValue();
        String message = (String) result.get("p_message");

        return new ReturnResult(resultCode, message);
    }
}