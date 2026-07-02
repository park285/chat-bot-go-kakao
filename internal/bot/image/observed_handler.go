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

		if c.Deps.Runtime.RejectIfBanned(meta) {
			return true
		}

		if strings.TrimSpace(meta.UserID) == "" {
			c.Deps.Runtime.ObserveIgnoredCommand()

			return true
		}

		if !c.Deps.Runtime.ResolveActiveSessionUnderLock(ctx, meta) {
			return true
		}

		if c.EnqueueImageQuestion(ctx, meta, imageURL, parsed.Prompt) {
			c.Deps.Metrics.ObserveBotAskAccepted()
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

	if c.Deps.Draw.LoadPreviousDrawState(ctx, meta, parsed.Prompt) {
		c.Deps.Draw.HandleDrawImageCommand(ctx, meta, parsed)

		return true
	}

	c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)

	return true
}

func (c Controller) RememberObservedImage(ctx context.Context, meta *MessageMeta, imageURL string) {
	if c.Deps.ObservedImages == nil || strings.TrimSpace(imageURL) == "" {
		return
	}

	storeCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	if err := c.Deps.ObservedImages.Store(storeCtx, meta, imageURL); err != nil {
		if c.Deps.Logger != nil && !errors.Is(err, ErrObservedAnchorKey) {
			c.Deps.Logger.Warn("observed_image_store_failed",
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
	if c.Deps.ObservedImages == nil {
		return "", false
	}

	loadCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	imageURL, ok, err := c.Deps.ObservedImages.Get(loadCtx, meta)
	if err != nil {
		if c.Deps.Logger != nil && !errors.Is(err, ErrObservedAnchorKey) {
			c.Deps.Logger.Warn("observed_image_lookup_failed",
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
