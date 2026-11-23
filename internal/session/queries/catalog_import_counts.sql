SELECT statement_timestamp(),
(SELECT count(*) FROM session_catalog_index WHERE expires_at IS NULL OR expires_at > statement_timestamp()),
(SELECT count(*) FROM session_catalog_active WHERE expires_at IS NULL OR expires_at > statement_timestamp()),
(SELECT count(*) FROM session_metadata WHERE pinned AND (pin_expires_at IS NULL OR pin_expires_at > statement_timestamp()))
