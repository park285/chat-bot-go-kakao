package bot

import (
	"errors"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

const mentionDigestRetryWindow = 144 * time.Hour

var errMentionDigestRetryExpired = errors.New("mention digest retry window expired")

func mentionDigestRetryExpired(claim mentioninbox.Claim, now time.Time) bool {
	var retryStartedAt time.Time

	switch {
	case claim.FirstAttemptAt != nil:
		retryStartedAt = *claim.FirstAttemptAt
	case claim.Attempts > 0:
		retryStartedAt = claim.CreatedAt
	default:
		return false
	}

	// 0025 적용 직후 구버전 프로세스가 남긴 nullable row는 created_at으로 보수적으로 닫는다.
	// Iris admission retention 168시간보다 하루 일찍 닫아 clock skew에도 중복 재수락을 막는다.
	return !now.Before(retryStartedAt.Add(mentionDigestRetryWindow))
}
