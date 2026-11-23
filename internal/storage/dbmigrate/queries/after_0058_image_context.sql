WITH relations(rel) AS (VALUES ('public.draw_image_context'), ('public.observed_image_context')),
columns(rel, col, typ, required) AS (VALUES
    ('public.draw_image_context', 'scope_id', 'bytea', true),
    ('public.draw_image_context', 'owner_id', 'bytea', true),
    ('public.draw_image_context', 'payload', 'bytea', true),
    ('public.draw_image_context', 'stored_at', 'timestamptz', true),
    ('public.draw_image_context', 'expires_at', 'timestamptz', false),
    ('public.draw_image_context', 'valid_until', 'timestamptz', true),
    ('public.observed_image_context', 'scope_key', 'bytea', true),
    ('public.observed_image_context', 'scope_id', 'bytea', true),
    ('public.observed_image_context', 'payload', 'bytea', true),
    ('public.observed_image_context', 'indexed_at_ms', 'bigint', true),
    ('public.observed_image_context', 'stored_at', 'timestamptz', true),
    ('public.observed_image_context', 'expires_at', 'timestamptz', false),
    ('public.observed_image_context', 'valid_until', 'timestamptz', true)
)
SELECT c.rel || '.' || c.col FROM columns c
WHERE NOT EXISTS (SELECT FROM pg_attribute a WHERE a.attrelid = to_regclass(c.rel)
    AND a.attname = c.col AND NOT a.attisdropped AND a.atttypid = c.typ::regtype AND a.attnotnull = c.required)
UNION ALL
SELECT r.rel || ' durability or visibility' FROM relations r WHERE NOT EXISTS (
    SELECT FROM pg_class c WHERE c.oid = to_regclass(r.rel) AND c.relkind = 'r' AND c.relpersistence = 'p'
    AND NOT c.relrowsecurity AND NOT c.relispartition AND NOT c.relhasrules AND NOT c.relhassubclass
    AND NOT EXISTS (SELECT FROM pg_inherits i WHERE i.inhrelid = c.oid)
    AND NOT EXISTS (SELECT FROM pg_trigger t WHERE t.tgrelid = c.oid AND NOT t.tgisinternal))
UNION ALL
SELECT q.name || ' not enforced' FROM (VALUES
    ('draw_image_context_scope_id_check', 'CHECK ((octet_length(scope_id) = 32))'),
    ('draw_image_context_owner_id_check', 'CHECK ((octet_length(owner_id) = 32))'),
    ('draw_image_context_payload_check', 'CHECK (((octet_length(payload) >= 1) AND (octet_length(payload) <= 29360128)))')) q(name, definition)
WHERE NOT EXISTS (SELECT FROM pg_constraint k WHERE k.conrelid = to_regclass('public.draw_image_context')
    AND k.contype = 'c' AND k.conname = q.name AND k.convalidated AND k.conenforced
    AND pg_get_constraintdef(k.oid) = q.definition)
UNION ALL
SELECT r.rel || ' primary key' FROM relations r WHERE NOT EXISTS (
    SELECT FROM pg_constraint k WHERE k.conrelid = to_regclass(r.rel) AND k.contype = 'p'
    AND pg_get_constraintdef(k.oid) = 'PRIMARY KEY (scope_id)')
UNION ALL
SELECT 'observed image identity' WHERE NOT EXISTS (
    SELECT FROM pg_attribute a JOIN pg_attrdef d ON (d.adrelid, d.adnum) = (a.attrelid, a.attnum)
    WHERE a.attrelid = to_regclass('public.observed_image_context') AND a.attname = 'scope_id'
    AND a.attgenerated = 's' AND pg_get_expr(d.adbin, d.adrelid) = 'sha256(scope_key)')
UNION ALL
SELECT r.rel || ' runtime privilege ' || p.priv FROM relations r CROSS JOIN
    (VALUES ('SELECT'), ('INSERT'), ('UPDATE'), ('DELETE')) p(priv)
WHERE NOT coalesce(has_table_privilege(current_setting('chatbotgo.runtime_role'), to_regclass(r.rel), p.priv), false)
UNION ALL
SELECT r.rel || ' public access' FROM relations r JOIN pg_class c ON c.oid = to_regclass(r.rel)
WHERE EXISTS (SELECT FROM aclexplode(coalesce(c.relacl, acldefault('r', c.relowner))) a WHERE a.grantee = 0)
UNION ALL
SELECT i.name || ' missing or invalid' FROM (VALUES
    ('public.draw_image_context_expiry', 'public.draw_image_context', 'least(expires_at, valid_until)'),
    ('public.observed_image_context_expiry', 'public.observed_image_context', 'least(expires_at, valid_until)'),
    ('public.observed_image_context_age', 'public.observed_image_context', 'indexed_at_ms')) i(name, rel, key)
WHERE NOT EXISTS (SELECT FROM pg_index WHERE indexrelid = to_regclass(i.name) AND indrelid = to_regclass(i.rel)
    AND indisvalid AND indisready AND indpred IS NULL AND indnkeyatts = 1
    AND lower(coalesce(pg_get_expr(indexprs, indrelid, true), pg_get_indexdef(indexrelid, 1, true))) = i.key);
