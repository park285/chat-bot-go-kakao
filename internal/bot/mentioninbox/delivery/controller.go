package delivery

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"

	iris "github.com/park285/iris-client-go/v4/iris"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/irisreply"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/webhookinbox"
)

// Controller은 멘션 알림 claim의 잠금·검증·전송·완료를 소유한다.
// 같은 인스턴스는 claim 잠금을 공유하며 시작 후 Deps를 바꾸지 않는다.
type Controller struct {
	Deps       Dependencies
	claimLocks mentionInboxClaimLocks
}

// Dependencies는 멘션 알림 전송의 저장소와 정책이다. 소유 Service가 한 번 조립한다.
type Dependencies struct {
	Repository mentioninbox.DeliveryRepository
	Failures   mentioninbox.FailureRepository
	Metrics    mentioninbox.DeliveryMetrics
	Replier    interface {
		SendMarkdownReplyConfirmed(context.Context, types.MarkdownReplyCommand) (irisreply.DeliveryOutcome, error)
	}
	ProfileLookup profile.LookupClient
	AccessPolicy  mentioninbox.AccessPolicy
	BannedUserIDs map[string]struct{}
	BannedRoomIDs map[string]struct{}
	Logger        *slog.Logger
}

// HandleReturn은 복귀 사용자의 기존 claim을 처리한다. 반환값이 true면 원래 메시지 처리를 계속하고,
// 반환값이 false면 inbox가 재시도하도록 처리 실패를 기록한다. 불명확한 전송은 성공으로 바꾸지 않는다.
func (delivery *Controller) HandleReturn(ctx context.Context, msg *types.IncomingMessage, meta *types.MessageContext) bool {
	roomID, userID, eligible := delivery.returnIdentity(msg, meta)
	if !eligible {
		return true
	}

	for {
		claim, found, loadErr := delivery.Deps.Repository.LoadActiveClaim(ctx, roomID, userID)
		if loadErr != nil {
			return delivery.failDigest(ctx, mentioninbox.Claim{}, loadErr, "mention_digest_load_failed")
		}

		if !found {
			return true
		}

		reload, result := delivery.handleLockedClaim(ctx, claim.ID, roomID, userID, types.IsOpenChatContext(meta))
		if reload {
			continue
		}

		return result
	}
}

func (delivery *Controller) handleClaim(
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
			errors.Join(mentioninbox.ErrPermanentValidation, envelopeErr),
			"mention_digest_claim_invalid",
		)
	}

	if claim.State == mentioninbox.ClaimStatePreparing {
		prepared, prepareErr := delivery.prepareDigest(ctx, claim, openChat)
		if prepareErr != nil {
			if mentionDigestPrepareExpired(claim, time.Now().UTC()) {
				prepareErr = errors.Join(errMentionDigestRetryExpired, prepareErr)
			}

			return delivery.failDigest(ctx, claim, prepareErr, "mention_digest_prepare_failed")
		}

		claim = prepared
	}

	return delivery.deliverClaim(ctx, claim, openChat)
}

func (delivery *Controller) deliverClaim(ctx context.Context, claim mentioninbox.Claim, openChat bool) bool {
	switch claim.State {
	case mentioninbox.ClaimStateDelivered, mentioninbox.ClaimStateFailed:
		return true
	case mentioninbox.ClaimStateReady:
	default:
		return delivery.failDigest(ctx, claim, mentioninbox.ErrClaimNotReady, "mention_digest_state_invalid")
	}

	validationErr := validateReadyMentionDigestClaim(claim)
	if validationErr != nil {
		return delivery.failDigest(
			ctx,
			claim,
			errors.Join(mentioninbox.ErrPermanentValidation, validationErr),
			"mention_digest_ready_claim_invalid",
		)
	}

	if mentionDigestRetryExpired(claim, time.Now().UTC()) {
		return delivery.failDigest(
			ctx,
			claim,
			errMentionDigestRetryExpired,
			"mention_digest_retry_window_expired",
		)
	}

	deliveryStarted, startErr := delivery.Deps.Repository.RecordDeliveryStart(ctx, claim.ID, time.Now().UTC())
	if startErr != nil {
		return delivery.failDigest(ctx, claim, startErr, "mention_digest_delivery_start_failed")
	}

	if !deliveryStarted {
		return true
	}

	outcome, sendErr := delivery.Deps.Replier.SendMarkdownReplyConfirmed(ctx, types.MarkdownReplyCommand{
		RoomID:          claim.RoomID,
		Markdown:        claim.MarkdownBody,
		ClientRequestID: mentioninbox.ClientRequestID(claim.ID),
		ThreadID:        claim.ReplyThreadID,
		OpenChat:        openChat,
		Plaintext:       !claim.RichText,
	})
	if sendErr == nil {
		sendErr = outcome.RequireConfirmation()
	}

	if sendErr != nil {
		return delivery.handleSendFailure(ctx, claim, sendErr)
	}

	completeErr := delivery.Deps.Repository.CompleteClaim(pgxdb.WithControlAcquire(ctx), claim.ID, time.Now().UTC())
	if completeErr != nil {
		return delivery.failDigest(ctx, claim, completeErr, "mention_digest_complete_failed")
	}

	if delivery.Deps.Metrics != nil {
		delivery.Deps.Metrics.ObserveMentionDigestSend(mentioninbox.SendResultSuccess)
	}

	if delivery.Deps.Logger != nil {
		delivery.Deps.Logger.Info(
			"mention_digest_delivered",
			slog.String("claim", mentioninbox.ShortClaimID(claim.ID)),
			slog.Int("attempt", claim.Attempts+1),
		)
	}

	return true
}

func (delivery *Controller) handleSendFailure(
	ctx context.Context,
	claim mentioninbox.Claim,
	err error,
) bool {
	if errors.Is(err, iris.ErrPermanent) {
		return delivery.failDigest(ctx, claim, err, "mention_digest_send_failed")
	}

	result, recordErr := delivery.Deps.Failures.RecordSendFailure(pgxdb.WithControlAcquire(ctx), claim.ID, time.Now().UTC())
	if recordErr != nil {
		delivery.observeFailure("mention_digest_send_failed", claim, mentioninbox.SendResultRetryable)

		if delivery.Deps.Logger != nil {
			delivery.Deps.Logger.Error(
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
		delivery.observeFailure("mention_digest_attempt_limit_reached", claim, mentioninbox.SendResultPermanent)

		return true
	}

	delivery.observeFailure("mention_digest_send_failed", claim, mentioninbox.SendResultRetryable)

	return true
}

// prepareDigest는 본문과 함께 방 유형에 따른 전송 형식을 저장해 재시도가 같은 wire 요청을 보내게 한다.
func (delivery *Controller) prepareDigest(ctx context.Context, claim mentioninbox.Claim, openChat bool) (mentioninbox.Claim, error) {
	items, err := delivery.Deps.Repository.ListClaimItems(ctx, claim.ID)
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

	prepared, err := delivery.Deps.Repository.PrepareClaim(ctx, claim.ID, body, mentioninbox.MarkdownSHA256(body), openChat)
	if err != nil {
		return claim, fmt.Errorf("prepare mention digest claim: %w", err)
	}

	if delivery.Deps.Metrics != nil {
		delivery.Deps.Metrics.ObserveMentionDigestItems(len(items))
	}

	return prepared, nil
}

func (delivery *Controller) lookupNames(ctx context.Context, roomID string, items []mentioninbox.Item) map[string]string {
	if delivery.Deps.ProfileLookup == nil || len(items) == 0 {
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

	members, err := delivery.Deps.ProfileLookup.ListMembersByUserID(ctx, roomID, userIDs)
	if err != nil {
		if delivery.Deps.Logger != nil {
			delivery.Deps.Logger.Warn("mention_digest_profile_lookup_failed", slog.Int("sender_count", len(userIDs)))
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

func (delivery *Controller) blocked(roomID, userID string) bool {
	if scope := delivery.Deps.AccessPolicy.BlockedScope(roomID, userID); scope != "" {
		if delivery.Deps.Metrics != nil {
			delivery.Deps.Metrics.ObserveMentionInboxPolicyBlock(mentioninbox.PolicyPhaseDelivery, scope, 1)
		}

		return true
	}

	if _, banned := delivery.Deps.BannedRoomIDs[strings.TrimSpace(roomID)]; banned {
		return true
	}

	_, banned := delivery.Deps.BannedUserIDs[strings.TrimSpace(userID)]

	return banned
}

func (delivery *Controller) failDigest(
	ctx context.Context,
	claim mentioninbox.Claim,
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
			delivery.observeFailure(event, claim, mentioninbox.SendResultRetryable)
			webhookinbox.ReportProcessingFailure(ctx)

			return false
		}

		failErr := delivery.Deps.Failures.FailClaim(pgxdb.WithControlAcquire(ctx), claimID, time.Now().UTC())
		if failErr != nil && !errors.Is(failErr, mentioninbox.ErrClaimNotFound) {
			delivery.observeFailure("mention_digest_failure_resolution_failed", claim, mentioninbox.SendResultRetryable)
			webhookinbox.ReportProcessingFailure(ctx)

			return false
		}

		delivery.observeFailure(event, claim, mentioninbox.SendResultPermanent)

		// 요약 처리를 종료한 뒤 원래 메시지 처리를 이어가 잘못된 claim이 후속 명령을 막지 않게 한다.
		return true
	}

	delivery.observeFailure(event, claim, mentioninbox.SendResultRetryable)
	webhookinbox.ReportProcessingFailure(ctx)

	return false
}

func (delivery *Controller) observeFailure(event string, claim mentioninbox.Claim, result string) {
	if delivery.Deps.Metrics != nil {
		delivery.Deps.Metrics.ObserveMentionDigestSend(result)
	}

	if delivery.Deps.Logger != nil {
		delivery.Deps.Logger.Warn(
			event,
			slog.String("claim", mentioninbox.ShortClaimID(claim.ID)),
			slog.String("result", result),
		)
	}
}
