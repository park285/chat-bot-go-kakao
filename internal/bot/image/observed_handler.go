package image

import (
	"context"
	"errors"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func (c Controller) HandleIncomingObservedImageCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	switch parsed.Kind {
	case parse.CommandAsk, parse.CommandAskImage:
		imageURL, ok := c.observedImageURL(ctx, meta)
		if !ok {
			return false
		}

		if c.rejectIfBanned(meta) {
			return true
		}

		if strings.TrimSpace(meta.UserID) == "" {
			c.observeIgnoredCommand()

			return true
		}

		if !c.resolveActiveSessionUnderLock(ctx, meta) {
			return true
		}

		if c.EnqueueImageQuestion(ctx, meta, imageURL, parsed.Prompt) {
			c.metrics.ObserveBotAskAccepted()
		}

		return true
	case parse.CommandDrawImage:
		return c.handleObservedDrawImageCommand(ctx, meta, parsed)
	default:
		return false
	}
}

func (c Controller) handleObservedDrawImageCommand(ctx context.Context, meta *MessageMeta, parsed parse.ParsedCommand) bool {
	imageURL, ok := c.observedImageURL(ctx, meta)
	if !ok {
		return false
	}

	if c.draw.LoadPreviousDrawState(ctx, meta, parsed.Prompt) {
		c.draw.HandleDrawImageCommand(ctx, meta, parsed)

		return true
	}

	c.draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

	return true
}

func (c Controller) RememberObservedImage(ctx context.Context, meta *MessageMeta, imageURL string) {
	if c.observedImages == nil || strings.TrimSpace(imageURL) == "" {
		return
	}

	storeCtx, cancel := c.dependencyContext(ctx)
	defer cancel()

	if err := c.observedImages.Store(storeCtx, meta, imageURL); err != nil {
		if c.logger != nil && !errors.Is(err, ErrObservedAnchorKey) {
			c.logger.Warn("observed_image_store_failed",
				slog.Any("error", err),
				slog.String("room", meta.RoomID),
				slog.String("thread_id", meta.ThreadID),
				slog.String("observed_thread_id", meta.ObservedThreadID),
				slog.String("chat_log_id", meta.ChatLogID),
				slog.String("user_id", meta.UserID),
			)
		}

		return
	}
}

func (c Controller) observedImageURL(ctx context.Context, meta *MessageMeta) (string, bool) {
	if c.observedImages == nil {
		return "", false
	}

	loadCtx, cancel := c.dependencyContext(ctx)
	defer cancel()

	imageURL, ok, err := c.observedImages.Get(loadCtx, meta)
	if err != nil {
		if c.logger != nil && !errors.Is(err, ErrObservedAnchorKey) {
			c.logger.Warn("observed_image_lookup_failed",
				slog.Any("error", err),
				slog.String("room", meta.RoomID),
				slog.String("thread_id", meta.ThreadID),
				slog.String("observed_thread_id", meta.ObservedThreadID),
				slog.String("chat_log_id", meta.ChatLogID),
				slog.String("user_id", meta.UserID),
			)
		}

		return "", false
	}

	imageURL = strings.TrimSpace(imageURL)

	return imageURL, ok && imageURL != ""
}
