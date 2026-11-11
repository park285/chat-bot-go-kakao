package image

import (
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestMessageMeta_SessionThreadKey_Characterization(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		meta *types.MessageContext
		want string
	}{
		{name: "nil_safe", meta: nil, want: ""},
		{name: "empty", meta: &types.MessageContext{}, want: ""},
		{name: "normal", meta: &types.MessageContext{ThreadID: "t-1"}, want: "t-1"},
		{name: "leading_trailing_spaces_trimmed", meta: &types.MessageContext{ThreadID: "  t-1  "}, want: "t-1"},
		{name: "spaces_only_becomes_empty", meta: &types.MessageContext{ThreadID: "   "}, want: ""},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := tt.meta.SessionThreadKey()
			if got != tt.want {
				t.Errorf("SessionThreadKey() = %q, want %q", got, tt.want)
			}
		})
	}
}
