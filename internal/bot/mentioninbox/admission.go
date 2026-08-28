package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"slices"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/iris-client-go/v2/webhook"
)

type AdmissionRecorder struct {
	policy  normalizedPolicy
	metrics AdmissionMetrics
}

type admissionObservation struct {
	stored           int
	duplicate        int
	skipped          int
	recent           int
	expired          int
	policyRoomBlocks int
	policyUserBlocks int
	claimResult      string
}

func NewAdmissionRecorder(policy Policy, metrics AdmissionMetrics) *AdmissionRecorder {
	return &AdmissionRecorder{
		policy:  policy.normalized(),
		metrics: normalizeAdmissionMetrics(metrics),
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
	if recorder == nil || !recorder.policy.access.enabled {
		return noopAdmissionCommit, nil
	}

	if tx == nil {
		return nil, errors.New("mention inbox admission transaction is nil")
	}

	input := normalizeAdmission(message)
	observation := admissionObservation{}

	if recorder.skipAdmission(input, &observation) {
		observation.skipped = 1

		return observation.commitHook(recorder.metrics), nil
	}

	if err := recorder.lockAdmissionScopes(ctx, tx, input); err != nil {
		return nil, fmt.Errorf("lock mention inbox admission scopes: %w", err)
	}

	if err := recorder.captureMentions(ctx, tx, input, admittedAt.UTC(), &observation); err != nil {
		return nil, fmt.Errorf("capture mention inbox admission: %w", err)
	}

	if recorder.returnBlockedByPolicy(input) {
		observation.policyUserBlocks++
	}

	if !recorder.returnEligible(input) {
		if observation.stored == 0 && observation.duplicate == 0 {
			observation.skipped++
		}

		return observation.commitHook(recorder.metrics), nil
	}

	if err := recorder.resolveReturn(ctx, tx, input, admittedAt.UTC(), &observation); err != nil {
		return nil, fmt.Errorf("resolve mention inbox return: %w", err)
	}

	return observation.commitHook(recorder.metrics), nil
}

func (recorder *AdmissionRecorder) skipAdmission(input normalizedAdmission, observation *admissionObservation) bool {
	if recorder.policy.access.disabledRoom(input.roomID) {
		observation.policyRoomBlocks++
	}

	return !input.validRoute || input.isMine || input.roomID == "" || observation.policyRoomBlocks > 0 || recorder.policy.bannedRoom(input.roomID) ||
		input.senderUserID == "" || recorder.policy.bannedUser(input.senderUserID) || !input.validMessageID
}

func (recorder *AdmissionRecorder) returnBlockedByPolicy(input normalizedAdmission) bool {
	return recorder.policy.access.BlockedScope(input.roomID, input.senderUserID) == PolicyScopeUser &&
		!recorder.policy.bannedUser(input.senderUserID) && input.validThread &&
		!isSystemProfileEvent(input.typeName, input.eventPayload)
}

func (recorder *AdmissionRecorder) lockAdmissionScopes(ctx context.Context, tx pgx.Tx, input normalizedAdmission) error {
	targets := make(map[string]struct{}, len(input.mentions)+1)
	for _, target := range input.mentions {
		targetUserID := strings.TrimSpace(target.UserID)
		if targetUserID == "" || targetUserID == input.senderUserID || !recorder.policy.access.Allows(input.roomID, targetUserID) || recorder.policy.bannedUser(targetUserID) {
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

	slices.Sort(ordered)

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
		if targetUserID == "" || targetUserID == input.senderUserID || recorder.policy.bannedUser(targetUserID) {
			continue
		}

		if recorder.policy.access.BlockedScope(input.roomID, targetUserID) == PolicyScopeUser {
			observation.policyUserBlocks++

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
			input.sourceThreadScope,
			input.sourceThreadID,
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
	return recorder.policy.access.Allows(input.roomID, input.senderUserID) &&
		!recorder.policy.bannedUser(input.senderUserID) &&
		input.validThread &&
		!isSystemProfileEvent(input.typeName, input.eventPayload)
}

func (observation admissionObservation) commitHook(metrics AdmissionMetrics) func() {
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

		if observation.policyRoomBlocks > 0 {
			metrics.ObserveMentionInboxPolicyBlock(PolicyPhaseAdmission, PolicyScopeRoom, observation.policyRoomBlocks)
		}

		if observation.policyUserBlocks > 0 {
			metrics.ObserveMentionInboxPolicyBlock(PolicyPhaseAdmission, PolicyScopeUser, observation.policyUserBlocks)
		}
	}
}

func noopAdmissionCommit() {}
