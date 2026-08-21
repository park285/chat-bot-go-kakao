package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

type mentionInboxDelivery struct {
	repository    mentioninbox.DeliveryRepository
	failures      mentioninbox.FailureRepository
	metrics       mentioninbox.DeliveryMetrics
	replier       markdownReplier
	profileLookup profile.LookupClient
	accessPolicy  mentioninbox.AccessPolicy
	bannedUserIDs map[string]struct{}
	bannedRoomIDs map[string]struct{}
	claimLocks    mentionInboxClaimLocks
	logger        *slog.Logger
}

func newMentionInboxDelivery(opts *Options, runtime *serviceRuntimeConfig, logger *slog.Logger) *mentionInboxDelivery {
	if opts == nil || !opts.MentionInboxEnabled || isNilDependency(opts.MentionInboxRepository) {
		return nil
	}

	return &mentionInboxDelivery{
		repository:    opts.MentionInboxRepository,
		failures:      opts.MentionInboxFailureRepository,
		metrics:       opts.MentionInboxMetrics,
		replier:       opts.MarkdownReplier,
		profileLookup: opts.ProfileLookup,
		accessPolicy:  mentioninbox.NewAccessPolicy(opts.MentionInboxEnabled, opts.MentionInboxDisabledRoomIDs, opts.MentionInboxDisabledUserIDs),
		bannedUserIDs: runtime.bannedUserIDs,
		bannedRoomIDs: runtime.bannedRoomIDs,
		logger:        logger,
	}
}

func (delivery *mentionInboxDelivery) handleReturn(ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext) bool {
	roomID, userID, eligible := delivery.returnIdentity(msg, meta)
	if !eligible {
		return true
	}

	for {
		claim, found, loadErr := delivery.repository.LoadActiveClaim(ctx, roomID, userID)
		if loadErr != nil {
			return delivery.failDigest(ctx, mentioninbox.Claim{}, 0, loadErr, "mention_digest_load_failed")
		}

		if !found {
			return true
		}

		reload, result := delivery.handleLockedClaim(ctx, claim.ID, roomID, userID, isOpenChatContext(meta))
		if reload {
			continue
		}

		return result
	}
}

func (delivery *mentionInboxDelivery) handleClaim(
	ctx context.Context,
	claim mentioninbox.Claim,
	roomID string,
	userID string,
	openChat bool,
) bool {
	envelopeErr := validateMentionDigestClaimEnvelope(claim, roomID, userID)
	if envelopeErr != nil {
		return delivery.failDigest(
			ctx,
			claim,
			0,
			errors.Join(mentioninbox.ErrPermanentValidation, envelopeErr),
			"mention_digest_claim_invalid",
		)
	}

	if claim.State == mentioninbox.ClaimStatePreparing {
		prepared, prepareErr := delivery.prepareDigest(ctx, claim)
		if prepareErr != nil {
			if mentionDigestPrepareExpired(claim, time.Now().UTC()) {
				prepareErr = errors.Join(errMentionDigestRetryExpired, prepareErr)
			}

			return delivery.failDigest(ctx, claim, 0, prepareErr, "mention_digest_prepare_failed")
		}

		claim = prepared
	}

	return delivery.deliverClaim(ctx, claim, openChat)
}

func (delivery *mentionInboxDelivery) deliverClaim(ctx context.Context, claim mentioninbox.Claim, openChat bool) bool {
	switch claim.State {
	case mentioninbox.ClaimStateDelivered, mentioninbox.ClaimStateFailed:
		return true
	case mentioninbox.ClaimStateReady:
	default:
		return delivery.failDigest(ctx, claim, 0, mentioninbox.ErrClaimNotReady, "mention_digest_state_invalid")
	}

	validationErr := validateReadyMentionDigestClaim(claim)
	if validationErr != nil {
		return delivery.failDigest(
			ctx,
			claim,
			0,
			errors.Join(mentioninbox.ErrPermanentValidation, validationErr),
			"mention_digest_ready_claim_invalid",
		)
	}

	if mentionDigestRetryExpired(claim, time.Now().UTC()) {
		return delivery.failDigest(
			ctx,
			claim,
			0,
			errMentionDigestRetryExpired,
			"mention_digest_retry_window_expired",
		)
	}

	deliveryStarted, startErr := delivery.repository.RecordDeliveryStart(ctx, claim.ID, time.Now().UTC())
	if startErr != nil {
		return delivery.failDigest(ctx, claim, 0, startErr, "mention_digest_delivery_start_failed")
	}

	if !deliveryStarted {
		return true
	}

	outcome, sendErr := delivery.replier.SendMarkdownReplyConfirmed(ctx, types.MarkdownReplyCommand{
		RoomID:          claim.RoomID,
		Markdown:        claim.MarkdownBody,
		ClientRequestID: mentioninbox.ClientRequestID(claim.ID),
		ThreadID:        claim.ReplyThreadID,
		ThreadScope:     claim.ReplyThreadScope,
		OpenChat:        openChat,
	})
	if sendErr == nil {
		sendErr = requireConfirmedDelivery(outcome)
	}

	if sendErr != nil {
		return delivery.handleSendFailure(ctx, claim, sendErr)
	}

	completeErr := delivery.repository.CompleteClaim(ctx, claim.ID, time.Now().UTC())
	if completeErr != nil {
		return delivery.failDigest(ctx, claim, 0, completeErr, "mention_digest_complete_failed")
	}

	if delivery.metrics != nil {
		delivery.metrics.ObserveMentionDigestSend(mentioninbox.SendResultSuccess)
	}

	if delivery.logger != nil {
		delivery.logger.Info(
			"mention_digest_delivered",
			slog.String("claim", mentioninbox.ShortClaimID(claim.ID)),
			slog.Int("attempt", claim.Attempts+1),
		)
	}

	return true
}

func (delivery *mentionInboxDelivery) handleSendFailure(
	ctx context.Context,
	claim mentioninbox.Claim,
	err error,
) bool {
	if errors.Is(err, iris.ErrPermanent) {
		return delivery.failDigest(ctx, claim, 0, err, "mention_digest_send_failed")
	}

	result, recordErr := delivery.failures.RecordSendFailure(ctx, claim.ID, time.Now().UTC())
	if recordErr != nil {
		delivery.observeFailure("mention_digest_send_failed", claim, 0, mentioninbox.SendResultRetryable)

		if delivery.logger != nil {
			delivery.logger.Error(
				"mention_digest_send_failure_record_failed",
				slog.String("claim", mentioninbox.ShortClaimID(claim.ID)),
				slog.Any("error", recordErr),
			)
		}

		return true
	}

	if !result.Applied {
		return true
	}

	if result.State == mentioninbox.ClaimStateFailed {
		delivery.observeFailure("mention_digest_attempt_limit_reached", claim, 0, mentioninbox.SendResultPermanent)

		return true
	}

	delivery.observeFailure("mention_digest_send_failed", claim, 0, mentioninbox.SendResultRetryable)

	return true
}

func (delivery *mentionInboxDelivery) prepareDigest(ctx context.Context, claim mentioninbox.Claim) (mentioninbox.Claim, error) {
	items, err := delivery.repository.ListClaimItems(ctx, claim.ID)
	if err != nil {
		return claim, fmt.Errorf("list mention digest claim items: %w", err)
	}

	if validationErr := validateMentionDigestItems(claim, items); validationErr != nil {
		return claim, errors.Join(mentioninbox.ErrPermanentValidation, validationErr)
	}

	canonicalNames := delivery.lookupNames(ctx, claim.RoomID, items)

	body, err := mentioninbox.RenderDigest(claim, items, canonicalNames)
	if err != nil {
		return claim, errors.Join(mentioninbox.ErrPermanentValidation, err)
	}

	prepared, err := delivery.repository.PrepareClaim(ctx, claim.ID, body, mentioninbox.MarkdownSHA256(body))
	if err != nil {
		return claim, fmt.Errorf("prepare mention digest claim: %w", err)
	}

	if delivery.metrics != nil {
		delivery.metrics.ObserveMentionDigestItems(len(items))
	}

	return prepared, nil
}

func (delivery *mentionInboxDelivery) lookupNames(ctx context.Context, roomID string, items []mentioninbox.Item) map[string]string {
	if delivery.profileLookup == nil || len(items) == 0 {
		return nil
	}

	seen := make(map[string]struct{}, len(items))
	userIDs := make([]string, 0, len(items))

	for index := range items {
		userID := strings.TrimSpace(items[index].SenderUserID)
		if userID == "" {
			continue
		}

		if _, exists := seen[userID]; exists {
			continue
		}

		seen[userID] = struct{}{}
		userIDs = append(userIDs, userID)
	}

	if len(userIDs) == 0 {
		return nil
	}

	members, err := delivery.profileLookup.ListMembersByUserID(ctx, roomID, userIDs)
	if err != nil {
		if delivery.logger != nil {
			delivery.logger.Warn("mention_digest_profile_lookup_failed", slog.Int("sender_count", len(userIDs)))
		}

		return nil
	}

	names := make(map[string]string, len(members))
	for _, member := range members {
		userID := strings.TrimSpace(member.UserID)
		nickname := strings.TrimSpace(member.Nickname)

		if userID == "" || nickname == "" {
			continue
		}

		if _, requested := seen[userID]; !requested {
			continue
		}

		names[userID] = nickname
	}

	return names
}

func (delivery *mentionInboxDelivery) blocked(roomID, userID string) bool {
	if scope := delivery.accessPolicy.BlockedScope(roomID, userID); scope != "" {
		if delivery.metrics != nil {
			delivery.metrics.ObserveMentionInboxPolicyBlock(mentioninbox.PolicyPhaseDelivery, scope, 1)
		}

		return true
	}

	if _, banned := delivery.bannedRoomIDs[strings.TrimSpace(roomID)]; banned {
		return true
	}

	_, banned := delivery.bannedUserIDs[strings.TrimSpace(userID)]

	return banned
}

func (delivery *mentionInboxDelivery) failDigest(
	ctx context.Context,
	claim mentioninbox.Claim,
	itemCount int,
	err error,
	event string,
) bool {
	permanent := errors.Is(err, iris.ErrPermanent) ||
		errors.Is(err, mentioninbox.ErrClaimNotReady) ||
		errors.Is(err, mentioninbox.ErrPermanentValidation) ||
		errors.Is(err, errMentionDigestRetryExpired)

	if permanent {
		claimID := strings.TrimSpace(claim.ID)
		if claimID == "" {
			delivery.observeFailure(event, claim, itemCount, mentioninbox.SendResultRetryable)
			webhookinbox.ReportProcessingFailure(ctx)

			return false
		}

		failErr := delivery.failures.FailClaim(ctx, claimID, time.Now().UTC())
		if failErr != nil && !errors.Is(failErr, mentioninbox.ErrClaimNotFound) {
			delivery.observeFailure(
				"mention_digest_failure_resolution_failed",
				claim,
				itemCount,
				mentioninbox.SendResultRetryable,
			)
			webhookinbox.ReportProcessingFailure(ctx)

			return false
		}

		delivery.observeFailure(event, claim, itemCount, mentioninbox.SendResultPermanent)

		// The optional digest is now terminally resolved. Continue the original
		// user message pipeline so a malformed claim cannot block later commands.
		return true
	}

	delivery.observeFailure(event, claim, itemCount, mentioninbox.SendResultRetryable)
	webhookinbox.ReportProcessingFailure(ctx)

	return false
}

func (delivery *mentionInboxDelivery) observeFailure(
	event string,
	claim mentioninbox.Claim,
	itemCount int,
	result string,
) {
	if delivery.metrics != nil {
		delivery.metrics.ObserveMentionDigestSend(result)
	}

	if delivery.logger != nil {
		delivery.logger.Warn(
			event,
			slog.String("claim", mentioninbox.ShortClaimID(claim.ID)),
			slog.Int("item_count", itemCount),
			slog.String("result", result),
		)
	}
}
