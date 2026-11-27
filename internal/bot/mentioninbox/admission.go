package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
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

func NewAdmissionRecorder(policy Policy, metrics AdmissionMetrics) (*AdmissionRecorder, error) {
	if policy.Retention <= 0 {
		return nil, fmt.Errorf("mention inbox retention must be > 0, got %s", policy.Retention)
	}

	return &AdmissionRecorder{
		policy:  policy.normalized(),
		metrics: normalizeAdmissionMetrics(metrics),
	}, nil
}

func (recorder *AdmissionRecorder) RecordAdmission(
	ctx context.Context,
	tx *statedb.Tx,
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

	admittedAt = admittedAt.UTC()

	returnEligible := recorder.returnEligible(input)

	returned, err := recorder.runAdmissionStatements(ctx, tx, input, admittedAt, returnEligible, &observation)
	if err != nil {
		return nil, err
	}

	if recorder.returnBlockedByPolicy(input) {
		observation.policyUserBlocks++
	}

	if !returnEligible {
		if observation.stored == 0 && observation.duplicate == 0 {
			observation.skipped++
		}

		return observation.commitHook(recorder.metrics), nil
	}

	if err := resolveReturn(ctx, tx, input, admittedAt, returned, &observation); err != nil {
		return nil, fmt.Errorf("resolve mention inbox return: %w", err)
	}

	return observation.commitHook(recorder.metrics), nil
}

func (recorder *AdmissionRecorder) runAdmissionStatements(
	ctx context.Context,
	tx *statedb.Tx,
	input normalizedAdmission,
	admittedAt time.Time,
	returnEligible bool,
	observation *admissionObservation,
) (returnWindow, error) {
	for _, targetUserID := range recorder.captureTargets(input, observation) {
		result, err := tx.ExecContext(ctx,
			captureItemSQL,
			input.roomID,
			targetUserID,
			input.sourceMessage,
			input.sourceThreadScope,
			input.sourceThreadID,
			input.senderUserID,
			input.senderName,
			admittedAt.UnixMilli(),
			tx.NowMS(),
		)
		if err != nil {
			return returnWindow{}, fmt.Errorf("capture mention inbox admission: capture mention inbox item: %w", err)
		}

		stored, err := result.RowsAffected()
		if err != nil {
			return returnWindow{}, fmt.Errorf("capture mention inbox admission: count captured item: %w", err)
		}

		if stored == 1 {
			observation.stored++
		} else {
			observation.duplicate++
		}
	}

	if !returnEligible {
		return returnWindow{}, nil
	}

	return recorder.readReturnWindow(ctx, tx, input, admittedAt)
}

func (recorder *AdmissionRecorder) readReturnWindow(ctx context.Context, tx *statedb.Tx, input normalizedAdmission, admittedAt time.Time) (returnWindow, error) {
	returned := returnWindow{cutoff: admittedAt.Add(-recorder.policy.recentWindow)}

	expired, err := execCount(ctx, tx, ignoreExpiredSQL, input.roomID, input.senderUserID, admittedAt.Add(-recorder.policy.retention).UnixMilli(), admittedAt.UnixMilli())
	if err != nil {
		return returnWindow{}, fmt.Errorf("resolve mention inbox return: resolve mention inbox return window: expire pending items: %w", err)
	}

	recent, err := execCount(ctx, tx, ignoreRecentSQL, input.roomID, input.senderUserID, returned.cutoff.UnixMilli(), admittedAt.UnixMilli())
	if err != nil {
		return returnWindow{}, fmt.Errorf("resolve mention inbox return: resolve mention inbox return window: ignore recent items: %w", err)
	}

	returned.expired, returned.recent = int(expired), int(recent)

	if err = tx.QueryRowContext(ctx, hasActiveClaimSQL, input.roomID, input.senderUserID).Scan(&returned.activeClaim); err != nil {
		return returnWindow{}, fmt.Errorf("resolve mention inbox return: read active mention digest claim: %w", err)
	}

	if returned.activeClaim {
		return returned, nil
	}

	returned.dueItemIDs, err = selectDueItemIDs(ctx, tx, input, returned.cutoff, recorder.policy.claimLimit)
	if err != nil {
		return returnWindow{}, fmt.Errorf("resolve mention inbox return: select due mention inbox items: %w", err)
	}

	return returned, nil
}

func selectDueItemIDs(ctx context.Context, tx *statedb.Tx, input normalizedAdmission, cutoff time.Time, limit int) ([]int64, error) {
	rows, err := tx.QueryContext(ctx, selectDueSQL, input.roomID, input.senderUserID, cutoff.UnixMilli(), limit)
	if err != nil {
		return nil, fmt.Errorf("query: %w", err)
	}
	defer rows.Close()

	var ids []int64

	for rows.Next() {
		var id int64

		if err := rows.Scan(&id); err != nil {
			return nil, fmt.Errorf("scan: %w", err)
		}

		ids = append(ids, id)
	}

	if err := rows.Err(); err != nil {
		return nil, fmt.Errorf("iterate: %w", err)
	}

	return ids, nil
}

func execCount(ctx context.Context, tx *statedb.Tx, statement string, args ...any) (int64, error) {
	result, err := tx.ExecContext(ctx, statement, args...)
	if err != nil {
		return 0, fmt.Errorf("exec: %w", err)
	}

	affected, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("count affected rows: %w", err)
	}

	return affected, nil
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

func (recorder *AdmissionRecorder) captureTargets(input normalizedAdmission, observation *admissionObservation) []string {
	seen := make(map[string]struct{}, len(input.mentions))
	targets := make([]string, 0, len(input.mentions))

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
		targets = append(targets, targetUserID)
	}

	return targets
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
