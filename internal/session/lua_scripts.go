package session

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
