WITH relations(tbl) AS (VALUES ('iris_nonce'), ('chatbot_valkey_cutover')),
columns_expected(tbl, col, typ, required) AS (VALUES
    ('iris_nonce','scope','text',true), ('iris_nonce','nonce_key','text',true),
    ('iris_nonce','expires_at','timestamptz',true), ('iris_nonce','created_at','timestamptz',true),
    ('chatbot_valkey_cutover','singleton','boolean',true), ('chatbot_valkey_cutover','target_id','uuid',true),
    ('chatbot_valkey_cutover','disposition','text',true), ('chatbot_valkey_cutover','source_run_id','text',false),
    ('chatbot_valkey_cutover','source_fence','bytea',false),
    ('chatbot_valkey_cutover','imported_at','timestamptz',false), ('chatbot_valkey_cutover','counts','jsonb',false))
SELECT tbl || '.' || col FROM columns_expected c WHERE NOT EXISTS (
    SELECT FROM pg_attribute a WHERE a.attrelid=to_regclass('public.' || c.tbl) AND a.attname=c.col
    AND a.atttypid=c.typ::regtype AND a.attnotnull=c.required AND NOT a.attisdropped)
UNION ALL SELECT tbl || ' durability' FROM relations WHERE NOT EXISTS (
    SELECT FROM pg_class WHERE oid=to_regclass('public.' || tbl) AND relkind='r' AND relpersistence='p'
    AND NOT relrowsecurity AND NOT relhasrules AND NOT relhassubclass AND NOT relispartition)
UNION ALL SELECT tbl || ' primary key' FROM (VALUES ('iris_nonce','PRIMARY KEY (scope, nonce_key)'),
    ('chatbot_valkey_cutover','PRIMARY KEY (singleton)')) p(tbl, definition) WHERE NOT EXISTS (
    SELECT FROM pg_constraint WHERE conrelid=to_regclass('public.' || p.tbl) AND contype='p' AND convalidated
    AND conenforced AND pg_get_constraintdef(oid)=p.definition AND (p.tbl<>'iris_nonce' OR conname='pk_iris_nonce'))
UNION ALL SELECT 'nonce digest constraint' WHERE NOT EXISTS (
    SELECT FROM pg_constraint WHERE conrelid=to_regclass('public.iris_nonce') AND conname='chk_iris_nonce_digest'
    AND contype='c' AND convalidated AND conenforced AND pg_get_constraintdef(oid) LIKE '%nonce_key%^[0-9a-f]{64}$%')
UNION ALL SELECT 'nonce expiry index' WHERE NOT EXISTS (
    SELECT FROM pg_index WHERE indexrelid=to_regclass('public.idx_iris_nonce_prune') AND indrelid=to_regclass('public.iris_nonce')
    AND indisvalid AND indisready AND indpred IS NULL AND indnkeyatts=2
    AND pg_get_indexdef(indexrelid,1,true)='scope' AND pg_get_indexdef(indexrelid,2,true)='expires_at')
UNION ALL SELECT name || ' receipt seal' FROM (VALUES ('chatbot_cutover_seal',31),('chatbot_cutover_no_truncate',34)) t(name,kind)
WHERE NOT EXISTS (SELECT FROM pg_trigger WHERE tgrelid=to_regclass('public.chatbot_valkey_cutover') AND tgname=t.name
    AND tgenabled IN ('O','A') AND tgtype=t.kind AND tgfoid=to_regprocedure('public.chatbot_seal_cutover()'))
UNION ALL SELECT 'unexpected trigger' FROM relations r JOIN pg_trigger t ON t.tgrelid=to_regclass('public.' || r.tbl)
WHERE NOT t.tgisinternal AND (r.tbl='iris_nonce' OR t.tgname NOT IN ('chatbot_cutover_seal','chatbot_cutover_no_truncate'))
UNION ALL SELECT 'receipt row' WHERE NOT EXISTS (SELECT FROM public.chatbot_valkey_cutover WHERE singleton)
UNION ALL SELECT r.tbl || ' public access' FROM relations r JOIN pg_class c ON c.oid=to_regclass('public.' || r.tbl)
WHERE EXISTS (SELECT FROM aclexplode(coalesce(c.relacl,acldefault('r',c.relowner))) p WHERE p.grantee=0)
UNION ALL SELECT 'receipt counts constraint' WHERE NOT EXISTS (
    SELECT FROM pg_constraint WHERE conrelid=to_regclass('public.chatbot_valkey_cutover') AND conname='chatbot_cutover_counts'
    AND contype='c' AND convalidated AND conenforced)
UNION ALL SELECT r.tbl || ' privilege ' || p.priv FROM relations r CROSS JOIN (VALUES ('SELECT'),('UPDATE'),('INSERT'),('DELETE')) p(priv)
WHERE (r.tbl='iris_nonce' OR p.priv IN ('SELECT','UPDATE')) AND
    has_table_privilege(current_setting('chatbotgo.runtime_role'),to_regclass('public.' || r.tbl),p.priv) IS NOT TRUE;
