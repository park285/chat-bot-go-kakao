package irisreply

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/kakaoformat"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/plaintext"
)

type Client interface {
	iris.Sender
	SendRichText(context.Context, string, string, ...iris.SendOption) (*iris.ReplyAcceptedResponse, error)
}

type Sender struct {
	client       Client
	retry        retryPolicy
	pollInterval time.Duration
	pollTimeout  time.Duration
}

type retryPolicy struct {
	maxAttempts int
	baseDelay   time.Duration
	maxDelay    time.Duration
	sleep       func(context.Context, time.Duration) bool
}

const replyKindMessage = "message"

const defaultTextReplyPollInterval = 100 * time.Millisecond

func NewSender(c Client) *Sender {
	return &Sender{
		client:       c,
		retry:        defaultRetryPolicy(),
		pollInterval: defaultTextReplyPollInterval,
		pollTimeout:  DefaultImageReplyPollTimeout,
	}
}

func (a *Sender) SendReplyConfirmed(ctx context.Context, command bottypes.ReplyCommand) (DeliveryOutcome, error) {
	outcome, err := a.sendConfirmedReply(ctx, command.RoomID, command.Message, buildReplyCommandSendOptions(command), false)
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris reply command: %w", err)
	}

	return outcome, nil
}

func (a *Sender) SendMarkdownReplyConfirmed(ctx context.Context, command bottypes.MarkdownReplyCommand) (DeliveryOutcome, error) {
	message := command.Markdown
	if command.Plaintext {
		if command.Mention != nil {
			message = plaintext.RenderPlainAfterMention(command.Markdown, command.Mention.Nickname)
		} else {
			message = kakaoformat.Render(command.Markdown)
		}
	} else if command.Mention != nil {
		message = literalLeadingMention(command.Markdown, command.Mention.Nickname)
	}

	opts := NewReplySendOptions(command.ClientRequestID, appendMentionSendOption(
		buildSendOptions(command.ThreadID, command.ClientRequestID), command.Mention,
	))

	outcome, err := a.sendConfirmedReply(ctx, command.RoomID, message, opts, !command.Plaintext)
	if err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris markdown reply command: %w", err)
	}

	return outcome, nil
}

func literalLeadingMention(markdown, nickname string) string {
	prefix := "@" + strings.TrimSpace(nickname) + "\n\n"
	body, found := strings.CutPrefix(markdown, prefix)

	if !found {
		return markdown
	}

	var literal strings.Builder

	literal.Grow(len(markdown) + len(prefix))

	for index := range len(prefix) {
		char := prefix[index]
		if char >= '!' && char <= '/' || char >= ':' && char <= '@' || char >= '[' && char <= '`' || char >= '{' && char <= '~' {
			literal.WriteByte('\\')
		}

		literal.WriteByte(char)
	}

	literal.WriteString(body)

	return literal.String()
}

func buildReplyCommandSendOptions(command bottypes.ReplyCommand) ReplySendOptions {
	return NewReplySendOptions(command.ClientRequestID, appendMentionSendOption(
		buildSendOptions(command.ThreadID, command.ClientRequestID),
		command.Mention,
	))
}

func appendMentionSendOption(opts []iris.SendOption, mention *bottypes.MentionTarget) []iris.SendOption {
	if mention != nil {
		opts = append(opts, iris.WithMention(iris.ReplyMention{
			UserID:   mention.UserID,
			Nickname: strings.TrimSpace(mention.Nickname),
		}))
	}

	return opts
}

func (a *Sender) sendConfirmedReply(
	ctx context.Context,
	room string,
	message string,
	opts ReplySendOptions,
	richText bool,
) (DeliveryOutcome, error) {
	if a == nil || a.client == nil {
		return DeliveryUnknown, nil
	}

	outcome := DeliveryUnknown

	var accepted *iris.ReplyAcceptedResponse

	// 접수된 requestId를 보존해 이후 확인 실패는 같은 reply의 조회만 재시도한다.
	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		if accepted == nil {
			response, err := ObserveIrisReplyAdmission(attemptCtx, func(admissionCtx context.Context) (*iris.ReplyAcceptedResponse, error) {
				return SendWithClientRequestIDReissue(
					admissionCtx,
					opts,
					func(sendCtx context.Context, sendOpts []iris.SendOption) (*iris.ReplyAcceptedResponse, error) {
						if richText {
							return a.client.SendRichText(sendCtx, room, message, sendOpts...)
						}

						return a.client.SendMessageAccepted(sendCtx, room, message, sendOpts...)
					},
				)
			})
			if err != nil {
				// 409만으로 기존 payload, 상태, handoff 완료 여부를 증명할 수 없다. Iris가
				// clientRequestId terminal code를 명시한 경우에만 비성공 conflict로 반환한다.
				if iris.IsUnrecoverableClientRequestIDConflict(err) {
					outcome = DeliveryConflict
					return nil
				}

				return fmt.Errorf("send iris %s attempt: %w", replyKindMessage, err)
			}

			accepted = response
		}

		if accepted == nil {
			return fmt.Errorf("confirm iris %s attempt: missing accepted response", replyKindMessage)
		}

		outcome = deliveryOutcomeFromAccepted(accepted)

		if err := a.confirmAcceptedDelivery(attemptCtx, accepted, replyKindMessage); err != nil {
			return fmt.Errorf("confirm iris %s attempt: %w", replyKindMessage, err)
		}

		return nil
	}); err != nil {
		return DeliveryUnknown, fmt.Errorf("send confirmed iris %s reply with outcome: %w", replyKindMessage, err)
	}

	return outcome, nil
}

func deliveryOutcomeFromAccepted(accepted *iris.ReplyAcceptedResponse) DeliveryOutcome {
	if accepted != nil && accepted.Duplicate != nil && *accepted.Duplicate {
		return DeliveryDuplicate
	}

	return DeliveryFresh
}

//nolint:wsl_v5 // 각 최종 입장 분기에서 대응하는 확인 결과를 즉시 기록한다.
func (a *Sender) confirmAcceptedDelivery(ctx context.Context, accepted *iris.ReplyAcceptedResponse, replyKind string) error {
	if accepted == nil {
		ObserveImmediateIrisReplyConfirmation(ctx)
		return nil
	}

	if !accepted.Success {
		ObserveImmediateIrisReplyConfirmation(ctx)
		return fmt.Errorf("send iris %s reply not accepted: delivery=%s request_id=%s", replyKind, accepted.Delivery, accepted.RequestID)
	}

	switch iris.ClassifyReplyStatus(accepted.Delivery) {
	case iris.ReplyStatusHandoffCompleted:
		ObserveImmediateIrisReplyConfirmation(ctx)
		return nil
	case iris.ReplyStatusPending:
	case iris.ReplyStatusFailed:
		return fmt.Errorf("iris %s delivery failed: %s", replyKind, accepted.Delivery)
	case iris.ReplyStatusUnknown:
		return fmt.Errorf("iris %s delivery outcome_unknown: %s", replyKind, accepted.Delivery)
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		ObserveImmediateIrisReplyConfirmation(ctx)
		return fmt.Errorf("confirm iris %s delivery: missing request_id", replyKind)
	}

	if err := WaitForIrisReplyDelivery(ctx, a.client, a.pollInterval, a.pollTimeout, requestID, replyKind); err != nil {
		return confirmDeliveryError(replyKind, err)
	}

	return nil
}

// 영구 실패는 재시도 판정과 로그가 Iris 오류를 그대로 보도록 confirm 문맥 없이 반환한다.
func confirmDeliveryError(replyKind string, err error) error {
	if errors.Is(err, iris.ErrPermanent) {
		return err
	}

	return fmt.Errorf("confirm iris %s delivery: %w", replyKind, err)
}
