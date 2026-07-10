ALTER TABLE memories VALIDATE CONSTRAINT memories_id_not_blank;
ALTER TABLE memories VALIDATE CONSTRAINT memories_room_not_blank;
ALTER TABLE memories VALIDATE CONSTRAINT memories_owner_scope_consistent;
ALTER TABLE memories VALIDATE CONSTRAINT memories_tags_json_array;
ALTER TABLE memories VALIDATE CONSTRAINT memories_importance_range;
