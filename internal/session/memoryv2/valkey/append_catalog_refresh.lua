-- KEYS:
-- [1] session_index
-- [2] active_session
--
-- ARGV:
-- [1] sid
-- [2] now_sec
-- [3] ttl_sec
--
-- 두 키 모두 {room} hash tag라 같은 slot에 있다.

redis.call('ZADD', KEYS[1], ARGV[2], ARGV[1])
if redis.call('GET', KEYS[2]) == ARGV[1] then
  redis.call('EXPIRE', KEYS[2], tonumber(ARGV[3]))
end

return 1
