-- ============================================
-- 中文说唱韵脚检索工具 — DDL（PostgreSQL）
-- ============================================

-- 韵脚字典表
CREATE TABLE IF NOT EXISTS t_rhythm_word (
    id           BIGSERIAL    PRIMARY KEY,
    chinese_char CHAR(1)      NOT NULL,
    pinyin       VARCHAR(20)  NOT NULL,
    initial      VARCHAR(10)  DEFAULT '',
    final_part   VARCHAR(20)  NOT NULL,
    tone         SMALLINT     NOT NULL,
    create_time  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    update_time  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_char_pinyin UNIQUE (chinese_char, pinyin)
);
CREATE INDEX IF NOT EXISTS idx_rw_final ON t_rhythm_word(final_part);
CREATE INDEX IF NOT EXISTS idx_rw_final_tone ON t_rhythm_word(final_part, tone);

-- 韵脚分类表
CREATE TABLE IF NOT EXISTS t_rhythm_category (
    id            BIGSERIAL   PRIMARY KEY,
    final_part    VARCHAR(20) NOT NULL,
    category_name VARCHAR(50) NOT NULL,
    category_desc VARCHAR(200),
    create_time   TIMESTAMP   NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS idx_rc_final ON t_rhythm_category(final_part);

-- 韵脚词组/句子语料表
CREATE TABLE IF NOT EXISTS rhyme_phrase (
    id               BIGSERIAL    PRIMARY KEY,
    phrase           VARCHAR(200) NOT NULL,
    phrase_type      VARCHAR(20)  NOT NULL,
    char_count       INT          NOT NULL DEFAULT 0,
    last_char        CHAR(1)      NOT NULL,
    last_char_pinyin VARCHAR(20)  NOT NULL,
    last_char_final  VARCHAR(20)  NOT NULL,
    last_char_tone   SMALLINT     NOT NULL,
    create_time      TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT uk_phrase UNIQUE (phrase)
);
CREATE INDEX IF NOT EXISTS idx_rp_last_char ON rhyme_phrase(last_char);
CREATE INDEX IF NOT EXISTS idx_rp_final ON rhyme_phrase(last_char_final);
CREATE INDEX IF NOT EXISTS idx_rp_final_tone ON rhyme_phrase(last_char_final, last_char_tone);
CREATE INDEX IF NOT EXISTS idx_rp_type ON rhyme_phrase(phrase_type);

-- 用户搜索历史表
CREATE TABLE IF NOT EXISTS t_user_history (
    id          BIGSERIAL    PRIMARY KEY,
    user_id     VARCHAR(50),
    search_text VARCHAR(100) NOT NULL,
    query_type  VARCHAR(10),
    create_time TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS idx_uh_user ON t_user_history(user_id, create_time DESC);

-- 用户收藏表
CREATE TABLE IF NOT EXISTS t_user_favorite (
    id           BIGSERIAL    PRIMARY KEY,
    user_id      VARCHAR(50),
    content      VARCHAR(200) NOT NULL,
    content_type VARCHAR(20),
    source_text  VARCHAR(100),
    create_time  TIMESTAMP    NOT NULL DEFAULT CURRENT_TIMESTAMP
);
CREATE INDEX IF NOT EXISTS idx_uf_user ON t_user_favorite(user_id, create_time DESC);
