package profile

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

const (
	privacyCanaryNickname  = "카나리닉네임"
	privacyCanaryUserID    = "8691114094424718810"
	privacyCanaryChatLogID = "4611686018427387904"
)

// newPrivacyCapturingLogger는 프로덕션의 sanitize-wrapped handler 대신 raw JSON handler를 쓴다.
// 중앙 마스킹을 우회해 callsite가 실제로 넘긴 값을 그대로 보기 위한 것이므로, 이 파일의 단언은
// callsite 위생만 증명하고 end-to-end 로그 파이프라인 위생은 증명하지 않는다.
func newPrivacyCapturingLogger() (*slog.Logger, *bytes.Buffer) {
	buf := &bytes.Buffer{}

	return slog.New(slog.NewJSONHandler(buf, nil)), buf
}

func requireLoggedAttr(t *testing.T, logs, key, value string) {
	t.Helper()

	if !strings.Contains(logs, `"`+key+`":"`+value+`"`) {
		t.Fatalf("attr %q=%q missing; central masking has nothing to mask. logs=%s", key, value, logs)
	}
}

func requireLoggedEvent(t *testing.T, logs, event string) {
	t.Helper()

	if !strings.Contains(logs, `"msg":"`+event+`"`) {
		t.Fatalf("event %q missing from logs; assertion would be vacuous. logs=%s", event, logs)
	}
}

func requireNotLogged(t *testing.T, logs, needle, label string) {
	t.Helper()

	if strings.Contains(logs, needle) {
		t.Fatalf("%s %q leaked into logs: %s", label, needle, logs)
	}
}

func TestNickSearchLookupFailureLogsNoSearchQuery(t *testing.T) {
	t.Parallel()

	logger, buf := newPrivacyCapturingLogger()
	ctrl := Controller{Deps: Deps{
		ProfileLookup: &stubProfileLookup{
			members:   []NicknameMember{{UserID: "111", Nickname: testCurrentNick}},
			searchErr: errors.New("iris unavailable"),
		},
		Runtime:         &stubReplyRuntime{},
		Messages:        newNickSearchTestMessages(t),
		Logger:          logger,
		DesignatedNames: map[string]map[string]string{},
	}}

	ctrl.HandleNickSearchCommand(
		t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: privacyCanaryUserID},
		parse.ParsedCommand{Prompt: privacyCanaryNickname},
	)

	logs := buf.String()

	requireLoggedEvent(t, logs, "nick_search_lookup_failed")
	requireNotLogged(t, logs, privacyCanaryNickname, "nick search query")
	requireLoggedAttr(t, logs, "user_id", privacylog.Ref(privacyCanaryUserID))
}

type historyErrProfileLookup struct {
	stubProfileLookup
}

func (h *historyErrProfileLookup) ListNicknameHistory(
	context.Context, string, string, int,
) ([]chatstats.NicknameHistoryEntry, error) {
	return nil, errors.New("nickname history backend unavailable")
}

func TestWhoHistoryLookupFailureLogsNoNicknameOrTargetUserID(t *testing.T) {
	t.Parallel()

	logger, buf := newPrivacyCapturingLogger()
	ctrl := Controller{Deps: Deps{
		ProfileLookup: &historyErrProfileLookup{},
		Runtime:       &stubReplyRuntime{},
		Messages:      newNickSearchTestMessages(t),
		Logger:        logger,
	}}

	_, ok := ctrl.lookupWhoHistories(
		t.Context(),
		&types.MessageContext{RoomID: testRoomID, UserID: "requester-1", ChatLogID: privacyCanaryChatLogID},
		[]NicknameMember{{UserID: privacyCanaryUserID, Nickname: privacyCanaryNickname}},
	)
	if ok {
		t.Fatal("lookupWhoHistories() ok = true, want false when the history backend fails")
	}

	logs := buf.String()

	requireLoggedEvent(t, logs, "who_nickname_history_lookup_failed")
	requireNotLogged(t, logs, privacyCanaryNickname, "who target nickname")
	requireNotLogged(t, logs, privacyCanaryUserID, "who target user id")
	requireLoggedAttr(t, logs, "chat_log_id", privacyCanaryChatLogID)
	requireLoggedAttr(t, logs, "stage", whoLookupStageHistory)
}

const profileFailureMessageTemplates = `
bot:
  profile:
    usage: "프로필 사용법"
    unavailable: "프로필 조회를 사용할 수 없습니다."
    not_found: "프로필을 찾지 못했습니다."
    lookup_failed: "프로필 조회 중 오류가 발생했습니다."
`

func TestProfileLookupFailureLogsNoTargetUserID(t *testing.T) {
	t.Parallel()

	messages, err := messageprovider.NewFromYAML(profileFailureMessageTemplates)
	if err != nil {
		t.Fatalf("NewFromYAML() error = %v", err)
	}

	logger, buf := newPrivacyCapturingLogger()
	runtime := &stubReplyRuntime{}
	ctrl := Controller{Deps: Deps{
		ProfileLookup: &stubProfileLookup{},
		Runtime:       runtime,
		Messages:      messages,
		Logger:        logger,
	}}

	meta := &types.MessageContext{
		RoomID:    testRoomID,
		UserID:    "requester-1",
		ChatLogID: privacyCanaryChatLogID,
		Mentions:  []types.IncomingMentionTarget{{UserID: privacyCanaryUserID, Nickname: privacyCanaryNickname}},
	}

	ctrl.HandleProfileCommand(t.Context(), meta, parse.ParsedCommand{Prompt: "@" + privacyCanaryNickname})

	logs := buf.String()

	requireLoggedEvent(t, logs, "profile_lookup_failed")
	requireNotLogged(t, logs, privacyCanaryUserID, "profile target user id")
	requireNotLogged(t, logs, privacyCanaryNickname, "profile target nickname")
	requireLoggedAttr(t, logs, "user_id", privacylog.Ref("requester-1"))
	requireLoggedAttr(t, logs, "chat_log_id", privacyCanaryChatLogID)

	if len(runtime.messages) != 1 || runtime.messages[0] != messages.Get("bot.profile.not_found") {
		t.Fatalf("reply messages = %#v, want the unchanged not_found reply", runtime.messages)
	}
}
