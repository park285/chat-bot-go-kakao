SELECT chat_model, chat_temperature
FROM user_preferences
WHERE user_id = $1
