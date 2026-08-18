package image

import (
	"context"
	"fmt"
	"strings"

	iris "github.com/park285/iris-client-go/v2/iris"
)

type ReplySendOptions struct {
	clientRequestID string
	opts            []iris.SendOption
}

func NewReplySendOptions(clientRequestID string, opts []iris.SendOption) ReplySendOptions {
	return ReplySendOptions{clientRequestID: strings.TrimSpace(clientRequestID), opts: opts}
}

// iris.SendOption은 순서대로 적용되고 ClientRequestID는 마지막 값이 이기므로,
// base opts 뒤에 재발급 id만 덧붙이면 mention 등 나머지 option은 그대로 보존된다.
func (o ReplySendOptions) forGeneration(generation int) ([]iris.SendOption, bool) {
	reissued, err := iris.ReissuedClientRequestID(o.clientRequestID, generation)
	if err != nil {
		return nil, false
	}

	next := make([]iris.SendOption, len(o.opts), len(o.opts)+1)
	copy(next, o.opts)

	return append(next, iris.WithClientRequestID(reissued)), true
}

type ReplySendAttempt func(context.Context, []iris.SendOption) (*iris.ReplyAcceptedResponse, error)

// SendWithClientRequestIDReissue는 Iris가 "durable queue handoff 전에 실패했으니 새
// clientRequestId를 쓰라"고 답한 409에서만 세대를 올린 id로 같은 payload를 다시 보낸다.
// 다른 409는 전송 결과가 미상이거나 payload가 다르다는 뜻이라 재발급하면 중복 발화가 된다.
func SendWithClientRequestIDReissue(
	ctx context.Context,
	options ReplySendOptions,
	attempt ReplySendAttempt,
) (*iris.ReplyAcceptedResponse, error) {
	accepted, err := attempt(ctx, options.opts)

	for generation := 1; generation <= iris.ReplyReissueMaxGenerations &&
		iris.IsPreHandoffClientRequestIDConflict(err); generation++ {
		if ctxErr := ctx.Err(); ctxErr != nil {
			return nil, fmt.Errorf("stop iris reply clientRequestId reissue: %w", ctxErr)
		}

		reissued, ok := options.forGeneration(generation)
		if !ok {
			break
		}

		accepted, err = attempt(ctx, reissued)
	}

	if err != nil {
		return nil, fmt.Errorf("send iris reply with clientRequestId reissue: %w", err)
	}

	return accepted, nil
}

func IsUnrecoverableClientRequestIDConflict(err error) bool {
	return iris.IsUnrecoverableClientRequestIDConflict(err)
}
