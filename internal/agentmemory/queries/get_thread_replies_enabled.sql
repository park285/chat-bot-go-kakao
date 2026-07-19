SELECT thread_replies_enabled
FROM user_preferences
WHERE user_id = $1
