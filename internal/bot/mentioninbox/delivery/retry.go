package delivery

import (
	"errors"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

const mentionDigestPrepareWindow = time.Hour

var errMentionDigestRetryExpired = errors.New("mention digest retry window expired")

func mentionDigestRetryExpired(claim mentioninbox.Claim, now time.Time) bool {
	retryStartedAt := claim.CreatedAt
	if claim.FirstAttemptAt != nil {
		retryStartedAt = *claim.FirstAttemptAt
	}

	if retryStartedAt.IsZero() {
		return false
	}

	return !now.Before(retryStartedAt.Add(iris.ReplyAutomaticReplayHorizon))
}

func mentionDigestPrepareExpired(claim mentioninbox.Claim, now time.Time) bool {
	if claim.CreatedAt.IsZero() {
		return false
	}

	return !now.Before(claim.CreatedAt.Add(mentionDigestPrepareWindow))
}
