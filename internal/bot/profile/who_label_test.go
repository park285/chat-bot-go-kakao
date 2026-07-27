package profile

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
)

const testCurrentNickname = "생각이 떠오른 스카피"

func TestDesignatedNameLine(t *testing.T) {
	designated := map[string]string{
		"5011091868391606111": "고슴도치",
		"8691114094424718810": "카푸",
	}

	tests := []struct {
		name     string
		userID   string
		nickname string
		want     string
	}{
		{
			name:     "지정이름 등록 유저는 고정닉 줄 생성",
			userID:   "5011091868391606111",
			nickname: testCurrentNickname,
			want:     "고정닉 : [고슴도치]",
		},
		{
			name:     "지정이름 미등록 유저는 빈 줄",
			userID:   "123",
			nickname: "팩린삼",
			want:     "",
		},
		{
			name:     "지정이름이 현재 닉네임과 동일하면 생략",
			userID:   "8691114094424718810",
			nickname: "카푸",
			want:     "",
		},
		{
			name:     "현재 닉네임이 비어 있어도 고정닉 줄 생성",
			userID:   "5011091868391606111",
			nickname: "",
			want:     "고정닉 : [고슴도치]",
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			if got := DesignatedNameLine(tt.userID, tt.nickname, designated); got != tt.want {
				t.Fatalf("DesignatedNameLine() = %q, want %q", got, tt.want)
			}
		})
	}
}

func TestDesignatedNameLineNilMap(t *testing.T) {
	if got := DesignatedNameLine("5011091868391606111", testCurrentNickname, nil); got != "" {
		t.Fatalf("DesignatedNameLine() = %q, want empty with nil map", got)
	}
}

func TestRenderWhoNicknameHistoryMessagesIncludesDesignatedLine(t *testing.T) {
	results := []NicknameLookupResult{{
		UserID:   "5011091868391606111",
		Nickname: testCurrentNickname,
		History: []chatstats.NicknameHistoryEntry{{
			OldNickname: "행복한 춘식이",
			NewNickname: testCurrentNickname,
			Timestamp:   1778226335000,
		}},
	}}

	messages := renderWhoNicknameHistoryMessages(results, map[string]string{"5011091868391606111": "고슴도치"})

	if len(messages) != 1 {
		t.Fatalf("messages = %d, want 1", len(messages))
	}

	if !strings.Contains(messages[0], "대상: 생각이 떠오른 스카피\n고정닉 : [고슴도치]\n") {
		t.Fatalf("message = %q, want designated line below target line", messages[0])
	}
}

func TestRenderWhoNicknameHistoryMessagesOmitsDesignatedLineWhenUnregistered(t *testing.T) {
	results := []NicknameLookupResult{{
		UserID:   "123",
		Nickname: "팩린삼",
	}}

	messages := renderWhoNicknameHistoryMessages(results, map[string]string{"5011091868391606111": "고슴도치"})

	if len(messages) != 1 {
		t.Fatalf("messages = %d, want 1", len(messages))
	}

	if strings.Contains(messages[0], "고정닉") {
		t.Fatalf("message = %q, want no designated line for unregistered user", messages[0])
	}
}
