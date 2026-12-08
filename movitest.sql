CREATE DATABASE MovieManagementtest
GO

USE MovieManagementtest
GO


select * from Account
select * from Category
select * from Movie
select * from Orders
select * from Episode
select * from Watchlist 
select * from Loginhistory
select * from review

SELECT TOP 10 * FROM Movie ORDER BY views DESC




-- XÓA BẢNG NẾU ĐÃ TỒN TẠI
IF OBJECT_ID('Episode', 'U') IS NOT NULL DROP TABLE Episode;
IF OBJECT_ID('Watchlist', 'U') IS NOT NULL DROP TABLE Watchlist;
IF OBJECT_ID('LoginHistory', 'U') IS NOT NULL DROP TABLE LoginHistory;
IF OBJECT_ID('Review', 'U') IS NOT NULL DROP TABLE Review;
IF OBJECT_ID('Orders', 'U') IS NOT NULL DROP TABLE Orders;
IF OBJECT_ID('Movie', 'U') IS NOT NULL DROP TABLE Movie;
IF OBJECT_ID('Category', 'U') IS NOT NULL DROP TABLE Category;
IF OBJECT_ID('Account', 'U') IS NOT NULL DROP TABLE Account;
GO

-- ======================
-- 1. ACCOUNT
-- ======================
CREATE TABLE Account (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL,
    email NVARCHAR(100) NOT NULL UNIQUE,
    password NVARCHAR(255) NOT NULL,
    role NVARCHAR(20) NOT NULL DEFAULT 'USER',
    account_status NVARCHAR(20) NOT NULL DEFAULT 'Free',
    expiration_date DATE NULL
);
GO

-- ======================
-- 2. CATEGORY
-- ======================
CREATE TABLE Category (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(100) NOT NULL
);
GO

-- ======================
-- 3. MOVIE
-- ======================
CREATE TABLE Movie (
    id INT IDENTITY(1,1) PRIMARY KEY,
    name NVARCHAR(200) NOT NULL,
    image NVARCHAR(500),
    description NVARCHAR(MAX),
    publishedDate DATE,
    isFree BIT NOT NULL DEFAULT 1,
    categoryId INT,
    movieLink NVARCHAR(500),
    type INT NOT NULL DEFAULT 1, -- 1: Phim lẻ, 2: Phim bộ
    trailerLink NVARCHAR(500),
    status NVARCHAR(100),
    director NVARCHAR(200),
    duration NVARCHAR(50),
    language NVARCHAR(100),
    origin NVARCHAR(100),
    actors NVARCHAR(MAX),
    views INT DEFAULT 0,


    CONSTRAINT FK_Movie_Category
        FOREIGN KEY (categoryId)
        REFERENCES Category(id)
);
GO
ALTER TABLE Movie ALTER COLUMN image NVARCHAR(MAX);

-- ======================
-- 4. REVIEW
-- ======================
CREATE TABLE Review (
    id INT IDENTITY(1,1) PRIMARY KEY,
    movieId INT NOT NULL,
    accountId INT NOT NULL,
    rating INT NOT NULL CHECK (rating >= 1 AND rating <= 5),
    comment NVARCHAR(MAX),
    createdAt DATETIME DEFAULT GETDATE(),

    CONSTRAINT FK_Review_Movie
        FOREIGN KEY (movieId) REFERENCES Movie(id) ON DELETE CASCADE,
    CONSTRAINT FK_Review_Account
        FOREIGN KEY (accountId) REFERENCES Account(id) ON DELETE CASCADE
);
GO

-- ======================
-- 5. ORDER
-- ======================
CREATE TABLE Orders (
     id INT IDENTITY(1,1) PRIMARY KEY,
    accountId INT NOT NULL,
    packageName NVARCHAR(50) NOT NULL,
    orderDate DATETIME DEFAULT GETDATE(),
    expirationDate DATETIME,
    amount DECIMAL(10,2) NOT NULL,

    status NVARCHAR(20) 
        DEFAULT 'PENDING'
        CHECK (status IN ('PENDING','PAID','FAILED')),

    paymentMethod NVARCHAR(50),
    orderInfo NVARCHAR(255),

    CONSTRAINT FK_Order_Account
        FOREIGN KEY (accountId)
        REFERENCES Account(id)
);
GO

-- ======================
-- INSERT DỮ LIỆU MẪU
-- ======================

-- Account
INSERT INTO Account(name,email,password,role)
VALUES 
(N'ANdx','luongdung11.vn@gmail.com','123','USER'),
(N'Dũng Anh','luongdung1102.vn@gmail.com','123','ADMIN'),
(N'Binh','a@a','123','ADMIN'),
(N'Binh','b@b','123','USER');

-- Category
INSERT INTO Category(name)
VALUES 
(N'Romance'),
(N'Action'),
(N'Horror'),
(N'Drama'),
(N'Comedy');

-- Movie
INSERT INTO Movie(name,image,description,publishedDate,isFree,categoryId,movieLink)
VALUES
(N'Gặp lại chị bầu',
 N'https://image1.jpg',
 N'Phim tình cảm gia đình...',
 '2024-03-03',
 1,
 1,
 N'https://youtube.com/embed/xxx'),

(N'Bà thím báo thù',
 N'https://image2.jpg',
 N'Phim hành động hài...',
 '2024-03-03',
 0,
 2,
 N'https://youtube.com/embed/yyy');

-- Orders
INSERT INTO Orders (accountId,packageName,orderDate,expirationDate,amount,status,paymentMethod,orderInfo)
VALUES
(
1,
'VIP',
GETDATE(),
DATEADD(MONTH,6,GETDATE()),
150000,
'PAID',
'VNPAY',
N'Gói VIP 6 tháng'
);


INSERT INTO Orders (accountId,packageName,orderDate,expirationDate,amount,status,paymentMethod,orderInfo)
VALUES
(
1,
'SVIP',
GETDATE(),
DATEADD(YEAR,1,GETDATE()),
200000,
'PAID',
'VNPAY',
N'Gói SVIP 1 năm'
);

-- ======================
-- 6. WATCHLIST
-- ======================
CREATE TABLE Watchlist (
    id          INT IDENTITY(1,1) PRIMARY KEY,
    account_id  INT NOT NULL,
    movie_id    INT NOT NULL,
    added_date  DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_Watchlist_Account FOREIGN KEY (account_id) REFERENCES Account(id) ON DELETE CASCADE,
    CONSTRAINT FK_Watchlist_Movie   FOREIGN KEY (movie_id)   REFERENCES Movie(id)   ON DELETE CASCADE,
    CONSTRAINT UQ_Watchlist         UNIQUE (account_id, movie_id)
);
GO

-- ======================
-- 7. EPISODE
-- ======================
CREATE TABLE Episode (
    id INT IDENTITY(1,1) PRIMARY KEY,
    movieId INT NOT NULL,
    episodeNumber INT NOT NULL,
    name NVARCHAR(200),
    videoLink NVARCHAR(MAX),
    FOREIGN KEY (movieId) REFERENCES Movie(id) ON DELETE CASCADE
);
GO

-- ======================
-- 8. LOGIN HISTORY
-- ======================
CREATE TABLE LoginHistory (
    id INT IDENTITY(1,1) PRIMARY KEY,
    accountId INT NOT NULL,
    loginTime DATETIME DEFAULT GETDATE(),
    CONSTRAINT FK_LoginHistory_Account FOREIGN KEY (accountId) REFERENCES Account(id) ON DELETE CASCADE
);
GO

