package bot

import (
	"log/slog"

	"github.com/park285/shared-go/v2/pkg/reflectutil"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	mentiondelivery "github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox/delivery"
)

func newMentionInboxDelivery(opts *Options, runtime *serviceRuntimeConfig, logger *slog.Logger) *mentiondelivery.Controller {
	if opts == nil || !opts.MentionInboxEnabled || reflectutil.IsNil(opts.MentionInboxRepository) {
		return nil
	}

	return &mentiondelivery.Controller{Deps: mentiondelivery.Dependencies{
		Repository:    opts.MentionInboxRepository,
		Failures:      opts.MentionInboxFailureRepository,
		Metrics:       opts.MentionInboxMetrics,
		Replier:       opts.MarkdownReplier,
		ProfileLookup: opts.ProfileLookup,
		AccessPolicy:  mentioninbox.NewAccessPolicy(opts.MentionInboxEnabled, opts.MentionInboxDisabledRoomIDs, opts.MentionInboxDisabledUserIDs),
		BannedUserIDs: runtime.bannedUserIDs,
		BannedRoomIDs: runtime.bannedRoomIDs,
		Logger:        logger,
	}}
}
