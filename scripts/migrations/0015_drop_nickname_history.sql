-- gen-1 nickname_history는 gen-2 nickname_projection_*(0010)가 완전 대체한 데드 테이블(앱 DML 0건)이라 제거.
-- 기존 DB에 남은 실체를 회수하기 위한 멱등 DROP이다. 성공한 파일은 schema_migrations ledger가 이후 실행에서 skip한다.
DROP TABLE IF EXISTS nickname_history;
