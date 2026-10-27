package delivery

import (
	"errors"
	"time"

	iris "github.com/park285/iris-client-go/v4/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
)

// mentionDigestRetryWindow는 Iris가 같은 clientRequestId를 기억하는 정본 자동 재발송 지평이다.
const mentionDigestRetryWindow = iris.ReplyAutomaticReplayHorizon

// prepare 실패는 attempts를 올리지 않아 시도 상한이 걸리지 않고, 그 사이 HandleReturn이 false를
// 반환해 해당 사용자의 메시지 파이프라인 전체가 막힌다. 배달 재시도 창과 달리 짧게 닫아야 한다.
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

	// 시도 이력이 없는 claim은 created_at을 기준으로 삼는다. Iris admission retention 168시간보다
	// 하루 일찍 닫아 clock skew에도 중복 재수락을 막는다.
	return !now.Before(retryStartedAt.Add(mentionDigestRetryWindow))
}

func mentionDigestPrepareExpired(claim mentioninbox.Claim, now time.Time) bool {
	if claim.CreatedAt.IsZero() {
		return false
	}

	return !now.Before(claim.CreatedAt.Add(mentionDigestPrepareWindow))
}
