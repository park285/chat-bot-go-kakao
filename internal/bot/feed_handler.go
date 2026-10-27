package bot

import (
	"context"
	jsonv2 "encoding/json/v2"
	"log/slog"

	"github.com/park285/iris-client-go/v3/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/irisroute"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type kakaoFeedEventMetrics interface {
	ObserveKakaoFeedEvent()
	ObserveKakaoFeedEventDegraded(status string)
}

type kakaoFeedEventHandler struct {
	logger  *slog.Logger
	metrics botMetrics
	next    webhookinbox.Dispatcher
}

func NewKakaoFeedEventHandler(logger *slog.Logger, metrics botMetrics, next webhookinbox.Dispatcher) webhookinbox.Dispatcher {
	return &kakaoFeedEventHandler{logger: logger, metrics: metrics, next: next}
}

func (h *kakaoFeedEventHandler) HandleMessage(ctx context.Context, msg *webhook.Message) {
	if h == nil || msg == nil {
		return
	}

	mc := webhook.NewMessageContext(msg)
	if mc.EventType() != webhook.EventTypeKakaoFeed {
		if h.next != nil {
			h.next.HandleMessage(ctx, msg)
		}

		return
	}

	if irisroute.Classify(mc.Route()) != irisroute.RolePrimary {
		h.observeRejectedFeedRoute(mc.Route())

		return
	}

	h.observeFeedEvent(mc)
}

func (h *kakaoFeedEventHandler) observeFeedEvent(mc webhook.MessageContext) {
	metrics, hasMetrics := h.metrics.(kakaoFeedEventMetrics)
	if hasMetrics {
		metrics.ObserveKakaoFeedEvent()
	}

	status := mc.EventStatus()
	schemaVersion, hasSchemaVersion := mc.EventSchemaVersion()
	h.logFeedEvent(mc, status, schemaVersion)

	// status 4종 분류는 schemaVersion 1 계약이므로 미지원 버전은 수신 관측까지만 수행한다.
	if !hasSchemaVersion || schemaVersion != webhook.KakaoFeedSchemaVersion {
		return
	}

	if hasMetrics && isDegradedKakaoFeedStatus(status) {
		metrics.ObserveKakaoFeedEventDegraded(status)
	}
}

func (h *kakaoFeedEventHandler) logFeedEvent(mc webhook.MessageContext, status string, schemaVersion int) {
	if h.logger == nil {
		return
	}

	args := []any{
		slog.String("status", status),
		slog.String("kind", mc.EventKind()),
		slog.String("room", mc.RoomID()),
		slog.Int("schema_version", schemaVersion),
	}

	if feedType, ok := kakaoFeedTypeFromPayload(mc.EventPayload()); ok {
		args = append(args, slog.Int64("feed_type", feedType))
	}

	h.logger.Info("kakao_feed_event_received", args...)
}

func (h *kakaoFeedEventHandler) observeRejectedFeedRoute(route string) {
	if h.logger != nil {
		h.logger.Warn(
			"iris_webhook_route_rejected",
			slog.String("reason", "kakao_feed_non_primary_route"),
			slog.Bool("route_present", route != ""),
		)
	}

	if metrics, ok := h.metrics.(irisWebhookRouteMetrics); ok {
		metrics.ObserveIrisWebhookRouteRejected()
	}
}

func kakaoFeedTypeFromPayload(payload []byte) (int64, bool) {
	var envelope struct {
		FeedType *int64 `json:"feedType"`
	}

	if err := jsonv2.Unmarshal(payload, &envelope); err != nil || envelope.FeedType == nil {
		return 0, false
	}

	return *envelope.FeedType, true
}

func isDegradedKakaoFeedStatus(status string) bool {
	switch status {
	case webhook.KakaoFeedStatusUnknown, webhook.KakaoFeedStatusSchemaError, webhook.KakaoFeedStatusDecodeError:
		return true
	default:
		return false
	}
}
