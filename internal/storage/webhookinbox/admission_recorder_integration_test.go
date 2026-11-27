package webhookinbox_test

import (
	"context"
	"errors"
	"fmt"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

type admissionRecorderFunc func(context.Context, *statedb.Tx, *webhook.Message, time.Time) (func(), error)

func (fn admissionRecorderFunc) RecordAdmission(ctx context.Context, tx *statedb.Tx, message *webhook.Message, admittedAt time.Time) (func(), error) {
	hook, err := fn(ctx, tx, message, admittedAt)
	if err != nil {
		return nil, fmt.Errorf("record admission: %w", err)
	}

	return hook, nil
}

func TestRepositoryAdmissionRecorderRollsBackWithWebhookRow(t *testing.T) {
	t.Parallel()

	db := newSideEffectTestDB(t)

	recorder := admissionRecorderFunc(func(ctx context.Context, tx *statedb.Tx, message *webhook.Message, admittedAt time.Time) (func(), error) {
		if _, err := tx.ExecContext(ctx, "INSERT INTO mention_side_effects (message_id, admitted_at) VALUES (?1, ?2)", message.JSON.MessageID, admittedAt.UnixMilli()); err != nil {
			return nil, fmt.Errorf("insert rollback side effect: %w", err)
		}

		return nil, errors.New("forced recorder failure")
	})

	repository, repositoryErr := webhookinbox.NewRepository(db, webhookinbox.TestInboxPolicy, quota.InboxDrawReconciler{}, webhookinbox.WithAdmissionRecorder(recorder))
	if repositoryErr != nil {
		t.Fatal(repositoryErr)
	}

	err := webhookinbox.AdmitTestMessage(t.Context(), t, repository, durableWebhook("rollback-test"))
	if err == nil {
		t.Fatal("Admit() error = nil, want recorder failure")
	}

	for _, table := range []string{"iris_webhook_inbox", "mention_side_effects"} {
		var count int

		if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(*) FROM "+table).Scan(&count); err != nil {
			t.Fatalf("count %s: %v", table, err)
		}

		if count != 0 {
			t.Fatalf("%s row count = %d, want rollback to zero", table, count)
		}
	}
}

func TestRepositoryAdmissionRecorderRunsOnceAndReceivesDurableTimestamp(t *testing.T) {
	t.Parallel()

	db := newSideEffectTestDB(t)

	var afterCommitCalls int

	recorder := admissionRecorderFunc(func(ctx context.Context, tx *statedb.Tx, message *webhook.Message, admittedAt time.Time) (func(), error) {
		if _, err := tx.ExecContext(ctx, "INSERT INTO mention_side_effects (message_id, admitted_at) VALUES (?1, ?2)", message.JSON.MessageID, admittedAt.UnixMilli()); err != nil {
			return nil, fmt.Errorf("insert durable side effect: %w", err)
		}

		return func() { afterCommitCalls++ }, nil
	})

	repository, repositoryErr := webhookinbox.NewRepository(db, webhookinbox.TestInboxPolicy, quota.InboxDrawReconciler{}, webhookinbox.WithAdmissionRecorder(recorder))
	if repositoryErr != nil {
		t.Fatal(repositoryErr)
	}

	message := durableWebhook("dedup-test")

	if err := webhookinbox.AdmitTestMessage(t.Context(), t, repository, message); err != nil {
		t.Fatalf("first Admit() error = %v", err)
	}

	if err := webhookinbox.AdmitTestMessage(t.Context(), t, repository, message); err != nil {
		t.Fatalf("duplicate Admit() error = %v", err)
	}

	var inboxCount, sideEffectCount int

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(*) FROM iris_webhook_inbox").Scan(&inboxCount); err != nil {
		t.Fatalf("count webhook inbox: %v", err)
	}

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT count(*) FROM mention_side_effects").Scan(&sideEffectCount); err != nil {
		t.Fatalf("count side effects: %v", err)
	}

	if inboxCount != 1 || sideEffectCount != 1 || afterCommitCalls != 1 {
		t.Fatalf("admission counts = inbox %d side effects %d hooks %d, want 1/1/1", inboxCount, sideEffectCount, afterCommitCalls)
	}

	var sameTimestamp bool

	if err := db.Reader().QueryRowContext(t.Context(), `
		SELECT inbox.created_at = side.admitted_at
		FROM iris_webhook_inbox AS inbox
		JOIN mention_side_effects AS side ON side.message_id = 'dedup-test'`).Scan(&sameTimestamp); err != nil {
		t.Fatalf("compare admission timestamps: %v", err)
	}

	if !sameTimestamp {
		t.Fatal("recorder admittedAt did not match iris_webhook_inbox.created_at")
	}
}

func newSideEffectTestDB(t *testing.T) *statedb.DB {
	t.Helper()

	db := statedbtest.Open(t)
	statedbtest.Exec(t, db, "CREATE TABLE mention_side_effects (message_id TEXT PRIMARY KEY, admitted_at INTEGER NOT NULL)")

	return db
}

func durableWebhook(messageID string) *webhook.Message {
	return &webhook.Message{
		Room: "1",
		JSON: &webhook.MessageJSON{
			MessageID: messageID,
			ChatLogID: "100",
			UserID:    "sender",
		},
	}
}

func TestRepositoryPermanentFailureDeadLettersImmediately(t *testing.T) {
	t.Parallel()

	db := statedbtest.Open(t)

	repository, repositoryErr := webhookinbox.NewRepository(db, webhookinbox.TestInboxPolicy, quota.InboxDrawReconciler{})
	if repositoryErr != nil {
		t.Fatal(repositoryErr)
	}

	if err := webhookinbox.AdmitTestMessage(t.Context(), t, repository, durableWebhook("permanent-test")); err != nil {
		t.Fatalf("Admit() error = %v", err)
	}

	items, err := repository.Claim(t.Context(), 1)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	if len(items.Items) != 1 {
		t.Fatalf("Claim() item count = %d, want 1", len(items.Items))
	}

	if _, err := repository.MarkRetry(t.Context(), items.Items[0], string(webhookinbox.JobOutcomePermanentFailure), time.Now().UTC(), 6); err != nil {
		t.Fatalf("MarkRetry(permanent) error = %v", err)
	}

	var status string

	if err := db.Reader().QueryRowContext(t.Context(), "SELECT status FROM iris_webhook_inbox WHERE message_id = 'message:permanent-test'").Scan(&status); err != nil {
		t.Fatalf("load permanent webhook status: %v", err)
	}

	if status != "manual_review" {
		t.Fatalf("permanent webhook status = %q, want dead", status)
	}
}
