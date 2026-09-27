-- session thread binding 함수는 chatbot 앱 전용 쓰기 경로다. PostgreSQL 함수 기본 권한인
-- PUBLIC EXECUTE만 회수해 DB에 접속하는 비앱 role(모니터링 등)의 호출을 막는다.
-- 소유자(migrator)와 runtime의 명시 EXECUTE, 함수 본문·인자, 전역 default privilege는 바꾸지 않는다.
-- REVOKE는 대상 권한이 이미 없어도 성공하므로 재실행해도 결과가 같다.
REVOKE EXECUTE ON FUNCTION public.bind_explicit_session_thread(text, text, text, text) FROM PUBLIC;
REVOKE EXECUTE ON FUNCTION public.bind_session_thread(text, text, text, text) FROM PUBLIC;
REVOKE EXECUTE ON FUNCTION public.bind_session_thread_internal(text, text, text, text, boolean, timestamptz) FROM PUBLIC;
