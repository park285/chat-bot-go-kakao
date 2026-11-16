package mentioninbox

import (
	"context"
	"errors"
	"fmt"
	"maps"
	"slices"
	"strings"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/park285/iris-client-go/v5/webhook"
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

// RecordAdmission은 호출자의 웹훅 수락 트랜잭션에서 멘션 수집·복귀 상태를 갱신한다.
// 반환한 훅은 해당 트랜잭션을 커밋한 뒤에만 호출해야 한다.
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

// 서버는 큐에 넣은 순서대로 실행하므로 advisory lock이 수집·복귀 문장보다 먼저 잡히고, 한 문장이 실패하면 뒤 문장은 실행되지 않는다.
// 모든 결과를 순서대로 읽고 batch를 닫은 뒤에만 tx를 다시 쓸 수 있다.
func (recorder *AdmissionRecorder) runAdmissionStatements(
	ctx context.Context,
	tx pgx.Tx,
	input normalizedAdmission,
	admittedAt time.Time,
	returnEligible bool,
	observation *admissionObservation,
) (returned returnWindow, err error) {
	lockKeys := recorder.admissionLockKeys(input, returnEligible)
	captureTargets := recorder.captureTargets(input, observation)
	cutoff := admittedAt.Add(-recorder.policy.recentWindow)

	batch := &pgx.Batch{}

	for _, lockKey := range lockKeys {
		batch.Queue(advisoryLockSQL, lockKey)
	}

	for _, targetUserID := range captureTargets {
		batch.Queue(
			captureItemSQL,
			input.roomID,
			targetUserID,
			input.sourceMessage,
			input.sourceThreadScope,
			input.sourceThreadID,
			input.senderUserID,
			input.senderName,
			admittedAt,
		)
	}

	if returnEligible {
		batch.Queue(ignoreExpiredSQL, input.roomID, input.senderUserID, admittedAt.Add(-recorder.policy.retention), admittedAt)
		batch.Queue(ignoreRecentSQL, input.roomID, input.senderUserID, cutoff, admittedAt)
		batch.Queue(selectDueUnlessActiveSQL, input.roomID, input.senderUserID, cutoff, recorder.policy.claimLimit)
	}

	if batch.Len() == 0 {
		return returnWindow{}, nil
	}

	results := tx.SendBatch(ctx, batch)

	defer func() {
		if closeErr := results.Close(); closeErr != nil && err == nil {
			err = fmt.Errorf("close mention inbox admission batch: %w", closeErr)
		}
	}()

	if err := readCaptureResults(results, len(lockKeys), len(captureTargets), observation); err != nil {
		return returnWindow{}, err
	}

	if !returnEligible {
		return returnWindow{}, nil
	}

	return readReturnWindow(results, cutoff)
}

func readCaptureResults(results pgx.BatchResults, lockCount, captureCount int, observation *admissionObservation) error {
	for range lockCount {
		if _, err := results.Exec(); err != nil {
			return fmt.Errorf("lock mention inbox admission scopes: lock mention inbox admission scope: %w", err)
		}
	}

	for range captureCount {
		commandTag, err := results.Exec()
		if err != nil {
			return fmt.Errorf("capture mention inbox admission: capture mention inbox item: %w", err)
		}

		if commandTag.RowsAffected() == 1 {
			observation.stored++
		} else {
			observation.duplicate++
		}
	}

	return nil
}

func readReturnWindow(results pgx.BatchResults, cutoff time.Time) (returnWindow, error) {
	expiredTag, err := results.Exec()
	if err != nil {
		return returnWindow{}, fmt.Errorf("resolve mention inbox return: resolve mention inbox return window: expire pending items: %w", err)
	}

	recentTag, err := results.Exec()
	if err != nil {
		return returnWindow{}, fmt.Errorf("resolve mention inbox return: resolve mention inbox return window: ignore recent items: %w", err)
	}

	returned := returnWindow{
		cutoff:  cutoff,
		expired: int(expiredTag.RowsAffected()),
		recent:  int(recentTag.RowsAffected()),
	}

	if err := results.QueryRow().Scan(&returned.activeClaim, &returned.dueItemIDs); err != nil {
		return returnWindow{}, fmt.Errorf("resolve mention inbox return: select due mention inbox items: %w", err)
	}

	return returned, nil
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

func (recorder *AdmissionRecorder) admissionLockKeys(input normalizedAdmission, returnEligible bool) []string {
	targets := make(map[string]struct{}, len(input.mentions)+1)
	for _, target := range input.mentions {
		targetUserID := strings.TrimSpace(target.UserID)
		if targetUserID == "" || targetUserID == input.senderUserID || !recorder.policy.access.Allows(input.roomID, targetUserID) || recorder.policy.bannedUser(targetUserID) {
			continue
		}

		targets[targetUserID] = struct{}{}
	}

	if returnEligible {
		targets[input.senderUserID] = struct{}{}
	}

	lockKeys := make([]string, 0, len(targets))
	for _, targetUserID := range slices.Sorted(maps.Keys(targets)) {
		lockKeys = append(lockKeys, input.roomID+"\x1f"+targetUserID)
	}

	return lockKeys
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
