package delivery

import (
	"errors"
	"fmt"
	"strings"
	"unicode/utf8"

	"github.com/park285/iris-client-go/v2/iris"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func (delivery *Controller) returnIdentity(
	msg *types.IncomingMessage,
	meta *types.MessageContext,
) (string, string, bool) {
	if delivery == nil || delivery.Deps.Repository == nil || msg == nil || msg.IsMine {
		return "", "", false
	}

	if strings.TrimSpace(msg.Type) == string(iris.EventTypeMemberNicknameUpdated) {
		return "", "", false
	}

	if meta == nil {
		meta = &types.MessageContext{RoomID: strings.TrimSpace(msg.RoomID), UserID: strings.TrimSpace(msg.UserID)}
	}

	if meta == nil || !validMentionInboxReturnTarget(msg) {
		return "", "", false
	}

	roomID, roomOK := mentioninbox.CanonicalPositiveID(meta.RoomID)
	userID := strings.TrimSpace(meta.UserID)

	if !roomOK || userID == "" || delivery.blocked(roomID, userID) {
		return "", "", false
	}

	return roomID, userID, true
}

func validateMentionDigestClaimEnvelope(claim mentioninbox.Claim, roomID, targetUserID string) error {
	canonicalRoomID, canonicalReturnID, claimTargetUserID, routeErr := canonicalClaimRoute(claim, roomID, targetUserID)
	if routeErr != nil {
		return fmt.Errorf("validate mention digest claim route: %w", routeErr)
	}

	if claim.ReturnedAt.IsZero() || claim.RemainingCount < 0 || claim.Attempts < 0 {
		return errors.New("mention digest claim metadata is invalid")
	}

	if claim.ID != mentioninbox.ClaimID(canonicalRoomID, claimTargetUserID, canonicalReturnID) {
		return errors.New("mention digest claim identity mismatch")
	}

	if !validMentionDigestClaimState(claim.State) {
		return fmt.Errorf("mention digest claim state %q is invalid", claim.State)
	}

	return nil
}

func canonicalClaimRoute(claim mentioninbox.Claim, roomID, targetUserID string) (string, string, string, error) {
	canonicalRoomID, roomOK := mentioninbox.CanonicalPositiveID(claim.RoomID)
	if !roomOK || canonicalRoomID != roomID {
		return "", "", "", errors.New("mention digest claim room mismatch")
	}

	claimTargetUserID := strings.TrimSpace(claim.TargetUserID)
	if claimTargetUserID == "" || claimTargetUserID != strings.TrimSpace(targetUserID) {
		return "", "", "", errors.New("mention digest claim target mismatch")
	}

	canonicalReturnID, returnOK := mentioninbox.CanonicalPositiveID(claim.ReturnMessageID)
	canonicalThreadID, threadOK := mentioninbox.CanonicalPositiveID(claim.ReplyThreadID)

	if !returnOK || canonicalReturnID != claim.ReturnMessageID ||
		!threadOK || canonicalThreadID != claim.ReplyThreadID || claim.ReplyThreadScope != 2 {
		return "", "", "", errors.New("mention digest claim reply target is invalid")
	}

	return canonicalRoomID, canonicalReturnID, claimTargetUserID, nil
}

func validMentionDigestClaimState(state string) bool {
	switch state {
	case mentioninbox.ClaimStatePreparing,
		mentioninbox.ClaimStateReady,
		mentioninbox.ClaimStateDelivered,
		mentioninbox.ClaimStateFailed:
		return true
	default:
		return false
	}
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
	for index := range items {
		item := &items[index]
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

func validMentionInboxReturnTarget(msg *types.IncomingMessage) bool {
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
