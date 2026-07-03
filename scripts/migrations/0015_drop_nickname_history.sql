-- gen-1 nickname_history는 gen-2 nickname_projection_*(0010)가 완전 대체한 데드 테이블(앱 DML 0건)이라 제거.
-- 재적용 전량 실행 구조라 0006 CREATE 삭제와 반드시 쌍: DROP만 두면 기존 DB 잔존, CREATE만 두면 매 배포 재생성 churn.
DROP TABLE IF EXISTS nickname_history;
