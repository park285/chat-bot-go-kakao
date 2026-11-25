package webhookinbox

import (
	"context"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func admitTestMessage(ctx context.Context, tb testing.TB, repo *Repository, message *webhook.Message) error {
	tb.Helper()

	_, err := repo.AdmitResult(ctx, message, testIrisBody(tb, message))

	return err
}

func testIrisBody(tb testing.TB, message *webhook.Message) []byte {
	tb.Helper()

	return testutil.IrisWebhookBody(tb, withIrisRequiredFields(message))
}

func withIrisRequiredFields(message *webhook.Message) *webhook.Message {
	if message == nil {
		return nil
	}

	clone := *message
	meta := webhook.MessageJSON{}

	if message.JSON != nil {
		meta = *message.JSON
	}

	if meta.UserID == "" {
		meta.UserID = "test-user"
	}

	if strings.TrimSpace(clone.Msg) == "" && meta.Type == "" {
		meta.Type = webhook.MessageTypeText
	}

	clone.JSON = &meta

	return &clone
}

var testInboxPolicy = InboxPolicy{Lease: 30 * time.Second, TerminalRetention: 8 * 24 * time.Hour}

var (
	AdmitTestMessage = admitTestMessage
	TestInboxPolicy  = testInboxPolicy
)
