INSERT INTO session_catalog_index(room_id,user_id,session_id,score,expires_at)
SELECT $1,$2,id,score,$3 FROM unnest($4::text[], $5::float8[]) s(id,score)
