package library.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ReturnResult {

    private int resultCode;
    private String message;

    /**
     * resultCode = 0代表還書成功
     */
    public boolean isSuccess(){
        return resultCode == 0;
    }
}