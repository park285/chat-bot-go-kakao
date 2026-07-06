INSERT INTO chatbotgo_observed_rooms (room_id)
VALUES ($1)
ON CONFLICT DO NOTHING
