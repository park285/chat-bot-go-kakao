package image

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func (c Controller) HandleIncomingObservedImageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	if !parsed.Accepted || strings.TrimSpace(parsed.Prompt) == "" {
		return false
	}

	if parsed.Kind.IsDrawImage() {
		return c.handleObservedDrawImageCommand(ctx, meta, parsed)
	}

	if !parsed.Kind.IsQuestion() {
		return false
	}

	sources, err := c.observedImageSources(ctx, meta)
	if err != nil {
		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	if len(sources) == 0 {
		return false
	}

	if strings.TrimSpace(meta.UserID) == "" {
		c.Deps.Runtime.ObserveIgnoredCommand()

		return true
	}

	if !c.Deps.Runtime.ResolveImageSessionUnderLock(ctx, meta) {
		return true
	}

	if c.EnqueueImageSources(ctx, meta, sources, parsed.Prompt) {
		c.Deps.Metrics.ObserveBotAskAccepted()
	}

	return true
}

func (c Controller) handleObservedDrawImageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	sources, err := c.observedImageSources(ctx, meta)
	if err != nil {
		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	if len(sources) == 0 {
		return false
	}

	hasState, err := c.Deps.DrawState.LoadPreviousDrawState(ctx, meta)
	if err != nil {
		c.Deps.Logger.Warn("draw_state_lookup_failed", slog.Any("error", err))

		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	if hasState {
		c.Deps.DrawState.HandleDrawImageCommand(ctx, meta, parsed)

		return true
	}

	if len(sources) != 1 {
		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	if sources[0].MediaRef != nil {
		c.Deps.Draw.HandleIncomingDrawImageEditSource(ctx, meta, sources[0], parsed.Prompt)
	} else {
		imageURL, ok := singleURLSource(sources)
		if !ok {
			return c.handleUnavailableDirectSource(ctx, meta, parsed)
		}

		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt)
	}

	return true
}

func (c Controller) RememberObservedSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
	if c.Deps.ObservedImages == nil || len(sources) == 0 {
		return nil
	}

	storeCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	err := c.Deps.ObservedImages.StoreSources(storeCtx, meta, sources)
	if err != nil {
		if !errors.Is(err, observed.ErrAnchorKey) {
			c.Deps.Logger.Warn("observed_image_store_failed",
				slog.Any("error", err),
				slog.String("room_ref", privacylog.Ref(meta.RoomID)),
				slog.String("thread_id_ref", privacylog.Ref(meta.ThreadID)),
				slog.String("chat_log_id_ref", privacylog.Ref(meta.ChatLogID)),
				slog.String("user_id_ref", privacylog.Ref(meta.UserID)),
				slog.Bool("thread_from_chat_log_graft", meta.ThreadFromChatLogGraft),
			)
		}

		return fmt.Errorf("store observed image: %w", err)
	}

	return nil
}

func (c Controller) observedImageSources(ctx context.Context, meta *types.MessageContext) ([]media.ImageSource, error) {
	if c.Deps.ObservedImages == nil {
		return nil, nil
	}

	loadCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	sources, ok, err := c.Deps.ObservedImages.GetSources(loadCtx, meta)
	if err != nil {
		if errors.Is(err, observed.ErrAnchorKey) {
			return nil, nil
		}

		c.Deps.Logger.Warn("observed_image_lookup_failed",
			slog.Any("error", err),
			slog.String("room_ref", privacylog.Ref(meta.RoomID)),
			slog.String("thread_id_ref", privacylog.Ref(meta.ThreadID)),
			slog.String("chat_log_id_ref", privacylog.Ref(meta.ChatLogID)),
			slog.String("user_id_ref", privacylog.Ref(meta.UserID)),
			slog.Bool("thread_from_chat_log_graft", meta.ThreadFromChatLogGraft),
		)

		return nil, fmt.Errorf("load observed image sources: %w", err)
	}

	if !ok {
		return nil, nil
	}

	if !validVisionSources(sources) {
		return nil, media.ErrInvalidImageSource
	}

	return sources, nil
}
