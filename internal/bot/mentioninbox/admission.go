package mentioninbox

import (
	"context"
	"encoding/json"
	"errors"
	"fmt"
	"sort"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/memberidentity"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentions"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type AdmissionRecorder struct {
	policy  normalizedPolicy
	metrics Metrics
}

type admissionObservation struct {
	stored      int
	duplicate   int
	skipped     int
	recent      int
	expired     int
	claimResult string
}

type normalizedAdmission struct {
	roomID         string
	sourceMessage  string
	senderUserID   string
	senderName     string
	replyThreadID  string
	typeName       string
	attachment     string
	mentions       []bottypes.IncomingMentionTarget
	eventPayload   json.RawMessage
	isMine         bool
	validMessageID bool
	validThread    bool
}

func NewAdmissionRecorder(policy Policy, metrics Metrics) *AdmissionRecorder {
	return &AdmissionRecorder{
		policy:  policy.normalized(),
		metrics: normalizeMetrics(metrics),
	}
}

// RecordAdmission applies all mention capture and return transitions through the caller's
// webhook admission transaction. The returned hook must be invoked only after that transaction commits.
func (recorder *AdmissionRecorder) RecordAdmission(
	ctx context.Context,
	tx pgx.Tx,
	message *webhook.Message,
	admittedAt time.Time,
) (func(), error) {
	if recorder == nil || !recorder.policy.enabled {
		return nil, nil
	}
	if tx == nil {
		return nil, errors.New("mention inbox admission transaction is nil")
	}

	input := normalizeAdmission(message)
	observation := admissionObservation{}

	if input.isMine || input.roomID == "" || recorder.policy.bannedRoom(input.roomID) ||
		input.senderUserID == "" || recorder.policy.bannedUser(input.senderUserID) || !input.validMessageID {
		observation.skipped = 1

		return observation.commitHook(recorder.metrics), nil
	}

	if err := recorder.lockAdmissionScopes(ctx, tx, input); err != nil {
		return nil, err
	}

	if err := recorder.captureMentions(ctx, tx, input, admittedAt.UTC(), &observation); err != nil {
		return nil, err
	}

	if !recorder.returnEligible(input) {
		if observation.stored == 0 && observation.duplicate == 0 {
			observation.skipped++
		}

		return observation.commitHook(recorder.metrics), nil
	}

	if err := recorder.resolveReturn(ctx, tx, input, admittedAt.UTC(), &observation); err != nil {
		return nil, err
	}

	return observation.commitHook(recorder.metrics), nil
}

func (recorder *AdmissionRecorder) lockAdmissionScopes(ctx context.Context, tx pgx.Tx, input normalizedAdmission) error {
	targets := make(map[string]struct{}, len(input.mentions)+1)
	for _, target := range input.mentions {
		targetUserID := strings.TrimSpace(target.UserID)
		if targetUserID == "" || targetUserID == input.senderUserID || !recorder.policy.target(targetUserID) || recorder.policy.bannedUser(targetUserID) {
			continue
		}
		targets[targetUserID] = struct{}{}
	}
	if recorder.returnEligible(input) {
		targets[input.senderUserID] = struct{}{}
	}
	if len(targets) == 0 {
		return nil
	}

	ordered := make([]string, 0, len(targets))
	for targetUserID := range targets {
		ordered = append(ordered, targetUserID)
	}
	sort.Strings(ordered)

	for _, targetUserID := range ordered {
		lockKey := input.roomID + "\x1f" + targetUserID
		if _, err := tx.Exec(ctx, queryAdvisoryLock, lockKey); err != nil {
			return fmt.Errorf("lock mention inbox admission scope: %w", err)
		}
	}

	return nil
}

func (recorder *AdmissionRecorder) captureMentions(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	admittedAt time.Time,
	observation *admissionObservation,
) error {
	seen := make(map[string]struct{}, len(input.mentions))

	for _, target := range input.mentions {
		targetUserID := strings.TrimSpace(target.UserID)
		if targetUserID == "" || targetUserID == input.senderUserID || !recorder.policy.target(targetUserID) || recorder.policy.bannedUser(targetUserID) {
			continue
		}
		if _, duplicate := seen[targetUserID]; duplicate {
			continue
		}
		seen[targetUserID] = struct{}{}

		commandTag, err := tx.Exec(
			ctx,
			queryCaptureItem,
			input.roomID,
			targetUserID,
			input.sourceMessage,
			input.senderUserID,
			input.senderName,
			admittedAt,
		)
		if err != nil {
			return fmt.Errorf("capture mention inbox item: %w", err)
		}

		if commandTag.RowsAffected() == 1 {
			observation.stored++
		} else {
			observation.duplicate++
		}
	}

	return nil
}

func (recorder *AdmissionRecorder) returnEligible(input normalizedAdmission) bool {
	return recorder.policy.target(input.senderUserID) &&
		!recorder.policy.bannedUser(input.senderUserID) &&
		input.validThread &&
		!isSystemProfileEvent(input.typeName, input.eventPayload)
}

func (recorder *AdmissionRecorder) resolveReturn(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	returnedAt time.Time,
	observation *admissionObservation,
) error {
	expiredBefore := returnedAt.Add(-recorder.policy.retention)
	expiredTag, err := tx.Exec(
		ctx,
		queryIgnoreExpired,
		input.roomID,
		input.senderUserID,
		expiredBefore,
		returnedAt,
	)
	if err != nil {
		return fmt.Errorf("expire mention inbox items on return: %w", err)
	}
	observation.expired += int(expiredTag.RowsAffected())

	cutoff := returnedAt.Add(-recorder.policy.recentWindow)
	recentTag, err := tx.Exec(
		ctx,
		queryIgnoreRecent,
		input.roomID,
		input.senderUserID,
		cutoff,
		returnedAt,
	)
	if err != nil {
		return fmt.Errorf("ignore recent mention inbox items on return: %w", err)
	}
	observation.recent += int(recentTag.RowsAffected())

	var activeClaimID string
	err = tx.QueryRow(ctx, queryLoadActiveClaimID, input.roomID, input.senderUserID).Scan(&activeClaimID)
	switch {
	case err == nil:
		observation.claimResult = ClaimResultActiveExists

		return nil
	case !errors.Is(err, pgx.ErrNoRows):
		return fmt.Errorf("load active mention digest claim: %w", err)
	}

	rows, err := tx.Query(ctx, querySelectDueItemIDs, input.roomID, input.senderUserID, cutoff, recorder.policy.claimLimit)
	if err != nil {
		return fmt.Errorf("select due mention inbox items: %w", err)
	}

	itemIDs := make([]int64, 0, recorder.policy.claimLimit)
	for rows.Next() {
		var itemID int64
		if scanErr := rows.Scan(&itemID); scanErr != nil {
			rows.Close()

			return fmt.Errorf("scan due mention inbox item: %w", scanErr)
		}
		itemIDs = append(itemIDs, itemID)
	}
	if rowsErr := rows.Err(); rowsErr != nil {
		rows.Close()

		return fmt.Errorf("iterate due mention inbox items: %w", rowsErr)
	}
	rows.Close()

	if len(itemIDs) == 0 {
		observation.claimResult = ClaimResultEmpty

		return nil
	}

	// Count after the selected rows are locked. A concurrent bounded pruner can no
	// longer remove those rows, so remaining_count reflects the same claim snapshot.
	var dueCount int
	if err := tx.QueryRow(ctx, queryCountDue, input.roomID, input.senderUserID, cutoff).Scan(&dueCount); err != nil {
		return fmt.Errorf("count due mention inbox items: %w", err)
	}

	remainingCount := dueCount - len(itemIDs)
	if remainingCount < 0 {
		remainingCount = 0
	}

	claimID := ClaimID(input.roomID, input.senderUserID, input.sourceMessage)
	if _, err := tx.Exec(
		ctx,
		queryInsertClaim,
		claimID,
		input.roomID,
		input.senderUserID,
		input.sourceMessage,
		input.replyThreadID,
		2,
		returnedAt,
		remainingCount,
	); err != nil {
		return fmt.Errorf("create mention digest claim: %w", err)
	}

	claimedTag, err := tx.Exec(ctx, queryClaimItems, claimID, itemIDs, returnedAt)
	if err != nil {
		return fmt.Errorf("claim mention inbox items: %w", err)
	}
	if claimedTag.RowsAffected() != int64(len(itemIDs)) {
		return fmt.Errorf("claim mention inbox items: updated %d of %d rows", claimedTag.RowsAffected(), len(itemIDs))
	}

	observation.claimResult = ClaimResultCreated

	return nil
}

func normalizeAdmission(message *webhook.Message) normalizedAdmission {
	if message == nil || message.JSON == nil {
		return normalizedAdmission{}
	}

	payload := message.JSON
	input := normalizedAdmission{
		senderUserID: strings.TrimSpace(payload.UserID),
		typeName:     strings.TrimSpace(payload.Type),
		attachment:   payload.Attachment,
		eventPayload: append(json.RawMessage(nil), payload.EventPayload...),
	}

	if payload.IsMine != nil {
		input.isMine = *payload.IsMine
	}
	if message.Sender != nil {
		input.senderName = sanitizeDisplayName(*message.Sender)
	}

	roomID := strings.TrimSpace(payload.ChatID)
	if roomID == "" {
		roomID = strings.TrimSpace(message.Room)
	}
	input.roomID, _ = CanonicalPositiveID(roomID)
	input.sourceMessage, input.validMessageID = CanonicalPositiveID(payload.ChatLogID)
	input.replyThreadID, input.validThread = replyThreadTarget(payload.ThreadID, input.sourceMessage, input.validMessageID)
	input.mentions = normalizedWebhookMentions(payload.Mentions, payload.Attachment)

	return input
}

func normalizedWebhookMentions(webhookMentions []webhook.WebhookMention, attachment string) []bottypes.IncomingMentionTarget {
	targets := make([]bottypes.IncomingMentionTarget, 0, len(webhookMentions))
	for _, target := range webhookMentions {
		targets = append(targets, bottypes.IncomingMentionTarget{
			UserID:   target.UserID,
			Nickname: target.Nickname,
			At:       append([]int(nil), target.At...),
			Len:      target.Len,
		})
	}

	targets = mentions.NormalizedTargets(targets)
	if len(targets) == 0 {
		targets = mentions.TargetsFromAttachment(attachment)
	}

	return mentions.NormalizedTargets(targets)
}

func replyThreadTarget(observedThreadID *string, sourceMessageID string, validSourceMessageID bool) (string, bool) {
	if observedThreadID != nil && strings.TrimSpace(*observedThreadID) != "" {
		return CanonicalPositiveID(*observedThreadID)
	}
	if !validSourceMessageID {
		return "", false
	}

	return sourceMessageID, true
}

func isSystemProfileEvent(typeName string, eventPayload json.RawMessage) bool {
	if strings.TrimSpace(typeName) == string(memberidentity.MemberNicknameUpdatedEventType) {
		return true
	}
	if len(eventPayload) == 0 {
		return false
	}

	var payload struct {
		Type string `json:"type"`
	}
	if err := json.Unmarshal(eventPayload, &payload); err != nil {
		return false
	}

	return strings.TrimSpace(payload.Type) == string(memberidentity.MemberNicknameUpdatedEventType)
}

func (observation admissionObservation) commitHook(metrics Metrics) func() {
	return func() {
		if observation.stored > 0 {
			metrics.ObserveMentionInboxRecord(RecordResultStored, observation.stored)
		}
		if observation.duplicate > 0 {
			metrics.ObserveMentionInboxRecord(RecordResultDuplicate, observation.duplicate)
		}
		if observation.skipped > 0 {
			metrics.ObserveMentionInboxRecord(RecordResultSkipped, observation.skipped)
		}
		if observation.recent > 0 {
			metrics.ObserveMentionInboxResolve(ResolutionRecentReturn, observation.recent)
		}
		if observation.expired > 0 {
			metrics.ObserveMentionInboxResolve(ResolutionExpired, observation.expired)
		}
		if observation.claimResult != "" {
			metrics.ObserveMentionDigestClaim(observation.claimResult)
		}
	}
}
