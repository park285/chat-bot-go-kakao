SELECT pg_advisory_xact_lock(hashtextextended('question-reply-session:' || $1, 0))
