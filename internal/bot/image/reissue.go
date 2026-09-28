package image

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"

	iris "github.com/park285/iris-client-go/v3/iris"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
)

// ErrReplyClientRequestIDRequired는 canonical message identity가 없어 clientRequestId를 만들 수 없는 reply를
// 전송 전에 거절한 결과다. Iris admission dedup 없이 보내면 lease 재처리에서 중복 발화가 되므로
// 식별자 합성 폴백 대신 거절로 드러낸다(stack-audit 2026-09-26 T17).
var ErrReplyClientRequestIDRequired = errors.New("iris reply clientRequestId is required; canonical message identity is missing")

type ReplySendOptions struct {
	clientRequestID string
	opts            []iris.SendOption
}

func NewReplySendOptions(clientRequestID string, opts []iris.SendOption) ReplySendOptions {
	return ReplySendOptions{clientRequestID: strings.TrimSpace(clientRequestID), opts: opts}
}

type ReplySendAttempt func(context.Context, []iris.SendOption) (*iris.ReplyAcceptedResponse, error)

// SendWithClientRequestIDReissue는 Iris가 "durable queue handoff 전에 실패했으니 새
// clientRequestId를 쓰라"고 답한 409에서만 세대를 올린 id로 같은 payload를 다시 보낸다.
// 다른 409는 전송 결과가 미상이거나 payload가 다르다는 뜻이라 재발급하면 중복 발화가 된다.
// 빈 clientRequestId이면 attempt를 호출하지 않고 ErrReplyClientRequestIDRequired를 반환한다.
func SendWithClientRequestIDReissue(
	ctx context.Context,
	options ReplySendOptions,
	attempt ReplySendAttempt,
) (*iris.ReplyAcceptedResponse, error) {
	if options.clientRequestID == "" {
		return nil, ErrReplyClientRequestIDRequired
	}

	var (
		accepted *iris.ReplyAcceptedResponse
		sendErr  error
	)

	deriveFailed := false
	ladder := irisdurable.ReissueLadder{
		MaxGenerations: iris.ReplyReissueMaxGenerations,
		Derive: func(base string, generation int) (string, error) {
			id, err := iris.ReissuedClientRequestID(base, generation)

			deriveFailed = err != nil
			if err != nil {
				return "", fmt.Errorf("derive reply clientRequestId: %w", err)
			}

			return id, nil
		},
	}

	result, err := ladder.Run(ctx, options.clientRequestID, 0,
		func(attemptCtx context.Context, id string, generation int) error {
			opts := options.opts

			if generation > 0 {
				// SendOption은 마지막 값이 이긴다. base 옵션을 변형하지 않고 ID만 덧붙인다.
				opts = append(slices.Clone(options.opts), iris.WithClientRequestID(id))
			}

			accepted, sendErr = attempt(attemptCtx, opts)

			return sendErr
		}, iris.IsPreHandoffClientRequestIDConflict)
	if err != nil {
		// 공용 ladder의 종결 원인을 기존 caller 오류 계약으로 투영한다. 잘못된 base와
		// 소진은 마지막 conflict를, 다음 세대 전 취소는 context 오류를 보존한다.
		if !deriveFailed && result.Generation < iris.ReplyReissueMaxGenerations &&
			iris.IsPreHandoffClientRequestIDConflict(sendErr) && ctx.Err() != nil {
			return nil, fmt.Errorf("stop iris reply clientRequestId reissue: %w", ctx.Err())
		}

		return nil, fmt.Errorf("send iris reply with clientRequestId reissue: %w", sendErr)
	}

	return accepted, nil
}

func IsUnrecoverableClientRequestIDConflict(err error) bool {
	return iris.IsUnrecoverableClientRequestIDConflict(err)
}
