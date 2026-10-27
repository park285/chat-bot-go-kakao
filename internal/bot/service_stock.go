package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/stock"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/integrations/tossinvest"
	"github.com/kapu/chat-bot-go-kakao/internal/messageprovider"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type StockCardGenerator interface {
	Generate(context.Context, string) ([][]byte, error)
}

var errStockImageDeliveryUnknown = errors.New("stock image delivery outcome is unknown")

func (s *Service) handleStockCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) {
	// 주식 응답은 항상 대화방 루트로 보내며, 원본 수신 컨텍스트와 실행 경계는 유지합니다.
	meta = cloneMessageContext(meta)
	meta.ThreadRepliesKnown = true
	meta.ThreadRepliesEnabled = false

	query := strings.TrimSpace(parsed.Prompt)
	if query == "" {
		if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.stock.usage"), types.ReplyPolicy{FailureLog: "send_stock_usage_failed"}) {
			webhookinbox.ReportProcessingFailure(ctx)
		}

		return
	}

	if err := stock.ValidateQuery(query); err != nil {
		if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.stock.invalid_query"), types.ReplyPolicy{FailureLog: "send_stock_invalid_query_failed"}) {
			webhookinbox.ReportProcessingFailure(ctx)
		}

		return
	}

	if s.stockCards == nil {
		if !s.sendReplyWithPolicy(ctx, meta, s.messages.Get("bot.stock.disabled"), types.ReplyPolicy{FailureLog: "send_stock_disabled_failed"}) {
			webhookinbox.ReportProcessingFailure(ctx)
		}

		return
	}

	enqueueCommandJob(ctx, s, string(parse.CommandStock), meta, nil, func(jobCtx context.Context, jobMeta *types.MessageContext) {
		if err := s.runStockCommand(jobCtx, jobMeta, query); err != nil {
			if s.logger != nil {
				s.logger.Warn("stock_command_delivery_failed", slog.Any("error", err), slog.String("room", stockRoomID(jobMeta)))
			}

			if errors.Is(err, errStockImageDeliveryUnknown) {
				// 이미지 전송 오류는 사용자가 카드를 받았는지 확정하지 못하므로 draw와 같이 manual_review로 보낸다.
				webhookinbox.ReportProcessingUnknown(jobCtx)
			} else {
				webhookinbox.ReportProcessingFailure(jobCtx)
			}
		}
	})
}

func (s *Service) runStockCommand(ctx context.Context, meta *types.MessageContext, query string) error {
	images, err := s.stockCards.Generate(ctx, query)
	if err != nil {
		if !s.handleStockError(ctx, meta, err) {
			return errors.New("send stock generation failure reply")
		}

		return nil
	}

	if len(images) != 1 {
		if !s.handleStockError(ctx, meta, errors.New("stock generator returned unexpected image count")) {
			return errors.New("send stock image-count failure reply")
		}

		return nil
	}

	ordered, ok := s.imageReplier.(types.OrderedImageReplySender)
	if !ok {
		if !s.handleStockError(ctx, meta, errors.New("ordered image reply sender is unavailable")) {
			return errors.New("send stock ordered-replier failure reply")
		}

		return nil
	}

	commands := make([]types.ImageReplyCommand, len(images))
	for index, image := range images {
		commands[index] = imageReplyCommandWithMIME(meta, image, "image/png")
	}

	markCommandSideEffectStarted(ctx)

	if err := ordered.SendImageReplies(ctx, commands); err != nil {
		return errors.Join(errStockImageDeliveryUnknown, fmt.Errorf("send ordered stock cards: %w", err))
	}

	return nil
}

func (s *Service) handleStockError(ctx context.Context, meta *types.MessageContext, err error) bool {
	messageKey := "bot.stock.unavailable"
	params := []messageprovider.Param(nil)
	class := "provider_unavailable"

	switch {
	case errors.Is(err, stock.ErrStockNotFound):
		messageKey = "bot.stock.not_found"
		class = "not_found"
	case errors.Is(err, stock.ErrInsufficientData):
		messageKey = "bot.stock.insufficient_data"
		class = "insufficient_data"
	default:
		if ambiguous, ok := errors.AsType[*stock.AmbiguousError](err); ok {
			messageKey = "bot.stock.ambiguous"
			params = []messageprovider.Param{messageprovider.P("Candidates", formatStockCandidates(ambiguous.Candidates))}
			class = "ambiguous"
		} else if apiError, ok := errors.AsType[*tossinvest.APIError](err); ok {
			switch apiError.Kind {
			case tossinvest.ErrorForbidden:
				messageKey = "bot.stock.ip_forbidden"
				class = "ip_forbidden"
			case tossinvest.ErrorRateLimited:
				messageKey = "bot.stock.rate_limited"
				class = "rate_limited"
			case tossinvest.ErrorBadRequest, tossinvest.ErrorUnauthorized, tossinvest.ErrorNotFound, tossinvest.ErrorProvider:
				class = "provider_" + string(apiError.Kind)
			default:
				class = "provider_unknown"
			}
		}
	}

	if s.logger != nil {
		s.logger.Warn("stock_cards_failed", slog.String("error_class", class), slog.String("room", stockRoomID(meta)))
	}

	return s.sendReplyWithPolicy(ctx, meta, s.messages.Get(messageKey, params...), types.ReplyPolicy{FailureLog: "send_stock_error_failed"})
}

func stockRoomID(meta *types.MessageContext) string {
	if meta == nil {
		return ""
	}

	return meta.RoomID
}

func formatStockCandidates(candidates []stock.Resolution) string {
	const maximumCandidates = 5

	formatted := make([]string, 0, min(len(candidates), maximumCandidates))

	for _, candidate := range candidates[:min(len(candidates), maximumCandidates)] {
		formatted = append(formatted, fmt.Sprintf("%s · %s (%s)", candidate.Name, candidate.Symbol, candidate.Market))
	}

	return strings.Join(formatted, "\n")
}
