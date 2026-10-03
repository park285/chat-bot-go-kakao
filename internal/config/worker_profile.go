package config

import (
	"errors"
	"fmt"
	"slices"
	"strings"
	"time"

	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

// commandWorkerID는 명령 작업 pool의 worker profile ID다.
const commandWorkerID = "command"

type webhookInboxSettings struct {
	PrefetchCapacity    int64 `json:"prefetch_capacity"`
	CleanupTimeoutMS    int64 `json:"cleanup_timeout_ms"`
	FinalizeConcurrency int   `json:"finalize_concurrency"`
	FinalizeCapacity    int   `json:"finalize_capacity"`
	PollIntervalMS      int64 `json:"poll_interval_ms"`
	ClaimBatchSize      int64 `json:"claim_batch_size"`
	ProcessingLeaseMS   int64 `json:"processing_lease_ms"`
	RetryBaseDelayMS    int64 `json:"retry_base_delay_ms"`
	MaxAttempts         int   `json:"max_attempts"`
	TerminalRetentionMS int64 `json:"terminal_retention_ms"`
	PruneIntervalMS     int64 `json:"prune_interval_ms"`
	PruneBatchSize      int   `json:"prune_batch_size"`
	PruneMaxBatches     int   `json:"prune_max_batches"`
	AdmitTimeoutMS      int64 `json:"admit_timeout_ms"`
	DedupTTLMS          int64 `json:"dedup_ttl_ms"`
	DedupTimeoutMS      int64 `json:"dedup_timeout_ms"`
	MaxBodyBytes        int64 `json:"max_body_bytes"`
	ShutdownTimeoutMS   int64 `json:"shutdown_timeout_ms"`
}

type commandSettings struct {
	AskTimeoutMS        int64 `json:"ask_timeout_ms"`
	ImageTimeoutMS      int64 `json:"image_timeout_ms"`
	StockTimeoutMS      int64 `json:"stock_timeout_ms"`
	CleanupTimeoutMS    int64 `json:"cleanup_timeout_ms"`
	FinalizeConcurrency int   `json:"finalize_concurrency"`
	FinalizeCapacity    int   `json:"finalize_capacity"`
}

type drawSettings struct {
	CleanupTimeoutMS    int64  `json:"cleanup_timeout_ms"`
	PrimaryTimeoutMS    *int64 `json:"primary_timeout_ms"`
	CleanupReserveMS    int64  `json:"cleanup_reserve_ms"`
	FinalizeConcurrency int    `json:"finalize_concurrency"`
	FinalizeCapacity    int    `json:"finalize_capacity"`
}

type poolSettings struct {
	CleanupTimeoutMS    int64 `json:"cleanup_timeout_ms"`
	FinalizeConcurrency int   `json:"finalize_concurrency"`
	FinalizeCapacity    int   `json:"finalize_capacity"`
}

// BotWorkerProfile은 strict common profile과 service-owned settings를 묶는다.
type BotWorkerProfile struct {
	Loaded       workercontract.LoadedProfile
	WebhookInbox webhookInboxSettings
	Command      commandSettings
	Draw         drawSettings
	Summary      poolSettings
	Compaction   poolSettings
}

func loadBotWorkerProfile() (*BotWorkerProfile, error) {
	loaded, err := workercontract.LoadProfileFromEnv("chatbotgo", "bot")
	if err != nil {
		return nil, fmt.Errorf("load stack worker profile: %w", err)
	}

	if err := rejectRetiredWorkerProfileSettings(loaded); err != nil {
		return nil, fmt.Errorf("load stack worker profile: %w", err)
	}

	profile := &BotWorkerProfile{Loaded: loaded}
	decoders := []struct {
		workerID    string
		destination any
	}{
		{"webhook_inbox", &profile.WebhookInbox},
		{commandWorkerID, &profile.Command},
		{"draw", &profile.Draw},
		{"summary", &profile.Summary},
		{"compaction", &profile.Compaction},
	}

	for _, decoder := range decoders {
		if err := workercontract.DecodeWorkerSettings(loaded, decoder.workerID, decoder.destination); err != nil {
			return nil, fmt.Errorf("load stack worker profile: %w", err)
		}
	}

	if err := validateBotWorkerProfile(profile); err != nil {
		return nil, fmt.Errorf("validate loaded worker profile: %w", err)
	}

	return profile, nil
}

func validateBotWorkerProfile(profile *BotWorkerProfile) error {
	if profile == nil {
		return errors.New("worker profile is nil")
	}

	workers := profile.Loaded.Profile.Workers
	problems := validateWorkerShapes(workers)

	problems = append(problems, validateProfileValueBounds(profile)...)
	problems = append(problems, validateStockCommandTimeout(profile.Command.StockTimeoutMS)...)

	if len(problems) == 0 {
		problems = append(problems, validateWebhookRelationships(profile, workers)...)
	}

	if len(problems) > 0 {
		slices.Sort(problems)

		return fmt.Errorf("validate ChatBotGo worker profile: %s", strings.Join(problems, "; "))
	}

	return nil
}

func validateWorkerShapes(workers map[string]workercontract.WorkerProfile) []string {
	fixedBounded := workercontract.WorkerShape{
		AttemptTimeout: workercontract.DurationModeFixed,
		Capacity:       workercontract.CapacityModeBounded,
		MaxAge:         workercontract.DurationModeFixed,
	}

	return workercontract.ShapeProblems(workers, map[string]workercontract.WorkerShape{
		"webhook_inbox": {
			AttemptTimeout: workercontract.DurationModeFixed,
			Capacity:       workercontract.CapacityModeUnbounded,
			MaxAge:         workercontract.DurationModeFixed,
		},
		commandWorkerID: {
			AttemptTimeout: workercontract.DurationModePerJob,
			Capacity:       workercontract.CapacityModeBounded,
			MaxAge:         workercontract.DurationModeFixed,
		},
		"draw":       fixedBounded,
		"summary":    fixedBounded,
		"compaction": fixedBounded,
	})
}

func validateProfileValueBounds(profile *BotWorkerProfile) []string {
	problems := validatePositiveDurations(profile)

	if profile.WebhookInbox.TerminalRetentionMS < 1 || profile.WebhookInbox.TerminalRetentionMS > int64((30*24*time.Hour)/time.Millisecond) {
		problems = append(problems, "webhook_inbox.terminal_retention_ms must be in 1..2592000000")
	}

	positiveInts := map[string]int64{
		"webhook_inbox.prefetch_capacity": profile.WebhookInbox.PrefetchCapacity,
		"webhook_inbox.claim_batch_size":  profile.WebhookInbox.ClaimBatchSize,
		"webhook_inbox.max_attempts":      int64(profile.WebhookInbox.MaxAttempts),
		"webhook_inbox.prune_batch_size":  int64(profile.WebhookInbox.PruneBatchSize),
		"webhook_inbox.prune_max_batches": int64(profile.WebhookInbox.PruneMaxBatches),
		"webhook_inbox.max_body_bytes":    profile.WebhookInbox.MaxBodyBytes,
	}
	for field, value := range positiveInts {
		if value < 1 {
			problems = append(problems, field+" must be positive")
		}
	}

	if profile.Draw.CleanupTimeoutMS < workerbudget.QuotaReleaseTimeout.Milliseconds() {
		problems = append(problems, "draw.cleanup_timeout_ms must cover the quota release timeout")
	}

	if profile.Draw.PrimaryTimeoutMS == nil || *profile.Draw.PrimaryTimeoutMS < 0 {
		problems = append(problems, "draw.primary_timeout_ms must be present and non-negative")
	}

	for field, settings := range map[string]poolSettings{
		"webhook_inbox": {CleanupTimeoutMS: profile.WebhookInbox.CleanupTimeoutMS, FinalizeConcurrency: profile.WebhookInbox.FinalizeConcurrency, FinalizeCapacity: profile.WebhookInbox.FinalizeCapacity},
		commandWorkerID: {CleanupTimeoutMS: profile.Command.CleanupTimeoutMS, FinalizeConcurrency: profile.Command.FinalizeConcurrency, FinalizeCapacity: profile.Command.FinalizeCapacity},
		"draw":          {CleanupTimeoutMS: profile.Draw.CleanupTimeoutMS, FinalizeConcurrency: profile.Draw.FinalizeConcurrency, FinalizeCapacity: profile.Draw.FinalizeCapacity},
		"summary":       profile.Summary,
		"compaction":    profile.Compaction,
	} {
		if settings.FinalizeConcurrency < 1 || settings.FinalizeCapacity < settings.FinalizeConcurrency {
			problems = append(problems, field+" finalizer bounds are invalid")
		}
	}

	return problems
}

func validatePositiveDurations(profile *BotWorkerProfile) []string {
	problems := make([]string, 0)
	positiveDurations := map[string]int64{
		"webhook_inbox.cleanup_timeout_ms":  profile.WebhookInbox.CleanupTimeoutMS,
		"webhook_inbox.poll_interval_ms":    profile.WebhookInbox.PollIntervalMS,
		"webhook_inbox.processing_lease_ms": profile.WebhookInbox.ProcessingLeaseMS,
		"webhook_inbox.retry_base_delay_ms": profile.WebhookInbox.RetryBaseDelayMS,
		"webhook_inbox.prune_interval_ms":   profile.WebhookInbox.PruneIntervalMS,
		"webhook_inbox.admit_timeout_ms":    profile.WebhookInbox.AdmitTimeoutMS,
		"webhook_inbox.dedup_ttl_ms":        profile.WebhookInbox.DedupTTLMS,
		"webhook_inbox.dedup_timeout_ms":    profile.WebhookInbox.DedupTimeoutMS,
		"webhook_inbox.shutdown_timeout_ms": profile.WebhookInbox.ShutdownTimeoutMS,
		"command.ask_timeout_ms":            profile.Command.AskTimeoutMS,
		"command.image_timeout_ms":          profile.Command.ImageTimeoutMS,
		"command.stock_timeout_ms":          profile.Command.StockTimeoutMS,
		"command.cleanup_timeout_ms":        profile.Command.CleanupTimeoutMS,
		"draw.cleanup_timeout_ms":           profile.Draw.CleanupTimeoutMS,
		"draw.cleanup_reserve_ms":           profile.Draw.CleanupReserveMS,
		"summary.cleanup_timeout_ms":        profile.Summary.CleanupTimeoutMS,
		"compaction.cleanup_timeout_ms":     profile.Compaction.CleanupTimeoutMS,
	}

	for field, value := range positiveDurations {
		if value < 1 || value > int64((24*time.Hour)/time.Millisecond) {
			problems = append(problems, field+" must be in 1..86400000")
		}
	}

	return problems
}

func validateStockCommandTimeout(timeoutMS int64) []string {
	if timeoutMS < int64((4*time.Minute)/time.Millisecond) {
		return []string{"command.stock_timeout_ms must cover the 240000ms Toss request and rendering budget"}
	}

	return nil
}

func validateWebhookRelationships(profile *BotWorkerProfile, workers map[string]workercontract.WorkerProfile) []string {
	problems := make([]string, 0, 3)

	if profile.WebhookInbox.ClaimBatchSize > int64(workers["webhook_inbox"].Executor.ConfiguredWorkers) ||
		profile.WebhookInbox.PrefetchCapacity < profile.WebhookInbox.ClaimBatchSize {
		problems = append(problems, "webhook_inbox claim/prefetch relationship is invalid")
	}

	if profile.WebhookInbox.DedupTTLMS <= 900_000 {
		problems = append(problems, "webhook_inbox.dedup_ttl_ms must outlive Iris maximum delivery horizon")
	}

	if profile.WebhookInbox.ProcessingLeaseMS <= maximumProcessingEnvelopeMS(profile, workers) {
		problems = append(problems, "webhook_inbox.processing_lease_ms must exceed the longest queue plus attempt plus cleanup envelope")
	}

	return problems
}

// maximumProcessingEnvelopeMS는 inbox 큐·handler 다음에 시작하는 자식 작업과
// 예약된 finalizer의 대기·정산까지 포함한다. 부모 취소는 managed child에 전파되지 않는다.
func maximumProcessingEnvelopeMS(profile *BotWorkerProfile, workers map[string]workercontract.WorkerProfile) int64 {
	inbox := workers["webhook_inbox"]
	inboxRun := fixedDurationMS(inbox.Queue.MaxAge) + fixedDurationMS(inbox.Executor.AttemptTimeout)
	inboxFinalize := finalizerEnvelopeMS(profile.WebhookInbox.CleanupTimeoutMS, profile.WebhookInbox.FinalizeCapacity, profile.WebhookInbox.FinalizeConcurrency)
	command := fixedDurationMS(workers[commandWorkerID].Queue.MaxAge) +
		max(profile.Command.AskTimeoutMS, profile.Command.ImageTimeoutMS, profile.Command.StockTimeoutMS) +
		finalizerEnvelopeMS(profile.Command.CleanupTimeoutMS+profile.WebhookInbox.CleanupTimeoutMS, profile.Command.FinalizeCapacity, profile.Command.FinalizeConcurrency)
	draw := fixedDurationMS(workers["draw"].Queue.MaxAge) + fixedDurationMS(workers["draw"].Executor.AttemptTimeout) +
		finalizerEnvelopeMS(profile.Draw.CleanupTimeoutMS+profile.WebhookInbox.CleanupTimeoutMS, profile.Draw.FinalizeCapacity, profile.Draw.FinalizeConcurrency)
	summary := fixedDurationMS(workers["summary"].Queue.MaxAge) + fixedDurationMS(workers["summary"].Executor.AttemptTimeout) +
		finalizerEnvelopeMS(profile.Summary.CleanupTimeoutMS+profile.WebhookInbox.CleanupTimeoutMS, profile.Summary.FinalizeCapacity, profile.Summary.FinalizeConcurrency)

	// 마지막으로 끝나는 child callback은 inbox DB 정산도 동기 실행한다.
	// 다른 callback의 inbox 정산 대기까지 같은 finalizer 예약 용량으로 계산한다.
	return min(int64((24*time.Hour)/time.Millisecond)+1, inboxRun+max(inboxFinalize, command, draw, summary)+profile.WebhookInbox.CleanupTimeoutMS)
}

func finalizerEnvelopeMS(timeoutMS int64, capacity, concurrency int) int64 {
	if concurrency < 1 || capacity < concurrency || timeoutMS < 1 {
		return 0 // 별도 설정 검증에서 거부한다.
	}

	batches := int64(1 + (capacity-1)/concurrency)

	const rejectedEnvelopeMS = int64((24*time.Hour)/time.Millisecond) + 1

	if batches > rejectedEnvelopeMS/timeoutMS {
		return rejectedEnvelopeMS
	}

	return batches * timeoutMS
}

func fixedDurationMS(policy workercontract.DurationPolicy) int64 {
	if policy.Milliseconds == nil {
		return 0
	}

	return *policy.Milliseconds
}

func applyBotWorkerProfile(cfg *Config, profile *BotWorkerProfile) {
	cfg.WorkerProfile = profile

	workers := profile.Loaded.Profile.Workers
	applyInboxWorkerProfile(cfg, profile, workers["webhook_inbox"])
	applyCommandWorkerProfile(cfg, profile, workers[commandWorkerID])
	applyDrawWorkerProfile(cfg, profile, workers["draw"])
	applySummaryWorkerProfile(cfg, profile, workers["summary"])
	applyCompactionWorkerProfile(cfg, profile, workers["compaction"])

	cfg.WorkerShutdownTimeout = durationMS(profile.WebhookInbox.ShutdownTimeoutMS)
}

func applyInboxWorkerProfile(cfg *Config, profile *BotWorkerProfile, inbox workercontract.WorkerProfile) {
	cfg.WebhookEnqueueTimeout = durationMS(profile.WebhookInbox.AdmitTimeoutMS)
	cfg.WebhookDedupTTL = durationMS(profile.WebhookInbox.DedupTTLMS)
	cfg.WebhookDedupTimeout = durationMS(profile.WebhookInbox.DedupTimeoutMS)
	cfg.WebhookMaxBodyBytes = profile.WebhookInbox.MaxBodyBytes
	cfg.InboxWorkers = inbox.Executor.ConfiguredWorkers
	cfg.InboxQueueSize = int(profile.WebhookInbox.PrefetchCapacity)
	cfg.InboxJobTimeout = durationMS(fixedDurationMS(inbox.Executor.AttemptTimeout))
	cfg.InboxMaxQueueAge = durationMS(fixedDurationMS(inbox.Queue.MaxAge))
	cfg.InboxCleanupTimeout = durationMS(profile.WebhookInbox.CleanupTimeoutMS)
	cfg.InboxFinalizeConcurrency = profile.WebhookInbox.FinalizeConcurrency
	cfg.InboxFinalizeCapacity = profile.WebhookInbox.FinalizeCapacity
	cfg.InboxPollInterval = durationMS(profile.WebhookInbox.PollIntervalMS)
	cfg.InboxClaimBatchSize = int(profile.WebhookInbox.ClaimBatchSize)
	cfg.InboxProcessingLease = durationMS(profile.WebhookInbox.ProcessingLeaseMS)
	cfg.InboxRetryBaseDelay = durationMS(profile.WebhookInbox.RetryBaseDelayMS)
	cfg.InboxMaxAttempts = profile.WebhookInbox.MaxAttempts
	cfg.InboxTerminalRetention = durationMS(profile.WebhookInbox.TerminalRetentionMS)
	cfg.InboxPruneInterval = durationMS(profile.WebhookInbox.PruneIntervalMS)
	cfg.InboxPruneBatchSize = profile.WebhookInbox.PruneBatchSize
	cfg.InboxPruneMaxBatches = profile.WebhookInbox.PruneMaxBatches
}

func applyCommandWorkerProfile(cfg *Config, profile *BotWorkerProfile, command workercontract.WorkerProfile) {
	cfg.CommandWorkers = command.Executor.ConfiguredWorkers
	cfg.CommandQueueSize = int(*command.Queue.Capacity.Items)
	cfg.CommandMaxQueueAge = durationMS(fixedDurationMS(command.Queue.MaxAge))
	cfg.CommandAskJobTimeout = durationMS(profile.Command.AskTimeoutMS)
	cfg.CommandImageJobTimeout = durationMS(profile.Command.ImageTimeoutMS)
	cfg.CommandStockJobTimeout = durationMS(profile.Command.StockTimeoutMS)
	cfg.CommandCleanupTimeout = durationMS(profile.Command.CleanupTimeoutMS)
	cfg.CommandFinalizeConcurrency = profile.Command.FinalizeConcurrency
	cfg.CommandFinalizeCapacity = profile.Command.FinalizeCapacity
}

func applyDrawWorkerProfile(cfg *Config, profile *BotWorkerProfile, draw workercontract.WorkerProfile) {
	cfg.DrawWorkers = draw.Executor.ConfiguredWorkers
	cfg.DrawQueueSize = int(*draw.Queue.Capacity.Items)
	cfg.DrawJobTimeout = durationMS(fixedDurationMS(draw.Executor.AttemptTimeout))
	cfg.DrawMaxQueueAge = durationMS(fixedDurationMS(draw.Queue.MaxAge))
	cfg.DrawCleanupTimeout = durationMS(profile.Draw.CleanupTimeoutMS)
	cfg.DrawPrimaryTimeout = durationMS(*profile.Draw.PrimaryTimeoutMS)
	cfg.DrawCleanupReserve = durationMS(profile.Draw.CleanupReserveMS)
	cfg.DrawFinalizeConcurrency = profile.Draw.FinalizeConcurrency
	cfg.DrawFinalizeCapacity = profile.Draw.FinalizeCapacity
}

func applySummaryWorkerProfile(cfg *Config, profile *BotWorkerProfile, summary workercontract.WorkerProfile) {
	cfg.ChatSummaryWorkers = summary.Executor.ConfiguredWorkers
	cfg.ChatSummaryQueueSize = int(*summary.Queue.Capacity.Items)
	cfg.ChatSummaryJobTimeout = durationMS(fixedDurationMS(summary.Executor.AttemptTimeout))
	cfg.ChatSummaryMaxQueueAge = durationMS(fixedDurationMS(summary.Queue.MaxAge))
	cfg.ChatSummaryCleanupTimeout = durationMS(profile.Summary.CleanupTimeoutMS)
	cfg.ChatSummaryFinalizeConcurrency = profile.Summary.FinalizeConcurrency
	cfg.ChatSummaryFinalizeCapacity = profile.Summary.FinalizeCapacity
}

func applyCompactionWorkerProfile(cfg *Config, profile *BotWorkerProfile, compaction workercontract.WorkerProfile) {
	cfg.CompactionWorkers = compaction.Executor.ConfiguredWorkers
	cfg.CompactionQueueSize = int(*compaction.Queue.Capacity.Items)
	cfg.CompactionJobTimeout = durationMS(fixedDurationMS(compaction.Executor.AttemptTimeout))
	cfg.CompactionMaxQueueAge = durationMS(fixedDurationMS(compaction.Queue.MaxAge))
	cfg.CompactionCleanupTimeout = durationMS(profile.Compaction.CleanupTimeoutMS)
	cfg.CompactionFinalizeConcurrency = profile.Compaction.FinalizeConcurrency
	cfg.CompactionFinalizeCapacity = profile.Compaction.FinalizeCapacity
}

func durationMS(milliseconds int64) time.Duration {
	return time.Duration(milliseconds) * time.Millisecond
}

// WorkerProfileSummary는 preflight가 raw settings 없이 공개하는 identity다.
type WorkerProfileSummary struct {
	ContractVersion int      `json:"contractVersion"`
	Service         string   `json:"service"`
	Role            string   `json:"role"`
	ProfileID       string   `json:"profileId"`
	ProfileHash     string   `json:"profileHash"`
	Workers         []string `json:"workers"`
}

func (p *BotWorkerProfile) IdentitySummary() WorkerProfileSummary {
	workers := make([]string, 0, len(p.Loaded.Profile.Workers))
	for workerID := range p.Loaded.Profile.Workers {
		workers = append(workers, workerID)
	}

	slices.Sort(workers)

	return WorkerProfileSummary{
		ContractVersion: p.Loaded.Profile.ContractVersion,
		Service:         p.Loaded.Profile.Service,
		Role:            p.Loaded.Profile.Role,
		ProfileID:       p.Loaded.Profile.ProfileID,
		ProfileHash:     p.Loaded.Hash,
		Workers:         workers,
	}
}
