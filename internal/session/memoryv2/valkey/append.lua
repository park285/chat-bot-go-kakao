-- KEYS:
-- [1] recent
-- [2] recent_meta
-- [3] pinned
--
-- ARGV:
-- [1] user_json
-- [2] assistant_json
-- [3] ttl_sec
-- [4] expected_turn_seq
-- [5] expected_exchange_seq
-- [6] next_turn_seq
-- [7] next_exchange_seq
-- [8] user_replay_tokens_est
-- [9] assistant_replay_tokens_est
-- [10] input_tokens_actual
-- [11] output_tokens_actual
-- [12] cached_input_tokens
-- [13] model
-- [14] emergency_ceiling_turns
-- [15] updated_at_ms
--
-- active_session/session_index 키는 {room} hash tag라 {sid} bundle과 slot이
-- 달라 이 스크립트에서 만지지 않는다. 갱신은 append 성공 후 best-effort
-- 후속 단계(append_catalog_refresh.lua)가 수행한다.

local current_turn_seq = redis.call('HGET', KEYS[2], 'turn_seq')
if current_turn_seq == false then
  current_turn_seq = '0'
end

local current_exchange_seq = redis.call('HGET', KEYS[2], 'exchange_seq')
if current_exchange_seq == false then
  current_exchange_seq = '0'
end

if current_turn_seq ~= ARGV[4] or current_exchange_seq ~= ARGV[5] then
  return redis.error_reply('append_conflict')
end

redis.call('RPUSH', KEYS[1], ARGV[1], ARGV[2])

local replay_delta = tonumber(ARGV[8]) + tonumber(ARGV[9])
redis.call('HSET', KEYS[2],
  'turn_seq', ARGV[6],
  'exchange_seq', ARGV[7],
  'last_request_input_tokens_actual', ARGV[10],
  'last_request_output_tokens_actual', ARGV[11],
  'last_request_cached_input_tokens', ARGV[12],
  'last_model', ARGV[13],
  'updated_at_ms', ARGV[15]
)
redis.call('HINCRBY', KEYS[2], 'recent_turns_exact', 2)
redis.call('HINCRBY', KEYS[2], 'recent_exchanges_exact', 1)
redis.call('HINCRBY', KEYS[2], 'recent_replay_tokens_est', replay_delta)

local len = redis.call('LLEN', KEYS[1])
if len > tonumber(ARGV[14]) then
  redis.call('HSET', KEYS[2], 'overflow_flag', '1')
end

if redis.call('EXISTS', KEYS[3]) == 0 then
  redis.call('EXPIRE', KEYS[1], tonumber(ARGV[3]))
  redis.call('EXPIRE', KEYS[2], tonumber(ARGV[3]))
end

return len
