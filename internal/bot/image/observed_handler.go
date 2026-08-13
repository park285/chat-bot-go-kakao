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

	switch parsed.Kind {
	case parse.CommandAsk, parse.CommandAskImage:
		sources, ok := c.observedImageSources(ctx, meta)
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

		if c.EnqueueImageSources(ctx, meta, sources, parsed.Prompt) {
			c.Deps.Metrics.ObserveBotAskAccepted()
		}

		return true
	case parse.CommandDrawImage, parse.CommandDrawImageEdit:
		return c.handleObservedDrawImageCommand(ctx, meta, parsed)
	default:
		return false
	}
}

func (c Controller) handleObservedDrawImageCommand(ctx context.Context, meta *types.MessageContext, parsed parse.ParsedCommand) bool {
	sources, ok := c.observedImageSources(ctx, meta)
	if !ok {
		return false
	}

	if c.Deps.DrawState.LoadPreviousDrawState(ctx, meta) {
		c.Deps.DrawState.HandleDrawImageCommand(ctx, meta, parsed)

		return true
	}

	if len(sources) != 1 {
		return c.handleUnavailableDirectSource(ctx, meta, parsed)
	}

	if sources[0].MediaRef != nil {
		c.Deps.Draw.HandleIncomingDrawImageEditSource(ctx, meta, sources[0], parsed.Prompt, true)
	} else {
		imageURL, ok := singleURLSource(sources)
		if !ok {
			return c.handleUnavailableDirectSource(ctx, meta, parsed)
		}

		c.Deps.Draw.HandleIncomingDrawImageEdit(ctx, meta, imageURL, parsed.Prompt, true)
	}

	return true
}

func (c Controller) RememberObservedImage(ctx context.Context, meta *types.MessageContext, imageURL string) error {
	if strings.TrimSpace(imageURL) == "" {
		return nil
	}

	source, err := media.NewURLSource(imageURL)
	if err != nil {
		return fmt.Errorf("create observed URL source: %w", err)
	}

	if err := c.RememberObservedSources(ctx, meta, []media.ImageSource{source}); err != nil {
		return fmt.Errorf("remember observed URL source: %w", err)
	}

	return nil
}

func (c Controller) RememberObservedSources(ctx context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
	if c.Deps.ObservedImages == nil || len(sources) == 0 {
		return nil
	}

	storeCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	var err error

	if repository, ok := c.Deps.ObservedImages.(observed.SourceRepository); ok {
		err = repository.StoreSources(storeCtx, meta, sources)
	} else if imageURL, ok := singleURLSource(sources); ok {
		err = c.Deps.ObservedImages.Store(storeCtx, meta, imageURL)
	} else {
		err = media.ErrInvalidImageSource
	}

	if err != nil {
		if c.Deps.Logger != nil && !errors.Is(err, observed.ErrAnchorKey) {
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

func (c Controller) observedImageURL(ctx context.Context, meta *types.MessageContext) (string, bool) {
	sources, ok := c.observedImageSources(ctx, meta)
	if !ok {
		return "", false
	}

	return singleURLSource(sources)
}

func (c Controller) observedImageSources(ctx context.Context, meta *types.MessageContext) ([]media.ImageSource, bool) {
	if c.Deps.ObservedImages == nil {
		return nil, false
	}

	loadCtx, cancel := c.Deps.Runtime.NewDependencyContext(ctx)
	defer cancel()

	sources, ok, err := c.loadObservedImageSources(loadCtx, meta)
	if err != nil {
		if c.Deps.Logger != nil && !errors.Is(err, observed.ErrAnchorKey) {
			c.Deps.Logger.Warn("observed_image_lookup_failed",
				slog.Any("error", err),
				slog.String("room_ref", privacylog.Ref(meta.RoomID)),
				slog.String("thread_id_ref", privacylog.Ref(meta.ThreadID)),
				slog.String("chat_log_id_ref", privacylog.Ref(meta.ChatLogID)),
				slog.String("user_id_ref", privacylog.Ref(meta.UserID)),
				slog.Bool("thread_from_chat_log_graft", meta.ThreadFromChatLogGraft),
			)
		}

		return nil, false
	}

	if !ok || !validVisionSources(sources) {
		return nil, false
	}

	return media.CloneImageSources(sources), true
}

func (c Controller) loadObservedImageSources(
	ctx context.Context,
	meta *types.MessageContext,
) ([]media.ImageSource, bool, error) {
	if repository, supported := c.Deps.ObservedImages.(observed.SourceRepository); supported {
		sources, ok, err := repository.GetSources(ctx, meta)
		if err != nil {
			return nil, false, fmt.Errorf("get observed source records: %w", err)
		}

		return sources, ok, nil
	}

	imageURL, ok, err := c.Deps.ObservedImages.Get(ctx, meta)
	if err != nil {
		return nil, false, fmt.Errorf("get legacy observed image URL: %w", err)
	}

	if !ok {
		return nil, false, nil
	}

	source, err := media.NewURLSource(imageURL)
	if err != nil {
		return nil, false, fmt.Errorf("create legacy observed URL source: %w", err)
	}

	return []media.ImageSource{source}, true, nil
}
