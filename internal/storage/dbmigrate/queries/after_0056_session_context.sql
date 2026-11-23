WITH columns_expected(relation, name, typ, required) AS (
    VALUES
        ('session_context_parts', 'session_id', 'text', true),
        ('session_context_parts', 'part', 'text', true),
        ('session_context_parts', 'body', 'text', true),
        ('session_context_parts', 'expires_at', 'timestamptz', false),
        ('session_context_items', 'session_id', 'text', true),
        ('session_context_items', 'part', 'text', true),
        ('session_context_items', 'item_key', 'text', true),
        ('session_context_items', 'ordinal', 'int8', false),
        ('session_context_items', 'body', 'text', true)
), keys_expected(relation, kind, columns, target, target_columns) AS (
    VALUES
        ('session_context_parts', 'p', ARRAY['session_id','part'], NULL, NULL::text[]),
        ('session_context_items', 'p', ARRAY['session_id','part','item_key'], NULL, NULL::text[]),
        ('session_context_parts', 'f', ARRAY['session_id'], 'session_metadata', ARRAY['session_id']),
        ('session_context_items', 'f', ARRAY['session_id','part'], 'session_context_parts', ARRAY['session_id','part'])
)
SELECT relation || '.' || name FROM columns_expected e
WHERE NOT EXISTS (
    SELECT FROM pg_attribute a WHERE a.attrelid = to_regclass('public.' || e.relation)
      AND a.attname = e.name AND a.atttypid = e.typ::regtype AND a.attnotnull = e.required AND NOT a.attisdropped
)
UNION ALL SELECT relation || ' key missing' FROM keys_expected e WHERE NOT EXISTS (
    SELECT FROM pg_constraint c WHERE c.conrelid = to_regclass('public.' || e.relation)
      AND c.contype::text = e.kind AND c.convalidated AND c.conenforced
      AND e.columns = ARRAY(SELECT a.attname::text FROM unnest(c.conkey) WITH ORDINALITY k(num,pos)
                            JOIN pg_attribute a ON (a.attrelid,a.attnum) = (c.conrelid,k.num) ORDER BY k.pos)
      AND (e.target IS NULL OR (c.confrelid = to_regclass('public.' || e.target) AND c.confdeltype = 'c'
           AND e.target_columns = ARRAY(SELECT a.attname::text FROM unnest(c.confkey) WITH ORDINALITY k(num,pos)
                                       JOIN pg_attribute a ON (a.attrelid,a.attnum) = (c.confrelid,k.num) ORDER BY k.pos)))
)
UNION ALL SELECT 'session context order index' WHERE NOT EXISTS (
    SELECT FROM pg_index i WHERE i.indexrelid = to_regclass('public.session_context_item_order') AND i.indrelid = to_regclass('public.session_context_items')
      AND i.indisunique AND i.indisvalid AND i.indisready AND i.indnkeyatts=3 AND pg_get_indexdef(i.indexrelid,1,true) = 'session_id'
      AND pg_get_indexdef(i.indexrelid,2,true) = 'part' AND pg_get_indexdef(i.indexrelid,3,true) = 'ordinal'
      AND translate(pg_get_expr(i.indpred,i.indrelid), '()', '') = 'ordinal IS NOT NULL'
)
UNION ALL SELECT 'session context expiry index' WHERE NOT EXISTS (
    SELECT FROM pg_index i WHERE i.indexrelid = to_regclass('public.session_context_expiry') AND i.indrelid = to_regclass('public.session_context_parts')
      AND i.indisvalid AND i.indisready AND pg_get_indexdef(i.indexrelid,1,true) = 'expires_at'
      AND i.indnkeyatts=3 AND pg_get_indexdef(i.indexrelid,2,true) = 'session_id' AND pg_get_indexdef(i.indexrelid,3,true) = 'part'
      AND translate(pg_get_expr(i.indpred,i.indrelid), '()', '') = 'expires_at IS NOT NULL'
)
UNION ALL SELECT relation || ' durability or visibility' FROM (VALUES ('session_context_parts'),('session_context_items')) t(relation)
WHERE NOT EXISTS (
    SELECT FROM pg_class c WHERE c.oid=to_regclass('public.' || relation) AND c.relkind='r' AND c.relpersistence='p'
      AND NOT c.relrowsecurity AND NOT c.relispartition AND NOT c.relhasrules AND NOT c.relhassubclass
      AND NOT EXISTS (SELECT FROM pg_inherits i WHERE i.inhrelid=c.oid)
      AND NOT EXISTS (SELECT FROM pg_trigger g WHERE g.tgrelid=c.oid AND NOT g.tgisinternal)
)
UNION ALL SELECT relation || ' check ' || expression FROM (VALUES
    ('session_context_parts', $expr$part=ANYARRAY['recent','recent_meta','state','meta','segments','applied_exchanges']$expr$),
    ('session_context_parts', $expr$part=ANYARRAY['state','meta','recent_meta']=body<>''$expr$),
    ('session_context_items', $expr$part=ANYARRAY['recent','segments','applied_exchanges']$expr$),
    ('session_context_items', $expr$part='applied_exchanges'=ordinalISNULL$expr$),
    ('session_context_items', $expr$part='applied_exchanges'=body=''$expr$)
) checks(relation,expression)
WHERE NOT EXISTS (
    SELECT FROM pg_constraint c WHERE c.conrelid=to_regclass('public.' || relation)
      AND c.contype='c' AND c.convalidated AND c.conenforced
      AND regexp_replace(pg_get_expr(c.conbin,c.conrelid),'::text|[()[:space:]]','','g')=expression
)
UNION ALL SELECT relation || ' runtime DML' FROM (VALUES ('session_context_parts'),('session_context_items')) t(relation)
CROSS JOIN (VALUES ('SELECT'), ('INSERT'), ('UPDATE'), ('DELETE')) p(privilege)
WHERE has_table_privilege(current_setting('chatbotgo.runtime_role'), to_regclass('public.' || relation), privilege) IS NOT TRUE;
