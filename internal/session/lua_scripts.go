package session

// luaAppendTurnPair는 턴 추가 + 인덱스 갱신 + summary 무효화를 원자적으로 처리한다.
//
// KEYS:
//
//	[1] chatbot:session:{session_id}          — 대화 턴 이력 (List)
//	[2] chatbot:session-index:{room}:{user}   — 유저별 세션 목록 (Sorted Set)
//	[3] chatbot:session-pinned:{session_id}   — 핀 상태 (String)
//	[4] chatbot:active-session:{room}:{user}  — 활성 세션 포인터 (String)
//	[5] chatbot:session-summary:{session_id}  — 압축 요약 캐시 (String)
//	[6] chatbot:session-rev:{session_id}      — 세션 revision (String)
//
// ARGV:
//
//	[1] user turn JSON (LPUSH 순서: 먼저 push → assistant가 head에 위치)
//	[2] assistant turn JSON
//	[3] session_id (ZSET member)
//	[4] now (Unix epoch seconds)
//	[5] max_elements (maxRecent * 2 - 1)
//	[6] ttl_seconds
const luaAppendTurnPair = `
-- 턴 추가 + trim
redis.call('LPUSH', KEYS[1], ARGV[1], ARGV[2])
redis.call('LTRIM', KEYS[1], 0, tonumber(ARGV[5]))

-- 핀 상태 확인 → 조건부 EXPIRE
local pinned = redis.call('EXISTS', KEYS[3])
if pinned == 0 then
    redis.call('EXPIRE', KEYS[1], tonumber(ARGV[6]))
end

-- 인덱스 갱신
redis.call('ZADD', KEYS[2], ARGV[4], ARGV[3])

-- active pointer TTL 갱신 (존재하고 현재 세션이면)
if redis.call('GET', KEYS[4]) == ARGV[3] then
    redis.call('EXPIRE', KEYS[4], tonumber(ARGV[6]))
end

-- summary 캐시 무효화 (stale 방지)
redis.call('DEL', KEYS[5])

-- 세션 revision 증가 (background compressor CAS용)
redis.call('INCR', KEYS[6])
if pinned == 0 then
    redis.call('EXPIRE', KEYS[6], tonumber(ARGV[6]))
end

return redis.call('LLEN', KEYS[1])
`

// luaMigrateLegacySession은 레거시 키를 신규 session_id 기반 키로 원자적으로 이전한다.
//
// KEYS:
//
//	[1] chatbot:session:{room:thread:user}    — 레거시 키
//	[2] chatbot:session:{session_id}:recent   — managed recent 키
//	[3] chatbot:session-index:{room}:{user}   — 유저별 세션 목록 (Sorted Set)
//
// ARGV:
//
//	[1] session_id
//	[2] now (Unix epoch seconds)
//
// 반환: 1(마이그레이션 수행), 0(레거시 키 없음).
const luaMigrateLegacySession = `
if redis.call('EXISTS', KEYS[1]) == 0 then
    return 0
end

local ttl = redis.call('TTL', KEYS[1])
redis.call('RENAME', KEYS[1], KEYS[2])

if ttl > 0 then
    redis.call('EXPIRE', KEYS[2], ttl)
end

redis.call('ZADD', KEYS[3], ARGV[2], ARGV[1])

return 1
`
