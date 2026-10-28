package dbmigrate_test

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

// 전송 이력이 있을 수 있는 저장 행은 migration으로 형식이나 기존 payload가 바뀌면 안 된다.
func TestRichTextMigrationPreservesLegacyPayloads(t *testing.T) {
	db, pool := newTempDBAndPool(t, dbtest.RequireDSN(t))
	if err := dbmigrate.Apply(t.Context(), pool); err != nil {
		t.Fatalf("Apply() error = %v", err)
	}

	if _, err := db.Exec(t.Context(), `
		ALTER TABLE question_reply_outbox DROP COLUMN rich_text;
		ALTER TABLE mention_digest_claims DROP COLUMN rich_text;
		INSERT INTO question_reply_outbox (
			canonical_message_id, user_id, room_id, thread_id, thread_scope,
			client_request_id, reply_text, storage_text,
			input_tokens, output_tokens, total_tokens, cached_input_tokens,
			reasoning_output_tokens, model
		) VALUES ('message:legacy-format', 'legacy-user', 'legacy-room', '', 0,
			'legacy-request', '**legacy answer**', '', 0, 0, 0, 0, 0, '');
		INSERT INTO mention_digest_claims (
			id, room_id, target_user_id, return_message_id, reply_thread_id,
			returned_at, state, markdown_body, body_sha256
		) VALUES (repeat('a', 64), '1', '9001', '200', '200', now(), 'ready',
			'**legacy digest**', repeat('b', 64));
	`); err != nil {
		t.Fatalf("install legacy payloads: %v", err)
	}

	tables := []string{"question_reply_outbox", "mention_digest_claims"}
	before := make([]string, len(tables))

	for index, table := range tables {
		if err := db.QueryRow(t.Context(), "SELECT to_jsonb(stored)::text FROM "+table+" AS stored").Scan(&before[index]); err != nil {
			t.Fatalf("load legacy %s: %v", table, err)
		}
	}

	if _, err := db.Exec(t.Context(), readMigrationSQL(t, "0048_reply_rich_text.sql")); err != nil {
		t.Fatalf("apply richtext migration: %v", err)
	}

	for index, table := range tables {
		var (
			after    string
			richText bool
		)

		if err := db.QueryRow(t.Context(), "SELECT (to_jsonb(stored) - 'rich_text')::text, rich_text FROM "+table+" AS stored").Scan(&after, &richText); err != nil {
			t.Fatalf("load migrated %s: %v", table, err)
		}

		if richText || before[index] != after {
			t.Fatalf("migration changed %s legacy format or payload", table)
		}
	}
}
