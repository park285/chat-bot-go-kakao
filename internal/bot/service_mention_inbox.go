package bot

import (
	"context"
	"errors"
	"fmt"
	"log/slog"
	"strings"
	"time"
	"unicode/utf8"

	iris "github.com/park285/iris-client-go/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/webhookinbox"
)

func (s *Service) handleMentionInboxReturn(ctx context.Context, msg *IncomingMessage, meta *messageContext) bool {
	if s == nil || msg == nil || s.mentionInbox == nil {
		return true
	}
	if msg.IsMine || strings.TrimSpace(msg.Type) == string(memberidentity.MemberNicknameUpdatedEventType) {
		return true
	}
	if meta == nil {
		meta = messageContextFromIncoming(msg)
	}
	if meta == nil {
		return true
	}

	roomID, roomOK := mentioninbox.CanonicalPositiveID(meta.RoomID)
	userID := strings.TrimSpace(meta.UserID)
	if !roomOK || userID == "" || !s.mentionInboxTarget(userID) || s.mentionInboxBanned(roomID, userID) {
		return true
	}
	if !validMentionInboxReturnTarget(msg) {
		return true
	}

	claim, ok, err := s.mentionInbox.LoadActiveClaim(ctx, roomID, userID)
	if err != nil {
		return s.failMentionDigest(ctx, mentioninbox.Claim{}, 0, err, "mention_digest_load_failed")
	}
	if !ok {
		return true
	}
	if err := validateMentionDigestClaimEnvelope(claim, roomID, userID); err != nil {
		return s.failMentionDigest(ctx, claim, 0, errors.Join(mentioninbox.ErrPermanentValidation, err), "mention_digest_claim_invalid")
	}

	if claim.State == mentioninbox.ClaimStatePreparing {
		claim, err = s.prepareMentionDigest(ctx, claim)
		if err != nil {
			return s.failMentionDigest(ctx, claim, 0, err, "mention_digest_prepare_failed")
		}
	}
	if claim.State == mentioninbox.ClaimStateDelivered || claim.State == mentioninbox.ClaimStateFailed {
		return true
	}
	if claim.State != mentioninbox.ClaimStateReady {
		return s.failMentionDigest(ctx, claim, 0, mentioninbox.ErrClaimNotReady, "mention_digest_state_invalid")
	}
	if err := validateReadyMentionDigestClaim(claim); err != nil {
		return s.failMentionDigest(ctx, claim, 0, errors.Join(mentioninbox.ErrPermanentValidation, err), "mention_digest_ready_claim_invalid")
	}

	if err := s.mentionInbox.RecordAttempt(ctx, claim.ID, time.Now().UTC()); err != nil {
		if errors.Is(err, mentioninbox.ErrClaimAlreadyDelivered) {
			return true
		}

		return s.failMentionDigest(ctx, claim, 0, err, "mention_digest_attempt_record_failed")
	}

	err = s.markdownReplier.SendMarkdownReply(ctx, MarkdownReplyCommand{
		RoomID:          claim.RoomID,
		Markdown:        claim.MarkdownBody,
		ClientRequestID: mentioninbox.ClientRequestID(claim.ID),
		ThreadID:        claim.ReplyThreadID,
		ThreadScope:     claim.ReplyThreadScope,
	})
	if err != nil {
		return s.failMentionDigest(ctx, claim, 0, err, "mention_digest_send_failed")
	}

	if err := s.mentionInbox.CompleteClaim(ctx, claim.ID, time.Now().UTC()); err != nil {
		return s.failMentionDigest(ctx, claim, 0, err, "mention_digest_complete_failed")
	}

	if s.mentionInboxMetrics != nil {
		s.mentionInboxMetrics.ObserveMentionDigestSend(mentioninbox.SendResultSuccess)
	}
	if s.logger != nil {
		s.logger.Info(
			"mention_digest_delivered",
			slog.String("claim", mentioninbox.ShortClaimID(claim.ID)),
			slog.Int("attempt", claim.Attempts+1),
		)
	}

	return true
}

func (s *Service) prepareMentionDigest(ctx context.Context, claim mentioninbox.Claim) (mentioninbox.Claim, error) {
	items, err := s.mentionInbox.ListClaimItems(ctx, claim.ID)
	if err != nil {
		return claim, err
	}
	if err := validateMentionDigestItems(claim, items); err != nil {
		return claim, errors.Join(mentioninbox.ErrPermanentValidation, err)
	}

	canonicalNames := s.lookupMentionDigestNames(ctx, claim.RoomID, items)
	body, err := mentioninbox.RenderDigest(claim, items, canonicalNames)
	if err != nil {
		return claim, errors.Join(mentioninbox.ErrPermanentValidation, err)
	}

	prepared, err := s.mentionInbox.PrepareClaim(ctx, claim.ID, body, mentioninbox.MarkdownSHA256(body))
	if err != nil {
		return claim, err
	}
	if s.mentionInboxMetrics != nil {
		s.mentionInboxMetrics.ObserveMentionDigestItems(len(items))
	}

	return prepared, nil
}

func validateMentionDigestClaimEnvelope(claim mentioninbox.Claim, roomID, targetUserID string) error {
	canonicalRoomID, roomOK := mentioninbox.CanonicalPositiveID(claim.RoomID)
	canonicalReturnID, returnOK := mentioninbox.CanonicalPositiveID(claim.ReturnMessageID)
	canonicalThreadID, threadOK := mentioninbox.CanonicalPositiveID(claim.ReplyThreadID)
	targetUserID = strings.TrimSpace(targetUserID)
	claimTargetUserID := strings.TrimSpace(claim.TargetUserID)

	if !roomOK || canonicalRoomID != roomID {
		return errors.New("mention digest claim room mismatch")
	}
	if claimTargetUserID == "" || claimTargetUserID != targetUserID {
		return errors.New("mention digest claim target mismatch")
	}
	if !returnOK || canonicalReturnID != claim.ReturnMessageID ||
		!threadOK || canonicalThreadID != claim.ReplyThreadID || claim.ReplyThreadScope != 2 {
		return errors.New("mention digest claim reply target is invalid")
	}
	if claim.ReturnedAt.IsZero() || claim.RemainingCount < 0 || claim.Attempts < 0 {
		return errors.New("mention digest claim metadata is invalid")
	}
	if claim.ID != mentioninbox.ClaimID(canonicalRoomID, claimTargetUserID, canonicalReturnID) {
		return errors.New("mention digest claim identity mismatch")
	}
	if claim.State != mentioninbox.ClaimStatePreparing &&
		claim.State != mentioninbox.ClaimStateReady &&
		claim.State != mentioninbox.ClaimStateDelivered &&
		claim.State != mentioninbox.ClaimStateFailed {
		return fmt.Errorf("mention digest claim state %q is invalid", claim.State)
	}

	return nil
}

func validateReadyMentionDigestClaim(claim mentioninbox.Claim) error {
	body := claim.MarkdownBody
	if body == "" || strings.TrimSpace(body) != body {
		return errors.New("mention digest body is empty or non-canonical")
	}
	if utf8.RuneCountInString(body) > mentioninbox.MaxMarkdownRunes {
		return errors.New("mention digest body exceeds the internal limit")
	}
	if strings.TrimSpace(claim.BodySHA256) != claim.BodySHA256 || claim.BodySHA256 != mentioninbox.MarkdownSHA256(body) {
		return errors.New("mention digest body integrity check failed")
	}

	return nil
}

func validateMentionDigestItems(claim mentioninbox.Claim, items []mentioninbox.Item) error {
	if len(items) == 0 || len(items) > mentioninbox.MaxClaimItems {
		return fmt.Errorf("mention digest item count %d is invalid", len(items))
	}

	seen := make(map[int64]struct{}, len(items))
	for _, item := range items {
		roomID, roomOK := mentioninbox.CanonicalPositiveID(item.RoomID)
		sourceMessageID, sourceOK := mentioninbox.CanonicalPositiveID(item.SourceMessageID)
		if !roomOK || roomID != claim.RoomID || !sourceOK || sourceMessageID != item.SourceMessageID {
			return errors.New("mention digest item message identity mismatch")
		}
		if strings.TrimSpace(item.TargetUserID) != claim.TargetUserID || strings.TrimSpace(item.ClaimID) != claim.ID {
			return errors.New("mention digest item claim relation mismatch")
		}
		if strings.TrimSpace(item.SenderUserID) == "" || item.State != mentioninbox.ItemStateClaimed {
			return errors.New("mention digest item state is invalid")
		}
		if item.ID <= 0 || item.MentionedAt.IsZero() || item.MentionedAt.After(claim.ReturnedAt) {
			return errors.New("mention digest item timeline is invalid")
		}
		if _, duplicate := seen[item.ID]; duplicate {
			return errors.New("mention digest contains a duplicate item")
		}
		seen[item.ID] = struct{}{}
	}

	return nil
}

func (s *Service) lookupMentionDigestNames(ctx context.Context, roomID string, items []mentioninbox.Item) map[string]string {
	if s.profileLookup == nil || len(items) == 0 {
		return nil
	}

	seen := make(map[string]struct{}, len(items))
	userIDs := make([]string, 0, len(items))
	for _, item := range items {
		userID := strings.TrimSpace(item.SenderUserID)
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

	members, err := s.profileLookup.ListMembersByUserID(ctx, roomID, userIDs)
	if err != nil {
		if s.logger != nil {
			s.logger.Warn("mention_digest_profile_lookup_failed", slog.Int("sender_count", len(userIDs)))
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

func (s *Service) mentionInboxTarget(userID string) bool {
	_, ok := s.mentionInboxTargetUserIDs[strings.TrimSpace(userID)]

	return ok
}

func (s *Service) mentionInboxBanned(roomID, userID string) bool {
	if _, banned := s.bannedRoomIDs[strings.TrimSpace(roomID)]; banned {
		return true
	}
	_, banned := s.bannedUserIDs[strings.TrimSpace(userID)]

	return banned
}

func validMentionInboxReturnTarget(msg *IncomingMessage) bool {
	if msg == nil {
		return false
	}
	if _, ok := mentioninbox.CanonicalPositiveID(msg.ChatLogID); !ok {
		return false
	}
	if strings.TrimSpace(msg.ThreadID) == "" {
		return true
	}

	_, ok := mentioninbox.CanonicalPositiveID(msg.ThreadID)

	return ok
}

func (s *Service) failMentionDigest(
	ctx context.Context,
	claim mentioninbox.Claim,
	itemCount int,
	err error,
	event string,
) bool {
	permanent := errors.Is(err, iris.ErrPermanent) ||
		errors.Is(err, mentioninbox.ErrClaimNotReady) ||
		errors.Is(err, mentioninbox.ErrPermanentValidation)

	if permanent {
		claimID := strings.TrimSpace(claim.ID)
		if claimID == "" {
			s.observeMentionDigestFailure(event, claim, itemCount, mentioninbox.SendResultRetryable)
			webhookinbox.ReportProcessingFailure(ctx)

			return false
		}

		failErr := s.mentionInbox.FailClaim(ctx, claimID, time.Now().UTC())
		if failErr != nil && !errors.Is(failErr, mentioninbox.ErrClaimNotFound) {
			s.observeMentionDigestFailure(
				"mention_digest_failure_resolution_failed",
				claim,
				itemCount,
				mentioninbox.SendResultRetryable,
			)
			webhookinbox.ReportProcessingFailure(ctx)

			return false
		}

		s.observeMentionDigestFailure(event, claim, itemCount, mentioninbox.SendResultPermanent)

		// The optional digest is now terminally resolved. Continue the original
		// user message pipeline so a malformed claim cannot block later commands.
		return true
	}

	s.observeMentionDigestFailure(event, claim, itemCount, mentioninbox.SendResultRetryable)
	webhookinbox.ReportProcessingFailure(ctx)

	return false
}

func (s *Service) observeMentionDigestFailure(
	event string,
	claim mentioninbox.Claim,
	itemCount int,
	result string,
) {
	if s.mentionInboxMetrics != nil {
		s.mentionInboxMetrics.ObserveMentionDigestSend(result)
	}
	if s.logger != nil {
		s.logger.Warn(
			event,
			slog.String("claim", mentioninbox.ShortClaimID(claim.ID)),
			slog.Int("item_count", itemCount),
			slog.String("result", result),
		)
	}
}
