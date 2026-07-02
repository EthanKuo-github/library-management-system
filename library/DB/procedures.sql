-- ============================================
-- 圖書借閱系統 Stored Procedure
-- ============================================

USE `library`;

-- 若之前建立過，先刪除以便重新執行
DROP PROCEDURE IF EXISTS sp_borrow_book;
DROP PROCEDURE IF EXISTS sp_return_book;

DELIMITER $$

-- ============================================
-- 借書
-- 輸入：使用者ID、目標書ISBN
-- 輸出：庫存ID、結果代碼、結果訊息
-- 結果代碼：0=成功，1=無可借庫存，-1=系統錯誤
-- ============================================
CREATE PROCEDURE sp_borrow_book(
    IN  p_user_id       BIGINT,
    IN  p_isbn          VARCHAR(20),
    OUT p_inventory_id  BIGINT,
    OUT p_result_code   INT,
    OUT p_message       VARCHAR(200)
)
BEGIN
    DECLARE v_inventory_id BIGINT DEFAULT NULL;

    -- 發生 SQL exception時，自動rollback並回報
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SET p_result_code = -1;
        SET p_message = '系統錯誤，借閱失敗';
        SET p_inventory_id = NULL;
    END;

    START TRANSACTION;

    -- FOR UPDATE：鎖定這筆資料列，避免同時間有其他請求搶到同一本庫存
    SELECT inventory_id INTO v_inventory_id
    FROM inventory
    WHERE isbn = p_isbn AND status = '在庫'
    LIMIT 1
    FOR UPDATE;

    IF v_inventory_id IS NULL THEN
        -- 查無可借閱庫存
        ROLLBACK;
        SET p_result_code  = 1;
        SET p_message      = '目前無可借閱的庫存';
        SET p_inventory_id = NULL;
    ELSE
        -- 更新庫存狀態為"出借中"
        UPDATE inventory
        SET status = '出借中'
        WHERE inventory_id = v_inventory_id;

        -- 新增借閱紀錄
        INSERT INTO borrowing_record (user_id, inventory_id, borrowing_time, return_time)
        VALUES (p_user_id, v_inventory_id, NOW(), NULL);

        COMMIT;
        SET p_result_code  = 0;
        SET p_message      = '借閱成功';
        SET p_inventory_id = v_inventory_id;
    END IF;
END$$

-- ============================================
-- 還書
-- 輸入：庫存ID
-- 輸出：結果代碼、結果訊息
-- 結果代碼：0=成功，1=查無尚未歸還的紀錄，-1=系統錯誤
-- ============================================
CREATE PROCEDURE sp_return_book(
    IN  p_inventory_id BIGINT,
    OUT p_result_code  INT,
    OUT p_message      VARCHAR(200)
)
BEGIN
    DECLARE v_record_id BIGINT DEFAULT NULL;

    -- 發生 SQL exception時，自動rollback並回報
    DECLARE EXIT HANDLER FOR SQLEXCEPTION
    BEGIN
        ROLLBACK;
        SET p_result_code = -1;
        SET p_message = '系統錯誤，還書失敗';
    END;

    START TRANSACTION;

    -- FOR UPDATE：鎖定這筆資料列，避免同時間有其他請求搶到同一本庫存
    SELECT record_id INTO v_record_id
    FROM borrowing_record
    WHERE inventory_id = p_inventory_id AND return_time IS NULL
    LIMIT 1
    FOR UPDATE;

    IF v_record_id IS NULL THEN
        ROLLBACK;
        SET p_result_code = 1;
        SET p_message = '查無尚未歸還的借閱紀錄';
    ELSE
        -- 填入歸還時間
        UPDATE borrowing_record
        SET return_time = NOW()
        WHERE record_id = v_record_id;

        -- 庫存狀態改回"在庫"
        UPDATE inventory
        SET status = '在庫'
        WHERE inventory_id = p_inventory_id;

        COMMIT;
        SET p_result_code = 0;
        SET p_message = '還書成功';
    END IF;
END$$

DELIMITER ;
