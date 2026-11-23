WITH expected_columns(relation, name, kind, required) AS (
    VALUES ('session_metadata','pin_expires_at','timestamptz',false),
           ('session_catalog_index','room_id','text',true), ('session_catalog_index','user_id','text',true),
           ('session_catalog_index','session_id','text',true), ('session_catalog_index','score','float8',true),
           ('session_catalog_index','expires_at','timestamptz',false), ('session_catalog_active','room_id','text',true),
           ('session_catalog_active','user_id','text',true), ('session_catalog_active','session_id','text',true),
           ('session_catalog_active','expires_at','timestamptz',false)
), catalog_tables(relation, pk) AS (
    VALUES ('session_catalog_active','PRIMARY KEY (room_id, user_id)'), ('session_catalog_index','PRIMARY KEY (room_id, user_id, session_id)')
), indexes(name, relation, attrs, predicate) AS (
    VALUES ('session_catalog_order','session_catalog_index', ARRAY['room_id','user_id','score','session_id'], NULL),
           ('session_catalog_index_expiry','session_catalog_index', ARRAY['expires_at'], '(expires_at IS NOT NULL)'),
           ('session_catalog_active_expiry','session_catalog_active', ARRAY['expires_at'], '(expires_at IS NOT NULL)'),
           ('session_catalog_pin_expiry','session_metadata', ARRAY['pin_expires_at'], '(pin_expires_at IS NOT NULL)')
), catalog_fn AS (
    SELECT to_regprocedure('public.session_catalog_touch(text,text,text,double precision,bigint,boolean)') AS oid
)
SELECT relation || '.' || name FROM expected_columns e WHERE NOT EXISTS (
    SELECT FROM pg_attribute a WHERE a.attrelid = to_regclass('public.' || relation) AND a.attname = name
      AND a.atttypid = kind::regtype AND a.attnotnull = required AND NOT a.attisdropped
)
UNION ALL
SELECT relation || ' durability or visibility' FROM catalog_tables WHERE NOT EXISTS (
    SELECT FROM pg_class t WHERE t.oid = to_regclass('public.' || relation) AND t.relkind='r' AND t.relpersistence='p'
      AND NOT t.relrowsecurity AND NOT t.relispartition AND NOT t.relhasrules AND NOT t.relhassubclass
      AND NOT EXISTS (SELECT FROM pg_inherits i WHERE i.inhrelid=t.oid)
      AND NOT EXISTS (SELECT FROM pg_trigger g WHERE g.tgrelid=t.oid AND NOT g.tgisinternal)
)
UNION ALL
SELECT relation || ' primary key' FROM catalog_tables WHERE NOT EXISTS (
    SELECT FROM pg_constraint c WHERE c.conrelid = to_regclass('public.' || relation) AND c.contype = 'p' AND c.convalidated AND c.conenforced AND pg_get_constraintdef(c.oid) = pk
)
UNION ALL
SELECT relation || ' owner cascade' FROM catalog_tables WHERE NOT EXISTS (
    SELECT FROM pg_constraint c WHERE c.conrelid = to_regclass('public.' || relation) AND c.contype = 'f'
      AND c.confrelid = 'public.session_metadata'::regclass AND c.convalidated AND c.conenforced AND c.confdeltype = 'c'
      AND c.conkey = ARRAY[1,2,3]::smallint[] AND c.confkey = ARRAY[
          (SELECT attnum FROM pg_attribute WHERE attrelid=c.confrelid AND attname='room_id'),
          (SELECT attnum FROM pg_attribute WHERE attrelid=c.confrelid AND attname='user_id'),
          (SELECT attnum FROM pg_attribute WHERE attrelid=c.confrelid AND attname='session_id')]
)
UNION ALL
SELECT relation || ' runtime DML' FROM catalog_tables CROSS JOIN (VALUES ('SELECT'),('INSERT'),('UPDATE'),('DELETE')) privilege(name)
WHERE has_table_privilege(current_setting('chatbotgo.runtime_role'), to_regclass('public.' || relation), privilege.name) IS NOT TRUE
UNION ALL
SELECT name FROM indexes e WHERE NOT EXISTS (
    SELECT FROM pg_index i WHERE i.indexrelid = to_regclass('public.' || e.name)
      AND i.indrelid = to_regclass('public.' || e.relation) AND i.indisvalid AND i.indisready
      AND pg_get_expr(i.indpred, i.indrelid) IS NOT DISTINCT FROM e.predicate
      AND e.attrs = ARRAY(SELECT a.attname::text FROM unnest(i.indkey) WITH ORDINALITY k(num,pos)
                          JOIN pg_attribute a ON (a.attrelid,a.attnum) = (i.indrelid,k.num) ORDER BY k.pos)
      AND (e.name <> 'session_catalog_order' OR (
          (i.indoption[2] & 1) = 1 AND (i.indoption[3] & 1) = 1
          AND i.indcollation[3] = 'pg_catalog."C"'::regcollation))
)
UNION ALL
SELECT 'session catalog function contract' FROM catalog_fn WHERE NOT EXISTS (
    SELECT FROM pg_proc p WHERE p.oid = catalog_fn.oid AND NOT p.prosecdef AND p.pronargdefaults=1 AND p.prorettype='boolean'::regtype
      AND p.proconfig = ARRAY['search_path=pg_catalog, public, pg_temp'] AND pg_get_expr(p.proargdefaults,0) = 'false'
      AND has_function_privilege(current_setting('chatbotgo.runtime_role'), p.oid, 'EXECUTE') AND NOT EXISTS (
          SELECT FROM aclexplode(coalesce(p.proacl, acldefault('f', p.proowner))) a WHERE a.grantee=0 AND a.privilege_type='EXECUTE'
      )
);
