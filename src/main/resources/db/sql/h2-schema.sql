CREATE TABLE contents
(
    id                 BIGINT PRIMARY KEY AUTO_INCREMENT, -- 고유 번호 (자동 증가)
    title              VARCHAR(100) NOT NULL,            -- 제목 (최대 100자)
    description        TEXT,                             -- 내용 (긴 글)
    view_count         BIGINT DEFAULT 0 NOT NULL,        -- 조회수 (기본값 0)
    create_date        TIMESTAMP DEFAULT NOW() NOT NULL, -- 등록일 (현재 시간)
    create_by          VARCHAR(50) NOT NULL,             -- 등록자
    last_modified_date TIMESTAMP,                        -- 수정일
    last_modified_by   VARCHAR(50)                       -- 수정자
);

CREATE TABLE users
(
    id       BIGINT PRIMARY KEY AUTO_INCREMENT, -- 고유 번호
    email    VARCHAR(255) NOT NULL UNIQUE,      -- 이메일 (아이디로 사용, 중복 불가)
    password VARCHAR(255) NOT NULL,             -- 암호화된 비밀번호
    role     VARCHAR(20) DEFAULT 'ROLE_USER'    -- 등급
);