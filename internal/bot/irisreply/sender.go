package irisreply

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v3/iris"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/codes"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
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

// 이 간격은 text reply의 전달 확인에만 쓰인다. 실측상 그 확인은 0.5~0.9초에 끝나므로
// (chat_bot_answer_delivery_phase_duration_seconds phase=iris_confirmation) 이미지용 300ms 간격은
// 확인 시점을 최대 그만큼 늦춘다. 전달이 훨씬 오래 걸리는 이미지 확인은 별도 타입인
// image.ConfirmedIrisImageReplySender가 폴링 부하를 아끼려고 300ms를 유지한다.
const defaultTextReplyPollInterval = 100 * time.Millisecond

func NewSender(c Client) *Sender {
	return &Sender{
		client:       c,
		retry:        defaultRetryPolicy(),
		pollInterval: defaultTextReplyPollInterval,
		pollTimeout:  image.DefaultImageReplyPollTimeout,
	}
}

// SendReplyConfirmed는 text reply의 확인된 delivery outcome을 반환한다.
func (a *Sender) SendReplyConfirmed(ctx context.Context, command bottypes.ReplyCommand) (DeliveryOutcome, error) {
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.send")
	defer span.End()

	outcome, err := a.sendConfirmedReply(ctx, command.RoomID, command.Message, buildReplyCommandSendOptions(command), false)
	if err != nil {
		span.SetStatus(codes.Error, "reply send failed")

		return DeliveryUnknown, fmt.Errorf("send confirmed iris reply command: %w", err)
	}

	span.SetAttributes(attribute.String("iris.reply.outcome", outcome.String()))

	return outcome, nil
}

// SendMarkdownReplyConfirmed는 새 Markdown을 Iris에서 서식 변환하고 구형 저장 요청만 평문으로 재생한다.
func (a *Sender) SendMarkdownReplyConfirmed(ctx context.Context, command bottypes.MarkdownReplyCommand) (DeliveryOutcome, error) {
	ctx, span := otel.Tracer("chatbotgo/reply").Start(ctx, "iris.reply.send")
	defer span.End()

	message := command.Markdown
	if command.LegacyPlaintext {
		if command.Mention != nil {
			message = plaintext.RenderPlainAfterMention(command.Markdown, command.Mention.Nickname)
		} else {
			message = plaintext.RenderPlain(command.Markdown)
		}
	} else if command.Mention != nil {
		message = literalLeadingMention(command.Markdown, command.Mention.Nickname)
	}

	opts := image.NewReplySendOptions(command.ClientRequestID, appendMentionSendOption(
		buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID), command.Mention,
	))

	outcome, err := a.sendConfirmedReply(ctx, command.RoomID, message, opts, !command.LegacyPlaintext)
	if err != nil {
		span.SetStatus(codes.Error, "reply send failed")

		return DeliveryUnknown, fmt.Errorf("send confirmed iris markdown reply command: %w", err)
	}

	span.SetAttributes(attribute.String("iris.reply.outcome", outcome.String()))

	return outcome, nil
}

// CommonMark의 ASCII 구두점만 escape하여 최종 본문의 멘션 닉네임을 원문 그대로 유지한다.
// 답변 본문과 멘션 줄이 아닌 문자열은 건드리지 않는다.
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

func buildReplyCommandSendOptions(command bottypes.ReplyCommand) image.ReplySendOptions {
	return image.NewReplySendOptions(command.ClientRequestID, appendMentionSendOption(
		buildSendOptions(command.ThreadID, command.ThreadScope, command.ClientRequestID),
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

// sendConfirmedReply는 텍스트와 richtext에 같은 admission·확인·재발급 계약을 적용한다.
func (a *Sender) sendConfirmedReply(
	ctx context.Context,
	room string,
	message string,
	opts image.ReplySendOptions,
	richText bool,
) (DeliveryOutcome, error) {
	if a == nil || a.client == nil {
		return DeliveryUnknown, nil
	}

	outcome := DeliveryUnknown

	// 이 재시도 클로저는 send와 confirm(confirmAcceptedDelivery)을 함께 감싼다. confirm의 retryable 실패도
	// send를 재실행시켜 재발송이 되지만, opts에 실린 결정적 ClientRequestID로 Iris admission dedup이 중복 발송을 흡수하는 데 의존한다.
	if err := a.withTransientReplyRetry(ctx, func(attemptCtx context.Context) error {
		accepted, err := image.ObserveIrisReplyAdmission(attemptCtx, func(admissionCtx context.Context) (*iris.ReplyAcceptedResponse, error) {
			return image.SendWithClientRequestIDReissue(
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
			if image.IsUnrecoverableClientRequestIDConflict(err) {
				outcome = DeliveryConflict
				return nil
			}

			return fmt.Errorf("send iris %s attempt: %w", replyKindMessage, err)
		}

		if accepted == nil {
			return fmt.Errorf("confirm iris %s attempt: missing accepted response", replyKindMessage)
		}

		outcome = mergeDeliveryOutcome(outcome, deliveryOutcomeFromAccepted(accepted))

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

func mergeDeliveryOutcome(current, next DeliveryOutcome) DeliveryOutcome {
	if current == DeliveryFresh || next == DeliveryFresh {
		return DeliveryFresh
	}

	if next != DeliveryUnknown {
		return next
	}

	return current
}

//nolint:wsl_v5 // 각 최종 입장 분기에서 대응하는 확인 결과를 즉시 기록한다.
func (a *Sender) confirmAcceptedDelivery(ctx context.Context, accepted *iris.ReplyAcceptedResponse, replyKind string) error {
	if accepted == nil {
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationNotRequired, false)
		return nil
	}

	if !accepted.Success {
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationFailed, true)
		return fmt.Errorf("send iris %s reply not accepted: delivery=%s request_id=%s", replyKind, accepted.Delivery, accepted.RequestID)
	}

	switch iris.ClassifyReplyStatus(accepted.Delivery) {
	case iris.ReplyStatusHandoffCompleted:
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationDelivered, false)
		return nil
	case iris.ReplyStatusPending:
	case iris.ReplyStatusFailed:
		return fmt.Errorf("iris %s delivery failed: %s", replyKind, accepted.Delivery)
	case iris.ReplyStatusUnknown:
		return fmt.Errorf("iris %s delivery outcome_unknown: %s", replyKind, accepted.Delivery)
	}

	requestID := strings.TrimSpace(accepted.RequestID)
	if requestID == "" {
		image.ObserveImmediateIrisReplyConfirmation(ctx, image.ImmediateReplyConfirmationInvalid, true)
		return fmt.Errorf("confirm iris %s delivery: missing request_id", replyKind)
	}

	if err := image.WaitForIrisReplyDelivery(ctx, a.client, a.pollInterval, a.pollTimeout, requestID, replyKind); err != nil {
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
