CREATE DATABASE IF NOT EXISTS Internal_Assessment;
USE Internal_Assessment;

CREATE TABLE IF NOT EXISTS users (
    id            INT AUTO_INCREMENT PRIMARY KEY,
    email         VARCHAR(255) NOT NULL UNIQUE,
    password_hash VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS userConfig (
    id INT AUTO_INCREMENT PRIMARY KEY,
    API_key VARCHAR(200) NOT NULL,
    user_id INT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS watchlist (
    id      INT          AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    user_id INT          NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS watchlist_items (
    id            INT         AUTO_INCREMENT PRIMARY KEY,
    ticker_symbol VARCHAR(10) NOT NULL,
    watchlist_id  INT         NOT NULL,
    FOREIGN KEY (watchlist_id) REFERENCES watchlist(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS holdings (
    id      INT          AUTO_INCREMENT PRIMARY KEY,
    name    VARCHAR(100) NOT NULL,
    user_id INT          NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS holdings_items (
    id            INT            AUTO_INCREMENT PRIMARY KEY,
    ticker_symbol VARCHAR(10)    NOT NULL,
    quantity      DECIMAL(18, 4) NOT NULL,
    buy_price     DECIMAL(18, 4) NOT NULL,
    purchase_date DATE           NOT NULL,
    holdings_id   INT            NOT NULL,
    FOREIGN KEY (holdings_id) REFERENCES holdings(id) ON DELETE CASCADE
);

SELECT 'users' AS table_name, COUNT(*) AS row_count FROM users
UNION ALL
SELECT 'userConfig', COUNT(*) FROM userConfig
UNION ALL
SELECT 'watchlist', COUNT(*) FROM watchlist
UNION ALL
SELECT 'watchlist_items', COUNT(*) FROM watchlist_items
UNION ALL
SELECT 'holdings', COUNT(*) FROM holdings
UNION ALL
SELECT 'holdings_items', COUNT(*) FROM holdings_items;