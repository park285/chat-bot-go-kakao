INSERT INTO session_sequence_counters (room_id, user_id, next_seq)
VALUES ($1, $2, 2)
ON CONFLICT (room_id, user_id)
DO UPDATE SET next_seq = session_sequence_counters.next_seq + 1
RETURNING next_seq - 1
