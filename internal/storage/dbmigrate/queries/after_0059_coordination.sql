WITH columns_expected(tbl, col, typ, required) AS (
    VALUES ('chatbot_writer_lease', 'singleton', 'boolean', true),
           ('chatbot_writer_lease', 'owner_token', 'text', true),
           ('chatbot_writer_lease', 'expires_at', 'timestamp with time zone', true),
           ('chatbot_admin_audit', 'id', 'bigint', true),
           ('chatbot_admin_audit', 'created_utc', 'text', true),
           ('chatbot_admin_audit', 'payload', 'bytea', true),
           ('chatbot_admin_audit', 'expires_at', 'timestamp with time zone', false),
           ('chatbot_abuse_state', 'subject', 'text', true),
           ('chatbot_abuse_state', 'kind', 'text', true),
           ('chatbot_abuse_state', 'value', 'bigint', true),
           ('chatbot_abuse_state', 'expires_at', 'timestamp with time zone', false)
), keys_expected(tbl, pk) AS (
    VALUES ('chatbot_writer_lease', 'PRIMARY KEY (singleton)'),
           ('chatbot_admin_audit', 'PRIMARY KEY (id)'),
           ('chatbot_abuse_state', 'PRIMARY KEY (subject, kind)')
)
SELECT tbl || '.' || col FROM columns_expected c WHERE NOT EXISTS (
    SELECT FROM pg_attribute a WHERE a.attrelid = to_regclass('public.' || c.tbl)
      AND a.attname = c.col AND a.atttypid = c.typ::regtype AND NOT a.attisdropped
      AND a.attnotnull = c.required
      AND (c.col <> 'id' OR a.attidentity = 'd')
      AND (c.col <> 'created_utc' OR a.attcollation = 'pg_catalog."C"'::regcollation)
)
UNION ALL
SELECT tbl || '.primary_key' FROM keys_expected k WHERE NOT EXISTS (
    SELECT FROM pg_constraint WHERE conrelid = to_regclass('public.' || k.tbl)
      AND contype = 'p' AND convalidated AND pg_get_constraintdef(oid) = k.pk
)
UNION ALL
SELECT tbl || '.durability' FROM keys_expected k WHERE NOT EXISTS (
    SELECT FROM pg_class WHERE oid = to_regclass('public.' || k.tbl)
      AND relkind = 'r' AND relpersistence = 'p' AND NOT relrowsecurity
      AND NOT relispartition AND NOT relhasrules AND NOT relhassubclass
      AND NOT EXISTS (SELECT FROM pg_inherits WHERE inhrelid = to_regclass('public.' || k.tbl))
      AND NOT EXISTS (SELECT FROM pg_trigger WHERE tgrelid = to_regclass('public.' || k.tbl) AND NOT tgisinternal)
)
UNION ALL
SELECT tbl || ' runtime privilege ' || p.priv FROM keys_expected CROSS JOIN (VALUES ('SELECT'), ('INSERT'), ('UPDATE'), ('DELETE')) p(priv)
WHERE (tbl <> 'chatbot_admin_audit' OR p.priv <> 'UPDATE')
  AND has_table_privilege(current_setting('chatbotgo.runtime_role'), to_regclass('public.' || tbl), p.priv) IS NOT TRUE
UNION ALL
SELECT tbl || ' public access' FROM keys_expected k JOIN pg_class c ON c.oid = to_regclass('public.' || k.tbl)
WHERE EXISTS (SELECT FROM aclexplode(coalesce(c.relacl, acldefault('r', c.relowner))) a WHERE a.grantee = 0)
UNION ALL
SELECT 'audit identity sequence' WHERE pg_get_serial_sequence('public.chatbot_admin_audit', 'id') IS NULL
UNION ALL
SELECT 'coordination checks disabled' FROM pg_constraint c JOIN keys_expected k ON c.conrelid=to_regclass('public.' || k.tbl)
WHERE c.contype IN ('p','c') AND NOT c.conenforced
UNION ALL
SELECT 'abuse_kind' WHERE NOT EXISTS (
    SELECT FROM pg_constraint WHERE conrelid = to_regclass('public.chatbot_abuse_state')
      AND conname = 'chatbot_abuse_kind' AND contype = 'c' AND convalidated
      AND pg_get_constraintdef(oid) LIKE '%kind%''vio''%''mc''%''mute''%'
)
UNION ALL
SELECT 'abuse_value' WHERE NOT EXISTS (
    SELECT FROM pg_constraint WHERE conrelid = to_regclass('public.chatbot_abuse_state')
      AND conname = 'chatbot_abuse_value' AND contype = 'c' AND convalidated
      AND pg_get_constraintdef(oid) LIKE '%value > 0%AND%kind <> ''mute''%OR%value = 1%'
)
UNION ALL
SELECT 'writer_scope' WHERE NOT EXISTS (
    SELECT FROM pg_constraint WHERE conrelid = to_regclass('public.chatbot_writer_lease')
      AND contype = 'c' AND convalidated AND pg_get_constraintdef(oid) = 'CHECK (singleton)'
)
UNION ALL
SELECT 'abuse_expiry_index' WHERE NOT EXISTS (
    SELECT FROM pg_index WHERE indexrelid = to_regclass('public.chatbot_abuse_expiry')
      AND indrelid = to_regclass('public.chatbot_abuse_state') AND indisready AND indisvalid
      AND pg_get_indexdef(indexrelid, 1, true) = 'expires_at'
      AND pg_get_expr(indpred, indrelid) = '(expires_at IS NOT NULL)'
);
