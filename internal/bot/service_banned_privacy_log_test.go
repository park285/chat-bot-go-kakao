package bot

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const bannedCanaryChatLogID = "9223372036854775806"

func bannedCanaryMeta() *types.MessageContext {
	return &types.MessageContext{
		RoomID:    userLockCanaryRoom,
		UserID:    userLockCanaryUser,
		RoomType:  "MultiChat",
		ChatLogID: bannedCanaryChatLogID,
	}
}

func assertBannedRejectionCorrelates(t *testing.T, logs, event string) {
	t.Helper()

	if !strings.Contains(logs, `"msg":"`+event+`"`) {
		t.Fatalf("event %q missing from logs; assertion would be vacuous. logs=%s", event, logs)
	}

	if !strings.Contains(logs, `"chat_log_id":"`+bannedCanaryChatLogID+`"`) {
		t.Fatalf("chat_log_id correlation attr missing from %q; the record carries no thread_id to correlate on. logs=%s", event, logs)
	}

	if !strings.Contains(logs, `"user_id":"`+privacylog.Ref(userLockCanaryUser)+`"`) {
		t.Fatalf("canonical user_id dropped from %q; central masking has nothing to mask. logs=%s", event, logs)
	}

	if strings.Contains(logs, `"thread_id"`) {
		t.Fatalf("%q gained a thread_id attr; chat_log_id would then restore the masked thread. logs=%s", event, logs)
	}
}

func TestBannedUserRejectionLogsChatLogID(t *testing.T) {
	t.Parallel()

	logger, buf := newUserLockPrivacyLogger()

	logBannedUser(logger, bannedCanaryMeta())

	assertBannedRejectionCorrelates(t, buf.String(), "bot_ask_rejected_banned_user")
}

func TestBannedRoomRejectionLogsChatLogID(t *testing.T) {
	t.Parallel()

	logger, buf := newUserLockPrivacyLogger()

	logBannedRoom(logger, bannedCanaryMeta())

	assertBannedRejectionCorrelates(t, buf.String(), "bot_ask_rejected_banned_room")
}
