package webhookinbox

import (
	"context"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

// admitTestMessage는 테스트 Message를 Iris 원본 본문과 함께 admission한다. 정렬 key는 넘긴 메시지로 정하고,
// 본문에는 Iris가 늘 채우는 userId·type을 보충해 claim의 DecodeMessage가 복원할 수 있게 한다.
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

	// Iris 본문은 text나 type 중 하나가 있어야 한다.
	if strings.TrimSpace(clone.Msg) == "" && meta.Type == "" {
		meta.Type = webhook.MessageTypeText
	}

	clone.JSON = &meta

	return &clone
}

// testInboxPolicy는 테스트 저장소의 lease·종단 보존이다. 종단 보존은 Iris admission 보존보다 길어야 한다.
var testInboxPolicy = InboxPolicy{Lease: 30 * time.Second, TerminalRetention: 8 * 24 * time.Hour}

// 외부 패키지 테스트(webhookinbox_test)가 같은 admission helper와 정책을 쓰게 한다.
var (
	AdmitTestMessage = admitTestMessage
	TestInboxPolicy  = testInboxPolicy
)
