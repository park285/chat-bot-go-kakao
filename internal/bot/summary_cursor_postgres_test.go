package bot

import (
	"context"
	"testing"
)

func TestPostgresChatSummaryCursorStore_LoadStoreAndThreadIsolation(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())
		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS chat_summary_cursors"); err != nil {
			t.Errorf("drop chat_summary_cursors: %v", err)
		}
	})

	if err := MigrateChatSummaryCursorSchema(ctx, db); err != nil {
		t.Fatalf("MigrateChatSummaryCursorSchema() error = %v", err)
	}

	store := NewPostgresChatSummaryCursorStore(db)
	rootScope := chatSummaryScope{RoomID: "42", UserID: captureTestUserID}
	threadScope := chatSummaryScope{RoomID: "42", UserID: captureTestUserID, ThreadID: "9001"}
	otherUserScope := chatSummaryScope{RoomID: "42", UserID: "user-2"}

	requireChatSummaryCursorState(ctx, t, store, rootScope, 0, false)

	if err := store.Store(ctx, rootScope, 100); err != nil {
		t.Fatalf("Store(root) error = %v", err)
	}

	if err := store.Store(ctx, threadScope, 200); err != nil {
		t.Fatalf("Store(thread) error = %v", err)
	}

	if err := store.Store(ctx, otherUserScope, 300); err != nil {
		t.Fatalf("Store(other user) error = %v", err)
	}

	if err := store.Store(ctx, rootScope, 101); err != nil {
		t.Fatalf("Store(root update) error = %v", err)
	}

	requireChatSummaryCursorState(ctx, t, store, rootScope, 101, true)
	requireChatSummaryCursorState(ctx, t, store, threadScope, 200, true)
	requireChatSummaryCursorState(ctx, t, store, otherUserScope, 300, true)
}

func TestMigrateChatSummaryCursorSchema_AddsUserScopeToExistingTable(t *testing.T) {
	db := testDB(t)
	ctx := t.Context()

	t.Cleanup(func() {
		cleanupCtx := context.WithoutCancel(t.Context())
		if _, err := db.ExecContext(cleanupCtx, "DROP TABLE IF EXISTS chat_summary_cursors"); err != nil {
			t.Errorf("drop chat_summary_cursors: %v", err)
		}
	})

	if _, err := db.ExecContext(ctx, "DROP TABLE IF EXISTS chat_summary_cursors"); err != nil {
		t.Fatalf("drop old chat_summary_cursors: %v", err)
	}

	_, err := db.ExecContext(ctx, `
CREATE TABLE chat_summary_cursors (
    room_id         TEXT        NOT NULL,
    thread_id       TEXT        NOT NULL DEFAULT '',
    last_message_id BIGINT      NOT NULL,
    updated_at      TIMESTAMPTZ NOT NULL DEFAULT now(),
    PRIMARY KEY (room_id, thread_id)
)`)
	if err != nil {
		t.Fatalf("create old chat_summary_cursors: %v", err)
	}

	if _, err := db.ExecContext(ctx, `INSERT INTO chat_summary_cursors (room_id, thread_id, last_message_id) VALUES ('42', '', 111)`); err != nil {
		t.Fatalf("insert old chat_summary_cursors row: %v", err)
	}

	if err := MigrateChatSummaryCursorSchema(ctx, db); err != nil {
		t.Fatalf("MigrateChatSummaryCursorSchema() error = %v", err)
	}

	store := NewPostgresChatSummaryCursorStore(db)
	userOneScope := chatSummaryScope{RoomID: "42", UserID: captureTestUserID}
	userTwoScope := chatSummaryScope{RoomID: "42", UserID: "user-2"}

	if err := store.Store(ctx, userOneScope, 201); err != nil {
		t.Fatalf("Store(user one) error = %v", err)
	}

	if err := store.Store(ctx, userTwoScope, 301); err != nil {
		t.Fatalf("Store(user two) error = %v", err)
	}

	requireChatSummaryCursorState(ctx, t, store, userOneScope, 201, true)
	requireChatSummaryCursorState(ctx, t, store, userTwoScope, 301, true)
}

func requireChatSummaryCursorState(ctx context.Context, t *testing.T, store *PostgresChatSummaryCursorStore, scope chatSummaryScope, wantCursor int64, wantFound bool) {
	t.Helper()

	cursor, found, err := store.Load(ctx, scope)
	if err != nil {
		t.Fatalf("Load(%#v) error = %v", scope, err)
	}

	if cursor != wantCursor || found != wantFound {
		t.Fatalf("Load(%#v) = (%d, %t), want (%d, %t)", scope, cursor, found, wantCursor, wantFound)
	}
}
