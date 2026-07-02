package library.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class BorrowResult {

    private long inventoryId;
    private int resultCode;
    private String message;

    /**
     * resultCode = 0代表借書成功
     */
    public boolean isSuccess(){
        return resultCode == 0;
    }
}