package main

import (
	"bytes"
	"os"
	"strings"
	"testing"
)

func TestDrawKeyShapeAuditCountsWithoutEchoingKeys(t *testing.T) {
	t.Parallel()

	input := strings.NewReader(strings.Join([]string{
		"bot:draw:state:{room:user}:thread:1:user",
		"bot:draw:state:room:thread:1:user",
		"unrelated:key",
	}, "\n"))

	counts, err := countDrawKeyShapes(input)
	if err != nil {
		t.Fatalf("countDrawKeyShapes() error = %v", err)
	}

	var output bytes.Buffer

	if err := writeDrawKeyShapeCounts(&output, counts); err != nil {
		t.Fatalf("writeDrawKeyShapeCounts() error = %v", err)
	}

	want := "draw_state_missing=0\ndraw_state_canonical=1\nuntagged_draw_state_keys=1\n"
	if output.String() != want {
		t.Fatalf("audit output = %q, want %q", output.String(), want)
	}

	if strings.Contains(output.String(), "room") || strings.Contains(output.String(), "user") {
		t.Fatalf("audit output exposed key material: %q", output.String())
	}
}

func TestPostgresAuditIsReadOnlyAndCountOnly(t *testing.T) {
	t.Parallel()

	raw, err := os.ReadFile("../db/maintenance/chatbotgo-persisted-wire-zero.sql")
	if err != nil {
		t.Fatalf("read PostgreSQL audit: %v", err)
	}

	sql := strings.ToLower(string(raw))

	for _, required := range []string{
		"status in ('pending', 'processing', 'retry')",
		"active_pre_cutover_webhook_rows",
		"ordering_partition is null",
		"active_pre_cutover_null_ordering_rows",
		"persisted_model_or_temperature_values",
		"btrim(model) <> ''",
		"temperature is not null",
		"btrim(chat_model) <> ''",
		"chat_temperature is not null",
		"count(id)",
		"count(session_id)",
		"count(user_id)",
	} {
		if !strings.Contains(sql, required) {
			t.Fatalf("PostgreSQL audit missing %q", required)
		}
	}

	for _, forbidden := range []string{"insert ", "update ", "delete ", "payload", "message_id"} {
		if strings.Contains(sql, forbidden) {
			t.Fatalf("PostgreSQL audit contains forbidden token %q", forbidden)
		}
	}
}

func TestPostgresOverrideCleanupIsScopedAndTransactional(t *testing.T) {
	t.Parallel()

	raw, err := os.ReadFile("../db/maintenance/chatbotgo-persisted-wire-clear-overrides.sql")
	if err != nil {
		t.Fatalf("read PostgreSQL cleanup: %v", err)
	}

	sql := strings.ToLower(string(raw))

	for _, required := range []string{
		"begin;",
		"set local lock_timeout",
		"set local statement_timeout",
		"update session_metadata",
		"update user_preferences",
		"model = ''",
		"temperature = null",
		"chat_model = ''",
		"chat_temperature = null",
		"returning session_id",
		"returning user_id",
		"commit;",
	} {
		if !strings.Contains(sql, required) {
			t.Fatalf("PostgreSQL cleanup missing %q", required)
		}
	}

	for _, forbidden := range []string{"delete from", "truncate ", "drop table", "updated_at", "payload", "message_id"} {
		if strings.Contains(sql, forbidden) {
			t.Fatalf("PostgreSQL cleanup contains forbidden token %q", forbidden)
		}
	}
}

func TestDrawKeyShapeAuditReportsMissing(t *testing.T) {
	t.Parallel()

	counts, err := countDrawKeyShapes(strings.NewReader("unrelated:key\n"))
	if err != nil {
		t.Fatalf("countDrawKeyShapes() error = %v", err)
	}

	var output bytes.Buffer

	if err := writeDrawKeyShapeCounts(&output, counts); err != nil {
		t.Fatalf("writeDrawKeyShapeCounts() error = %v", err)
	}

	want := "draw_state_missing=1\ndraw_state_canonical=0\nuntagged_draw_state_keys=0\n"
	if output.String() != want {
		t.Fatalf("audit output = %q, want %q", output.String(), want)
	}
}
