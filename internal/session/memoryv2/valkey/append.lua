-- KEYS:
-- [1] recent
-- [2] recent_meta
-- [3] pinned
-- [4] active_session
-- [5] session_index
--
-- ARGV:
-- [1] user_json
-- [2] assistant_json
-- [3] sid
-- [4] now_sec
-- [5] ttl_sec
-- [6] expected_turn_seq
-- [7] expected_exchange_seq
-- [8] next_turn_seq
-- [9] next_exchange_seq
-- [10] user_replay_tokens_est
-- [11] assistant_replay_tokens_est
-- [12] input_tokens_actual
-- [13] output_tokens_actual
-- [14] cached_input_tokens
-- [15] model
-- [16] emergency_ceiling_turns
-- [17] active_session_key
-- [18] session_index_key
-- [19] updated_at_ms

local current_turn_seq = redis.call('HGET', KEYS[2], 'turn_seq')
if current_turn_seq == false then
  current_turn_seq = '0'
end

local current_exchange_seq = redis.call('HGET', KEYS[2], 'exchange_seq')
if current_exchange_seq == false then
  current_exchange_seq = '0'
end

if current_turn_seq ~= ARGV[6] or current_exchange_seq ~= ARGV[7] then
  return redis.error_reply('append_conflict')
end

redis.call('RPUSH', KEYS[1], ARGV[1], ARGV[2])

local replay_delta = tonumber(ARGV[10]) + tonumber(ARGV[11])
redis.call('HSET', KEYS[2],
  'turn_seq', ARGV[8],
  'exchange_seq', ARGV[9],
  'last_request_input_tokens_actual', ARGV[12],
  'last_request_output_tokens_actual', ARGV[13],
  'last_request_cached_input_tokens', ARGV[14],
  'last_model', ARGV[15],
  'updated_at_ms', ARGV[19]
)
redis.call('HINCRBY', KEYS[2], 'recent_turns_exact', 2)
redis.call('HINCRBY', KEYS[2], 'recent_exchanges_exact', 1)
redis.call('HINCRBY', KEYS[2], 'recent_replay_tokens_est', replay_delta)

local len = redis.call('LLEN', KEYS[1])
if len > tonumber(ARGV[16]) then
  redis.call('HSET', KEYS[2], 'overflow_flag', '1')
end

redis.call('ZADD', ARGV[18], ARGV[4], ARGV[3])
if redis.call('GET', ARGV[17]) == ARGV[3] then
  redis.call('EXPIRE', ARGV[17], tonumber(ARGV[5]))
end

if redis.call('EXISTS', KEYS[3]) == 0 then
  redis.call('EXPIRE', KEYS[1], tonumber(ARGV[5]))
  redis.call('EXPIRE', KEYS[2], tonumber(ARGV[5]))
end

return len
