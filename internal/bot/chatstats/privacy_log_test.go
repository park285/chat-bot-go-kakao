package chatstats

import (
	"bytes"
	"errors"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	privacyCanaryRoomID       = "18446744073709551615"
	privacyCanaryTargetUserID = int64(8691114094424718810)
)

func newChatStatsPrivacyController() (Controller, *bytes.Buffer) {
	buf := &bytes.Buffer{}

	return Controller{Deps: Deps{Logger: slog.New(slog.NewJSONHandler(buf, nil))}}, buf
}

// Kakao user id는 2^53을 넘어 JSON number면 float64 파서가 값을 깨고, 리포의 나머지 user_id도 전부 문자열이다.
func assertTargetUserIDRenamedToCanonicalKey(t *testing.T, logs, event string) {
	t.Helper()

	if !strings.Contains(logs, `"msg":"`+event+`"`) {
		t.Fatalf("event %q missing from logs; assertion would be vacuous. logs=%s", event, logs)
	}

	if strings.Contains(logs, `"target_user_id"`) {
		t.Fatalf("non-canonical target_user_id key survives in %q; central masking cannot reach it. logs=%s", event, logs)
	}

	if !strings.Contains(logs, `"user_id":"`+privacylog.Ref("8691114094424718810")+`"`) {
		t.Fatalf("canonical string user_id attr missing in %q; a JSON number would lose precision above 2^53 and collide with the repo-wide string mapping. logs=%s", event, logs)
	}

	if !strings.Contains(logs, `"user_id_role":"target"`) {
		t.Fatalf("user_id in %q denotes the lookup target, but the record carries no actor/target discriminator. logs=%s", event, logs)
	}
}

func TestChatStatsTruncationCheckFailureLogsCanonicalUserID(t *testing.T) {
	t.Parallel()

	ctrl, buf := newChatStatsPrivacyController()

	ctrl.logChatStatsTruncationCheckFailure(1234567890123456789, privacyCanaryTargetUserID, errors.New("iris unavailable"))

	assertTargetUserIDRenamedToCanonicalKey(t, buf.String(), "chat_stats_truncation_check_failed")
}

func TestChatStatsMemberLookupFailureLogsCanonicalUserID(t *testing.T) {
	t.Parallel()

	ctrl, buf := newChatStatsPrivacyController()

	ctrl.logChatStatsMemberLookupFailure(
		&types.MessageContext{RoomID: privacyCanaryRoomID},
		privacyCanaryTargetUserID,
		errors.New("iris unavailable"),
	)

	assertTargetUserIDRenamedToCanonicalKey(t, buf.String(), "chat_stats_member_lookup_failed")
}
