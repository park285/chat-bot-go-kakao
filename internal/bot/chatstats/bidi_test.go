package chatstats

import (
	"strings"
	"testing"
	"unicode"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
)

func TestChatStatsRenderersStripBidiControlsAndUseFallbacks(t *testing.T) {
	const bidi = "\u202e"

	stats := RenderMentionChatStats(ChatStatsResult{
		Nickname: bidi,
		History:  []profile.NicknameHistoryEntry{{OldNickname: bidi, NewNickname: "새" + bidi + "닉", Timestamp: 1}},
	})
	nickname := "이" + bidi + "름"
	volume := renderChatVolumeReply(&iris.StatsResponse{TopMembers: []iris.MemberStats{{UserID: 7, Nickname: &nickname, MessageCount: 1}}})
	controlsOnly := bidi
	volumeFallback := renderChatVolumeReply(&iris.StatsResponse{TopMembers: []iris.MemberStats{{UserID: 8, Nickname: &controlsOnly, MessageCount: 1}}})

	for name, rendered := range map[string]string{"stats": stats, "volume": volume, "volume fallback": volumeFallback} {
		assertChatStatsNoBidi(t, name, rendered)
	}

	if !strings.Contains(stats, "알 수 없는 사용자님의") || !strings.Contains(stats, "(이전 없음)") || !strings.Contains(stats, "새닉") {
		t.Fatalf("stats = %q, want title/history sanitized fallbacks", stats)
	}

	if !strings.Contains(volume, "이름") || !strings.Contains(volumeFallback, "user:8") {
		t.Fatalf("volume outputs = %q / %q", volume, volumeFallback)
	}
}

func TestChatSummarySanitizesSpeakerAtPromptBoundaryAndUsesStableScopeCacheKey(t *testing.T) {
	const rawSpeaker = "이\u202e름"

	messages := buildChatSummarySourceMessages([]iris.RecentMessage{{SequenceID: 1, UserID: 7, Message: "본문", CreatedAt: 2}}, map[int64]string{7: rawSpeaker})
	if len(messages) != 1 || messages[0].Speaker != rawSpeaker {
		t.Fatalf("source messages = %#v, want raw speaker %q", messages, rawSpeaker)
	}

	rawKey := chatSummaryCacheKey(Scope{RoomID: "1"})

	stripped := append([]chatSummarySourceMessage(nil), messages...)

	stripped[0].Speaker = "이름"

	if rawKey != chatSummaryCacheKey(Scope{RoomID: "1"}) {
		t.Fatal("cache key changed for the same normalized scope")
	}

	if rawKey == chatSummaryCacheKey(Scope{RoomID: "2"}) {
		t.Fatal("cache key collapsed distinct room scopes")
	}

	rendered := renderChatSummaryPromptMessagesJSON(messages)
	assertChatStatsNoBidi(t, "summary prompt", rendered)

	if !strings.Contains(rendered, `"speaker": "이름"`) {
		t.Fatalf("summary prompt = %q, want sanitized speaker", rendered)
	}

	controlsOnly := renderChatSummaryPromptMessagesJSON([]chatSummarySourceMessage{{UserID: 9, Speaker: "\u202e", Message: "본문"}})
	if !strings.Contains(controlsOnly, `"speaker": "user:9"`) {
		t.Fatalf("summary prompt = %q, want controls-only speaker fallback", controlsOnly)
	}
}

func assertChatStatsNoBidi(t *testing.T, name, value string) {
	t.Helper()

	for _, character := range value {
		if unicode.Is(unicode.Bidi_Control, character) {
			t.Fatalf("%s contains Bidi_Control %U: %q", name, character, value)
		}
	}
}
