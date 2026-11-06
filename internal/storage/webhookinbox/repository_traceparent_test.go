package webhookinbox

import (
	"testing"

	"github.com/jackc/pgx/v5/pgtype"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/iris-client-go/v5/webhook"
)

func TestRepositoryClaimReturnsAdmissionTraceparent(t *testing.T) {
	t.Parallel()

	repo, db := newTestRepository(t)
	tracedThread := "traced-thread"
	untracedThread := "untraced-thread"

	ctx, admitSpan := recordingTracer(t).Start(t.Context(), "webhook.admit")

	carrier := traceparentFromContext(ctx)
	if carrier == "" {
		t.Fatal("traceparentFromContext() = \"\", want a W3C carrier for a recording span")
	}

	if err := admitTestMessage(ctx, t, repo, &webhook.Message{
		Msg:  testInboxMessage,
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: "traced", ThreadID: &tracedThread},
	}); err != nil {
		t.Fatalf("Admit(traced) error = %v", err)
	}

	admitSpan.End()

	if err := admitTestMessage(t.Context(), t, repo, &webhook.Message{
		Msg:  testInboxMessage,
		Room: testInboxRoom,
		JSON: &webhook.MessageJSON{MessageID: "untraced", ThreadID: &untracedThread},
	}); err != nil {
		t.Fatalf("Admit(untraced) error = %v", err)
	}

	assertInboxTraceparent(t, db, "message:traced", pgtype.Text{String: carrier, Valid: true})
	assertInboxTraceparent(t, db, "message:untraced", pgtype.Text{})

	claimed, err := repo.Claim(t.Context(), 2)
	if err != nil {
		t.Fatalf("Claim() error = %v", err)
	}

	byMessageID := make(map[string]Item, len(claimed.Items))
	for _, item := range claimed.Items {
		byMessageID[item.MessageID] = item
	}

	traced, ok := byMessageID["message:traced"]
	if !ok {
		t.Fatalf("Claim() = %#v, want a row keyed by message:traced", claimed.Items)
	}

	if traced.Traceparent != carrier {
		t.Fatalf("traced Traceparent = %q, want the admission carrier %q", traced.Traceparent, carrier)
	}

	untraced, ok := byMessageID["message:untraced"]
	if !ok {
		t.Fatalf("Claim() = %#v, want a row keyed by message:untraced", claimed.Items)
	}

	if untraced.Traceparent != "" {
		t.Fatalf("untraced Traceparent = %q, want empty for a span-less admission", untraced.Traceparent)
	}
}

func assertInboxTraceparent(t *testing.T, db *pgxpool.Pool, messageID string, want pgtype.Text) {
	t.Helper()

	var got pgtype.Text

	if err := db.QueryRow(t.Context(),
		`SELECT traceparent FROM iris_webhook_inbox JOIN chatbot_webhook_inbox_metadata ON inbox_id = id WHERE message_id = $1`, messageID).Scan(&got); err != nil {
		t.Fatalf("query traceparent for %s: %v", messageID, err)
	}

	if got != want {
		t.Fatalf("traceparent for %s = %#v, want %#v", messageID, got, want)
	}
}
