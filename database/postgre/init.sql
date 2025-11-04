-- auth_ms용 스키마 및 사용자 생성
CREATE SCHEMA IF NOT EXISTS auth_schema;
CREATE USER auth_ms_user WITH PASSWORD 'auth_ms'; -- 실제 운영에서는 더 강력한 비밀번호 사용
GRANT USAGE ON SCHEMA auth_schema TO auth_ms_user;
GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA auth_schema TO auth_ms_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA auth_schema GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO auth_ms_user;

-- user_ms용 스키마 및 사용자 생성
CREATE SCHEMA IF NOT EXISTS user_schema;
CREATE USER user_ms_user WITH PASSWORD 'user_ms'; -- 실제 운영에서는 더 강력한 비밀번호 사용
GRANT USAGE ON SCHEMA user_schema TO user_ms_user;
GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA user_schema TO user_ms_user;
ALTER DEFAULT PRIVILEGES IN SCHEMA user_schema GRANT SELECT, INSERT, UPDATE, DELETE ON TABLES TO user_ms_user;