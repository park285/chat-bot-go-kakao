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
	rootScope := chatSummaryScope{RoomID: "42"}
	threadScope := chatSummaryScope{RoomID: "42", ThreadID: "9001"}

	requireChatSummaryCursorState(ctx, t, store, rootScope, 0, false)

	if err := store.Store(ctx, rootScope, 100); err != nil {
		t.Fatalf("Store(root) error = %v", err)
	}

	if err := store.Store(ctx, threadScope, 200); err != nil {
		t.Fatalf("Store(thread) error = %v", err)
	}

	if err := store.Store(ctx, rootScope, 101); err != nil {
		t.Fatalf("Store(root update) error = %v", err)
	}

	requireChatSummaryCursorState(ctx, t, store, rootScope, 101, true)
	requireChatSummaryCursorState(ctx, t, store, threadScope, 200, true)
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
