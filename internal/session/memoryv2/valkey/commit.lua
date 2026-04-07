-- KEYS:
-- [1] recent
-- [2] recent_meta
-- [3] state
-- [4] meta
-- [5] segments
-- [6] pinned
--
-- ARGV:
-- [1] new_state_json
-- [2] state_hash
-- [3] next_summary_version
-- [4] next_segment_seq
-- [5] batch_turns
-- [6] batch_exchanges
-- [7] compacted_replay_tokens
-- [8] expected_first_raw
-- [9] expected_last_raw
-- [10] from_turn_id
-- [11] to_turn_id
-- [12] from_exchange_id
-- [13] to_exchange_id
-- [14] patch_json
-- [15] segment_summary
-- [16] checkpoint_state_json
-- [17] ttl_sec
-- [18] segments_maxlen
-- [19] now_ms

local first = redis.call('LINDEX', KEYS[1], 0)
local last = redis.call('LINDEX', KEYS[1], tonumber(ARGV[5]) - 1)

if not first or not last then
  return {err='recent_too_short'}
end
if first ~= ARGV[8] then
  return {err='prefix_first_mismatch'}
end
if last ~= ARGV[9] then
  return {err='prefix_last_mismatch'}
end

redis.call('SET', KEYS[3], ARGV[1])

redis.call('HSET', KEYS[4],
  'summary_version', ARGV[3],
  'segment_seq', ARGV[4],
  'state_hash', ARGV[2],
  'last_compacted_turn_id', ARGV[11],
  'last_compacted_exchange_id', ARGV[13],
  'updated_at_ms', ARGV[19]
)

redis.call('XADD', KEYS[5], 'MAXLEN', '~', ARGV[18], '*',
  'from_turn_id', ARGV[10],
  'to_turn_id', ARGV[11],
  'from_exchange_id', ARGV[12],
  'to_exchange_id', ARGV[13],
  'next_summary_version', ARGV[3],
  'segment_summary', ARGV[15],
  'patch_json', ARGV[14],
  'state_hash', ARGV[2],
  'checkpoint_state_json', ARGV[16]
)

redis.call('LTRIM', KEYS[1], tonumber(ARGV[5]), -1)
redis.call('HINCRBY', KEYS[2], 'recent_turns_exact', -tonumber(ARGV[5]))
redis.call('HINCRBY', KEYS[2], 'recent_exchanges_exact', -tonumber(ARGV[6]))
redis.call('HINCRBY', KEYS[2], 'recent_replay_tokens_est', -tonumber(ARGV[7]))
redis.call('HDEL', KEYS[2], 'overflow_flag')

if redis.call('EXISTS', KEYS[6]) == 0 then
  redis.call('EXPIRE', KEYS[1], tonumber(ARGV[17]))
  redis.call('EXPIRE', KEYS[2], tonumber(ARGV[17]))
  redis.call('EXPIRE', KEYS[3], tonumber(ARGV[17]))
  redis.call('EXPIRE', KEYS[4], tonumber(ARGV[17]))
  redis.call('EXPIRE', KEYS[5], tonumber(ARGV[17]))
end

return 'OK'
