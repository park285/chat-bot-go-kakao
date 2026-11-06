package config

import (
	"errors"
	"fmt"
	"slices"
	"strings"
	"time"

	"github.com/park285/iris-client-go/v5/iris"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

// Worker ID는 설정과 executor 등록에서 같은 정본을 사용한다.
const (
	WorkerWebhookInbox = "webhook_inbox"
	WorkerCommand      = "command"
	WorkerDraw         = "draw"
	WorkerSummary      = "summary"
	WorkerCompaction   = "compaction"
)

// BotWorkerIdentity는 bot binary가 소유한 worker profile identity를 반환한다.
// 호출자가 WorkerIDs를 바꿔도 다른 호출에 번지지 않도록 매 호출 새 슬라이스를 만든다.
func BotWorkerIdentity() workercontract.Identity {
	return workercontract.Identity{
		Service:   "chatbotgo",
		Role:      "bot",
		WorkerIDs: []string{WorkerCommand, WorkerCompaction, WorkerDraw, WorkerSummary, WorkerWebhookInbox},
	}
}

type webhookInboxSettings struct {
	PrefetchCapacity    int64 `json:"prefetch_capacity"`
	CleanupTimeoutMS    int64 `json:"cleanup_timeout_ms"`
	FinalizeConcurrency int   `json:"finalize_concurrency"`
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
}

type drawSettings struct {
	CleanupTimeoutMS    int64  `json:"cleanup_timeout_ms"`
	PrimaryTimeoutMS    *int64 `json:"primary_timeout_ms"`
	CleanupReserveMS    int64  `json:"cleanup_reserve_ms"`
	FinalizeConcurrency int    `json:"finalize_concurrency"`
}

type poolSettings struct {
	CleanupTimeoutMS    int64 `json:"cleanup_timeout_ms"`
	FinalizeConcurrency int   `json:"finalize_concurrency"`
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
	loaded, err := workercontract.LoadProfileFromEnv(BotWorkerIdentity())
	if err != nil {
		return nil, fmt.Errorf("load stack worker profile: %w", err)
	}

	profile := &BotWorkerProfile{Loaded: loaded}
	if err := workercontract.DecodeWorkerSettingsSet(loaded, map[string]any{
		WorkerWebhookInbox: &profile.WebhookInbox,
		WorkerCommand:      &profile.Command,
		WorkerDraw:         &profile.Draw,
		WorkerSummary:      &profile.Summary,
		WorkerCompaction:   &profile.Compaction,
	}); err != nil {
		return nil, fmt.Errorf("load stack worker profile: %w", err)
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

	// draw 이외의 워커는 admission과 executor를 함께 중단하는 계약이 없어 비활성 프로필을 거부한다.
	for workerID, worker := range workers {
		if workerID != WorkerDraw && !worker.Executor.Enabled {
			problems = append(problems, workerID+".executor.enabled must be true; disabled workers are not supported")
		}
	}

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
		WorkerWebhookInbox: {
			AttemptTimeout: workercontract.DurationModeFixed,
			Capacity:       workercontract.CapacityModeUnbounded,
			MaxAge:         workercontract.DurationModeFixed,
		},
		WorkerCommand: {
			AttemptTimeout: workercontract.DurationModePerJob,
			Capacity:       workercontract.CapacityModeBounded,
			MaxAge:         workercontract.DurationModeFixed,
		},
		WorkerDraw:       fixedBounded,
		WorkerSummary:    fixedBounded,
		WorkerCompaction: fixedBounded,
	})
}

func validateProfileValueBounds(profile *BotWorkerProfile) []string {
	problems := validatePositiveDurations(profile)

	// pgstore 생성 검증과 같은 기준이다: 종단 보존은 Iris admission 보존보다 길어야 한다.
	minTerminalRetentionMS := iris.ReplyAdmissionRetention.Milliseconds() + 1
	maxTerminalRetentionMS := (30 * 24 * time.Hour).Milliseconds()

	if profile.WebhookInbox.TerminalRetentionMS < minTerminalRetentionMS || profile.WebhookInbox.TerminalRetentionMS > maxTerminalRetentionMS {
		problems = append(problems, fmt.Sprintf("webhook_inbox.terminal_retention_ms must be in %d..%d", minTerminalRetentionMS, maxTerminalRetentionMS))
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

	if profile.WebhookInbox.PrefetchCapacity > workercontract.MaxQueueCapacityItems {
		problems = append(problems, "webhook_inbox.prefetch_capacity exceeds queue capacity limit")
	}

	if timeout, ok := profile.Loaded.Profile.Workers[WorkerCompaction].Executor.AttemptTimeout.FixedDuration(); ok && timeout < 15*time.Second {
		problems = append(problems, "compaction.attempt_timeout must be at least 15000ms")
	}

	for field, concurrency := range map[string]int{
		WorkerWebhookInbox: profile.WebhookInbox.FinalizeConcurrency,
		WorkerCommand:      profile.Command.FinalizeConcurrency,
		WorkerDraw:         profile.Draw.FinalizeConcurrency,
		WorkerSummary:      profile.Summary.FinalizeConcurrency,
		WorkerCompaction:   profile.Compaction.FinalizeConcurrency,
	} {
		capacity := finalizerCapacity(profile, field)
		if concurrency < 1 || concurrency > workercontract.MaxConfiguredWorkers || capacity < concurrency || capacity > workercontract.MaxQueueCapacityItems {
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

	if profile.WebhookInbox.ClaimBatchSize > int64(workers[WorkerWebhookInbox].Executor.ConfiguredWorkers) ||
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
	inbox := workers[WorkerWebhookInbox]
	inboxRun := *inbox.Queue.MaxAge.Milliseconds + *inbox.Executor.AttemptTimeout.Milliseconds
	inboxFinalize := finalizerEnvelopeMS(profile.WebhookInbox.CleanupTimeoutMS, finalizerCapacity(profile, WorkerWebhookInbox), profile.WebhookInbox.FinalizeConcurrency)
	command := *workers[WorkerCommand].Queue.MaxAge.Milliseconds +
		max(profile.Command.AskTimeoutMS, profile.Command.ImageTimeoutMS, profile.Command.StockTimeoutMS) +
		finalizerEnvelopeMS(profile.Command.CleanupTimeoutMS+profile.WebhookInbox.CleanupTimeoutMS, finalizerCapacity(profile, WorkerCommand), profile.Command.FinalizeConcurrency)
	draw := *workers[WorkerDraw].Queue.MaxAge.Milliseconds + *workers[WorkerDraw].Executor.AttemptTimeout.Milliseconds +
		finalizerEnvelopeMS(profile.Draw.CleanupTimeoutMS+profile.WebhookInbox.CleanupTimeoutMS, finalizerCapacity(profile, WorkerDraw), profile.Draw.FinalizeConcurrency)
	summary := *workers[WorkerSummary].Queue.MaxAge.Milliseconds + *workers[WorkerSummary].Executor.AttemptTimeout.Milliseconds +
		finalizerEnvelopeMS(profile.Summary.CleanupTimeoutMS+profile.WebhookInbox.CleanupTimeoutMS, finalizerCapacity(profile, WorkerSummary), profile.Summary.FinalizeConcurrency)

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

// 예약은 대기 작업과 실행 중 작업을 모두 소유하며 finalizer 배치 수도 같은 용량으로 계산한다.
func finalizerCapacity(profile *BotWorkerProfile, workerID string) int {
	worker := profile.Loaded.Profile.Workers[workerID]
	capacity := profile.WebhookInbox.PrefetchCapacity

	if workerID != WorkerWebhookInbox {
		if worker.Queue.Capacity.Items == nil {
			return 0
		}

		capacity = *worker.Queue.Capacity.Items
	}

	return int(capacity) + worker.Executor.ConfiguredWorkers
}

func applyBotWorkerProfile(cfg *Config, profile *BotWorkerProfile) {
	cfg.WorkerProfile = profile

	workers := profile.Loaded.Profile.Workers
	applyInboxWorkerProfile(cfg, profile, workers[WorkerWebhookInbox])
	applyCommandWorkerProfile(cfg, profile, workers[WorkerCommand])
	applyDrawWorkerProfile(cfg, profile, workers[WorkerDraw])
	applySummaryWorkerProfile(cfg, profile, workers[WorkerSummary])
	applyCompactionWorkerProfile(cfg, profile, workers[WorkerCompaction])

	cfg.WorkerShutdownTimeout = workercontract.Milliseconds(profile.WebhookInbox.ShutdownTimeoutMS)
}

func applyInboxWorkerProfile(cfg *Config, profile *BotWorkerProfile, inbox workercontract.WorkerProfile) {
	cfg.WebhookEnqueueTimeout = workercontract.Milliseconds(profile.WebhookInbox.AdmitTimeoutMS)
	cfg.WebhookDedupTimeout = workercontract.Milliseconds(profile.WebhookInbox.DedupTimeoutMS)
	cfg.WebhookMaxBodyBytes = profile.WebhookInbox.MaxBodyBytes
	cfg.InboxWorkers = inbox.Executor.ConfiguredWorkers
	cfg.InboxQueueSize = int(profile.WebhookInbox.PrefetchCapacity)
	cfg.InboxJobTimeout, _ = inbox.Executor.AttemptTimeout.FixedDuration()
	cfg.InboxMaxQueueAge, _ = inbox.Queue.MaxAge.FixedDuration()
	cfg.InboxCleanupTimeout = workercontract.Milliseconds(profile.WebhookInbox.CleanupTimeoutMS)
	cfg.InboxFinalizeConcurrency = profile.WebhookInbox.FinalizeConcurrency
	cfg.InboxFinalizeCapacity = finalizerCapacity(profile, WorkerWebhookInbox)
	cfg.InboxPollInterval = workercontract.Milliseconds(profile.WebhookInbox.PollIntervalMS)
	cfg.InboxClaimBatchSize = int(profile.WebhookInbox.ClaimBatchSize)
	cfg.InboxProcessingLease = workercontract.Milliseconds(profile.WebhookInbox.ProcessingLeaseMS)
	cfg.InboxRetryBaseDelay = workercontract.Milliseconds(profile.WebhookInbox.RetryBaseDelayMS)
	cfg.InboxMaxAttempts = profile.WebhookInbox.MaxAttempts
	cfg.InboxTerminalRetention = workercontract.Milliseconds(profile.WebhookInbox.TerminalRetentionMS)
	cfg.InboxPruneInterval = workercontract.Milliseconds(profile.WebhookInbox.PruneIntervalMS)
	cfg.InboxPruneBatchSize = profile.WebhookInbox.PruneBatchSize
	cfg.InboxPruneMaxBatches = profile.WebhookInbox.PruneMaxBatches
}

func applyCommandWorkerProfile(cfg *Config, profile *BotWorkerProfile, command workercontract.WorkerProfile) {
	cfg.CommandWorkers = command.Executor.ConfiguredWorkers
	cfg.CommandQueueSize = int(*command.Queue.Capacity.Items)
	cfg.CommandMaxQueueAge, _ = command.Queue.MaxAge.FixedDuration()
	cfg.CommandAskJobTimeout = workercontract.Milliseconds(profile.Command.AskTimeoutMS)
	cfg.CommandImageJobTimeout = workercontract.Milliseconds(profile.Command.ImageTimeoutMS)
	cfg.CommandStockJobTimeout = workercontract.Milliseconds(profile.Command.StockTimeoutMS)
	cfg.CommandCleanupTimeout = workercontract.Milliseconds(profile.Command.CleanupTimeoutMS)
	cfg.CommandFinalizeConcurrency = profile.Command.FinalizeConcurrency
	cfg.CommandFinalizeCapacity = finalizerCapacity(profile, WorkerCommand)
}

func applyDrawWorkerProfile(cfg *Config, profile *BotWorkerProfile, draw workercontract.WorkerProfile) {
	cfg.DrawEnabled = draw.Executor.Enabled
	cfg.DrawWorkers = draw.Executor.ConfiguredWorkers
	cfg.DrawQueueSize = int(*draw.Queue.Capacity.Items)
	cfg.DrawJobTimeout, _ = draw.Executor.AttemptTimeout.FixedDuration()
	cfg.DrawMaxQueueAge, _ = draw.Queue.MaxAge.FixedDuration()
	cfg.DrawCleanupTimeout = workercontract.Milliseconds(profile.Draw.CleanupTimeoutMS)
	cfg.DrawPrimaryTimeout = workercontract.Milliseconds(*profile.Draw.PrimaryTimeoutMS)
	cfg.DrawCleanupReserve = workercontract.Milliseconds(profile.Draw.CleanupReserveMS)
	cfg.DrawFinalizeConcurrency = profile.Draw.FinalizeConcurrency
	cfg.DrawFinalizeCapacity = finalizerCapacity(profile, WorkerDraw)
}

func applySummaryWorkerProfile(cfg *Config, profile *BotWorkerProfile, summary workercontract.WorkerProfile) {
	cfg.ChatSummaryWorkers = summary.Executor.ConfiguredWorkers
	cfg.ChatSummaryQueueSize = int(*summary.Queue.Capacity.Items)
	cfg.ChatSummaryJobTimeout, _ = summary.Executor.AttemptTimeout.FixedDuration()
	cfg.ChatSummaryMaxQueueAge, _ = summary.Queue.MaxAge.FixedDuration()
	cfg.ChatSummaryCleanupTimeout = workercontract.Milliseconds(profile.Summary.CleanupTimeoutMS)
	cfg.ChatSummaryFinalizeConcurrency = profile.Summary.FinalizeConcurrency
	cfg.ChatSummaryFinalizeCapacity = finalizerCapacity(profile, WorkerSummary)
}

func applyCompactionWorkerProfile(cfg *Config, profile *BotWorkerProfile, compaction workercontract.WorkerProfile) {
	cfg.CompactionWorkers = compaction.Executor.ConfiguredWorkers
	cfg.CompactionQueueSize = int(*compaction.Queue.Capacity.Items)
	cfg.CompactionJobTimeout, _ = compaction.Executor.AttemptTimeout.FixedDuration()
	cfg.CompactionMaxQueueAge, _ = compaction.Queue.MaxAge.FixedDuration()
	cfg.CompactionCleanupTimeout = workercontract.Milliseconds(profile.Compaction.CleanupTimeoutMS)
	cfg.CompactionFinalizeConcurrency = profile.Compaction.FinalizeConcurrency
	cfg.CompactionFinalizeCapacity = finalizerCapacity(profile, WorkerCompaction)
}
