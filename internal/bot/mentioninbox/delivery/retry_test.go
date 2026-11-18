package delivery

import (
	"testing"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

func TestMentionDigestRetryWindowFallsBackToCreatedAt(t *testing.T) {
	now := time.Now().UTC()

	tests := []struct {
		name  string
		claim mentioninbox.Claim
		want  bool
	}{
		{
			name: "no attempt history inside window",
			claim: mentioninbox.Claim{
				State:     mentioninbox.ClaimStateReady,
				CreatedAt: now.Add(-time.Hour),
			},
			want: false,
		},
		{
			name: "no attempt history past window",
			claim: mentioninbox.Claim{
				State:     mentioninbox.ClaimStateReady,
				CreatedAt: now.Add(-iris.ReplyAutomaticReplayHorizon - time.Hour),
			},
			want: true,
		},
		{
			name: "claim without timestamps never expires",
			claim: mentioninbox.Claim{
				State: mentioninbox.ClaimStateReady,
			},
			want: false,
		},
		{
			name: "attempted claim still keyed on first attempt",
			claim: mentioninbox.Claim{
				State:          mentioninbox.ClaimStateReady,
				CreatedAt:      now.Add(-iris.ReplyAutomaticReplayHorizon - time.Hour),
				Attempts:       1,
				FirstAttemptAt: new(now.Add(-time.Hour)),
			},
			want: false,
		},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			if got := mentionDigestRetryExpired(test.claim, now); got != test.want {
				t.Fatalf("mentionDigestRetryExpired() = %v, want %v — preparing claim이 영구 고착된다", got, test.want)
			}
		})
	}
}

func TestMentionDigestPrepareWindowIsMuchShorterThanRetryWindow(t *testing.T) {
	if mentionDigestPrepareWindow >= iris.ReplyAutomaticReplayHorizon {
		t.Fatalf("prepare window %v >= retry window %v — prepare 실패가 배달 재시도만큼 오래 파이프라인을 막는다",
			mentionDigestPrepareWindow, iris.ReplyAutomaticReplayHorizon)
	}

	now := time.Now().UTC()

	tests := []struct {
		name  string
		claim mentioninbox.Claim
		want  bool
	}{
		{name: "inside window", claim: mentioninbox.Claim{CreatedAt: now.Add(-time.Minute)}, want: false},
		{name: "past window", claim: mentioninbox.Claim{CreatedAt: now.Add(-mentionDigestPrepareWindow - time.Minute)}, want: true},
		{name: "zero created_at never expires", claim: mentioninbox.Claim{}, want: false},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			if got := mentionDigestPrepareExpired(test.claim, now); got != test.want {
				t.Fatalf("mentionDigestPrepareExpired() = %v, want %v", got, test.want)
			}
		})
	}
}
