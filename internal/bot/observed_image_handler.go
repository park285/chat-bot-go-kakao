package bot

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (s observedImageController) handleIncomingObservedImageCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	switch parsed.Kind {
	case parse.CommandAsk, parse.CommandAskImage:
		imageURL, ok := s.observedImageURL(ctx, meta)
		if !ok {
			return false
		}

		if s.rejectIfBanned(meta) {
			return true
		}

		if strings.TrimSpace(meta.userID) == "" {
			s.observeIgnoredCommand()

			return true
		}

		if !s.resolveActiveSessionUnderLock(ctx, meta) {
			return true
		}

		if (imageController(s)).enqueueImageQuestion(ctx, meta, imageURL, parsed.Prompt) {
			s.metrics.ObserveBotAskAccepted()
		}

		return true
	case parse.CommandDrawImage:
		return s.handleObservedDrawImageCommand(ctx, meta, parsed)
	default:
		return false
	}
}

func (s observedImageController) handleObservedDrawImageCommand(ctx context.Context, meta *messageContext, parsed parse.ParsedCommand) bool {
	imageURL, ok := s.observedImageURL(ctx, meta)
	if !ok {
		return false
	}

	draw := drawController(s)
	if _, hasState := draw.loadPreviousDrawState(ctx, meta, parsed.Prompt); hasState {
		draw.handleDrawImageCommand(ctx, meta, parsed)

		return true
	}

	draw.handleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

	return true
}

func (s observedImageController) rememberObservedImage(ctx context.Context, meta *messageContext, imageURL string) {
	if s.Service == nil || s.observedImages == nil || strings.TrimSpace(imageURL) == "" {
		return
	}

	storeCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	if err := s.observedImages.Store(storeCtx, meta, imageURL); err != nil {
		if s.logger != nil && !errors.Is(err, ErrObservedImageAnchorKey) {
			s.logger.Warn("observed_image_store_failed",
				slog.Any("error", err),
				slog.String("room", meta.roomID),
				slog.String("thread_id", meta.threadID),
				slog.String("observed_thread_id", meta.observedThreadID),
				slog.String("chat_log_id", meta.chatLogID),
				slog.String("user_id", meta.userID),
			)
		}

		return
	}
}

func (s observedImageController) observedImageURL(ctx context.Context, meta *messageContext) (string, bool) {
	if s.Service == nil || s.observedImages == nil {
		return "", false
	}

	loadCtx, cancel := s.newDependencyContext(ctx)
	defer cancel()

	imageURL, ok, err := s.observedImages.Get(loadCtx, meta)
	if err != nil {
		if s.logger != nil && !errors.Is(err, ErrObservedImageAnchorKey) {
			s.logger.Warn("observed_image_lookup_failed",
				slog.Any("error", err),
				slog.String("room", meta.roomID),
				slog.String("thread_id", meta.threadID),
				slog.String("observed_thread_id", meta.observedThreadID),
				slog.String("chat_log_id", meta.chatLogID),
				slog.String("user_id", meta.userID),
			)
		}

		return "", false
	}

	imageURL = strings.TrimSpace(imageURL)

	return imageURL, ok && imageURL != ""
}
