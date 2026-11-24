SELECT EXISTS (SELECT FROM session_catalog_index)
OR EXISTS (SELECT FROM session_catalog_active) OR EXISTS (SELECT FROM session_metadata WHERE pin_expires_at IS NOT NULL)
