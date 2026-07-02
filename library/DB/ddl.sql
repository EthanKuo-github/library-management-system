-- ============================================
-- 圖書借閱系統 DDL
-- CREATE DATABASE library DEFAULT CHARACTER SET utf8mb4;
-- ============================================
USE `library`;

-- 使用者
CREATE TABLE IF NOT EXISTS `user` (
    user_id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '使用者ID，prime key',
    phone_number      VARCHAR(20)  NOT NULL                COMMENT '手機，登入帳號，不可重複',
    password          VARCHAR(100) NOT NULL                COMMENT '密碼，加salt及經hash',
    user_name         VARCHAR(50)  NOT NULL                COMMENT '使用者名稱',
    registration_time DATETIME     NOT NULL                COMMENT '註冊日期時間',
    last_login_time   DATETIME     NULL                    COMMENT '最後登入時間',
    PRIMARY KEY (user_id),
    UNIQUE KEY uk_phone_number (phone_number)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='使用者';

-- 書籍表
CREATE TABLE IF NOT EXISTS `book` (
    isbn         VARCHAR(20)  NOT NULL COMMENT '國際標準書號，主鍵',
    name         VARCHAR(200) NOT NULL COMMENT '書名',
    author       VARCHAR(100) NOT NULL COMMENT '作者',
    introduction TEXT         NULL     COMMENT '書籍內容簡介',
    PRIMARY KEY (isbn)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='書籍';

-- 庫存表
CREATE TABLE IF NOT EXISTS `inventory` (
    inventory_id BIGINT      NOT NULL AUTO_INCREMENT COMMENT '庫存ID，prime key',
    isbn         VARCHAR(20) NOT NULL                COMMENT '國際標準書號',
    store_time   DATETIME    NOT NULL                COMMENT '入庫日期時間',
    status       VARCHAR(20) NOT NULL DEFAULT '在庫'  COMMENT '狀態：在庫/出借中/整理中/遺失/損毀/廢棄',
    PRIMARY KEY (inventory_id),
    KEY idx_isbn (isbn),
    CONSTRAINT fk_inventory_book FOREIGN KEY (isbn) REFERENCES `book` (isbn)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='庫存';

-- 借閱紀錄表
CREATE TABLE IF NOT EXISTS `borrowing_record` (
    record_id     BIGINT   NOT NULL AUTO_INCREMENT COMMENT '紀錄ID，prime key',
    user_id       BIGINT   NOT NULL                COMMENT '使用者ID',
    inventory_id  BIGINT   NOT NULL                COMMENT '庫存ID',
    borrowing_time DATETIME NOT NULL               COMMENT '借出日期時間',
    return_time   DATETIME NULL                    COMMENT '歸還日期時間，NULL表示尚未歸還',
    PRIMARY KEY (record_id),
    KEY idx_user_id (user_id),
    KEY idx_inventory_id (inventory_id),
    CONSTRAINT fk_record_user      FOREIGN KEY (user_id)      REFERENCES `user` (user_id),
    CONSTRAINT fk_record_inventory FOREIGN KEY (inventory_id) REFERENCES `inventory` (inventory_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='借閱紀錄';