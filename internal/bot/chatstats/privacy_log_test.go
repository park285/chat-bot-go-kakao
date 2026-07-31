package chatstats

import (
	"bytes"
	"errors"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const (
	privacyCanaryRoomID       = "18446744073709551615"
	privacyCanaryTargetUserID = int64(8691114094424718810)
)

func newChatStatsPrivacyController() (Controller, *bytes.Buffer) {
	buf := &bytes.Buffer{}

	return Controller{Deps: Deps{Logger: slog.New(slog.NewJSONHandler(buf, nil))}}, buf
}

func assertTargetUserIDRenamedToCanonicalKey(t *testing.T, logs, event string) {
	t.Helper()

	if !strings.Contains(logs, `"msg":"`+event+`"`) {
		t.Fatalf("event %q missing from logs; assertion would be vacuous. logs=%s", event, logs)
	}

	if strings.Contains(logs, `"target_user_id"`) {
		t.Fatalf("non-canonical target_user_id key survives in %q; central masking cannot reach it. logs=%s", event, logs)
	}

	if !strings.Contains(logs, `"user_id":"8691114094424718810"`) {
		t.Fatalf("canonical string user_id attr missing in %q; central masking has nothing to mask. logs=%s", event, logs)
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
