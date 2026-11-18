package irisreply

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
)

var ErrReplyClientRequestIDRequired = errors.New("iris reply clientRequestId is required; canonical message identity is missing")

type ReplySendOptions struct {
	clientRequestID string
	opts            []iris.SendOption
}

func NewReplySendOptions(clientRequestID string, opts []iris.SendOption) ReplySendOptions {
	return ReplySendOptions{clientRequestID: strings.TrimSpace(clientRequestID), opts: opts}
}

type ReplySendAttempt func(context.Context, []iris.SendOption) (*iris.ReplyAcceptedResponse, error)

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
				opts = append(slices.Clone(options.opts), iris.WithClientRequestID(id))
			}

			accepted, sendErr = attempt(attemptCtx, opts)

			return sendErr
		}, iris.IsPreHandoffClientRequestIDConflict)
	if err != nil {
		if !deriveFailed && result.Generation < iris.ReplyReissueMaxGenerations &&
			iris.IsPreHandoffClientRequestIDConflict(sendErr) && ctx.Err() != nil {
			return nil, fmt.Errorf("stop iris reply clientRequestId reissue: %w", ctx.Err())
		}

		return nil, fmt.Errorf("send iris reply with clientRequestId reissue: %w", sendErr)
	}

	return accepted, nil
}
