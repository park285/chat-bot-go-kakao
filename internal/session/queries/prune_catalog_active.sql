DELETE FROM session_catalog_active WHERE ctid IN (SELECT ctid FROM session_catalog_active WHERE expires_at <= statement_timestamp() ORDER BY expires_at LIMIT $1 FOR UPDATE SKIP LOCKED)
