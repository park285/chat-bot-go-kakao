package memberidentity

import (
	"bytes"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	privacyCanaryPreviousNickname = "카푸치노"
	privacyCanaryCurrentNickname  = "카푸카푸"
)

func TestHandleMemberNicknameUpdatedLogsNoDisplayNames(t *testing.T) {
	buf := &bytes.Buffer{}
	runtime := &recordingRuntime{}

	controller := Controller{Deps: Deps{
		Replier:        runtime,
		Messages:       newTestMessages(t),
		Logger:         slog.New(slog.NewJSONHandler(buf, nil)),
		NicknameEvents: NewNicknameEventDeduper(),
	}}

	controller.HandleMemberNicknameUpdated(t.Context(), validNicknameEvent, &types.MessageContext{})

	logs := buf.String()

	if !strings.Contains(logs, `"msg":"member_nickname_updated_received"`) {
		t.Fatalf("member_nickname_updated_received missing; assertion would be vacuous. logs=%s", logs)
	}

	for _, nickname := range []string{privacyCanaryPreviousNickname, privacyCanaryCurrentNickname} {
		if strings.Contains(logs, nickname) {
			t.Fatalf("nickname %q leaked into logs: %s", nickname, logs)
		}
	}

	if runtime.calls != 1 {
		t.Fatalf("notification calls = %d, want 1 (log sanitization must not change delivery)", runtime.calls)
	}

	if !strings.Contains(runtime.messages[0], privacyCanaryCurrentNickname) {
		t.Fatalf("reply message = %q, want it to still carry the new nickname", runtime.messages[0])
	}
}
