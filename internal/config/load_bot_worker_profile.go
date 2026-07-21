package config

import (
	"fmt"
	"time"
)

func applyBotDrawWorkerProfileEnvConfig(cfg *Config) error {
	profile, err := loadDrawWorkerProfileFromEnv(cfg.DrawWorkers, cfg.DrawQueueSize)
	if err != nil {
		return fmt.Errorf("load ChatBotGo job worker profile: %w", err)
	}

	if profile.Source != "env" {
		askTimeout, err := durationFromMillisecondsChecked("command.ask_timeout_ms", profile.Command.AskTimeoutMS)
		if err != nil {
			return fmt.Errorf("validate ChatBotGo job worker profile: %w", err)
		}

		cleanupTimeout, err := durationFromMillisecondsChecked("command.cleanup_timeout_ms", profile.Command.CleanupTimeoutMS)
		if err != nil {
			return fmt.Errorf("validate ChatBotGo job worker profile: %w", err)
		}

		if err := validateCommandAskTimeout(askTimeout, cfg.CLIProxyStreamTimeout, cleanupTimeout); err != nil {
			return fmt.Errorf("validate ChatBotGo job worker profile: %w", err)
		}
	}

	cfg.DrawWorkers = profile.DrawPool.Workers
	cfg.DrawQueueSize = profile.DrawPool.QueueSize
	cfg.DrawWorkerProfile = profile
	applyChatBotJobProfile(cfg)

	return nil
}

func applyChatBotJobProfile(cfg *Config) {
	if cfg == nil || cfg.DrawWorkerProfile.Version == 0 {
		return
	}

	profile := resolveChatBotJobProfile(cfg)

	cfg.DrawWorkerProfile = profile
	applyInboxJobProfile(cfg, profile)
	applyCommandJobProfile(cfg, profile)
	applyDrawJobProfile(cfg, profile)
	applySummaryJobProfile(cfg, profile)
	applyCaptureJobProfile(cfg, profile)
	applyCompactionJobProfile(cfg, profile)

	cfg.WorkerShutdownTimeout = time.Duration(profile.Shutdown.TimeoutMS) * time.Millisecond
	cfg.ChatbotJobProfileHash = profile.Hash
	refreshEffectiveWorkerProfileHash(cfg)
}

func resolveChatBotJobProfile(cfg *Config) ChatBotJobProfile {
	profile := cfg.DrawWorkerProfile
	if profile.Source != "env" {
		return profile
	}

	minimumAskTimeout := minimumCommandAskJobTimeout(
		cfg.CLIProxyStreamTimeout,
		time.Duration(profile.Command.CleanupTimeoutMS)*time.Millisecond,
	)
	if minimumAskTimeout > 0 {
		profile.Command.AskTimeoutMS = durationMillisecondsCeil(minimumAskTimeout)
	}

	// 명시적 job profile이 없는 legacy env 경로도 시작 시점에는 하나의 immutable
	// snapshot으로 승격한다. 기존 capture env 값을 잃지 않되 이후에는 profile 값만 적용한다.
	if cfg.MemoryIndexWorkers > 0 {
		profile.CapturePool.Workers = cfg.MemoryIndexWorkers
	}

	if cfg.MemoryIndexQueueSize > 0 {
		profile.CapturePool.QueueSize = cfg.MemoryIndexQueueSize
	}

	if cfg.IndexingTimeout > 0 {
		profile.CapturePool.JobTimeoutMS = int(cfg.IndexingTimeout / time.Millisecond)
	}

	if cfg.WorkerShutdownTimeout > 0 {
		profile.Shutdown.TimeoutMS = int(cfg.WorkerShutdownTimeout / time.Millisecond)
	}

	profile = normalizeDrawWorkerProfile(profile)
	profile.Hash = hashDrawWorkerProfile(profile)

	return profile
}

func applyInboxJobProfile(cfg *Config, profile ChatBotJobProfile) {
	cfg.InboxWorkers = profile.InboxPool.Workers
	cfg.InboxQueueSize = profile.InboxPool.QueueSize
	cfg.InboxJobTimeout = time.Duration(profile.InboxPool.JobTimeoutMS) * time.Millisecond
	cfg.InboxMaxQueueAge = time.Duration(profile.InboxPool.MaxQueueAgeMS) * time.Millisecond
	cfg.InboxCleanupTimeout = time.Duration(profile.InboxPool.CleanupTimeoutMS) * time.Millisecond
}

func applyCommandJobProfile(cfg *Config, profile ChatBotJobProfile) {
	cfg.CommandAskJobTimeout = time.Duration(profile.Command.AskTimeoutMS) * time.Millisecond
	cfg.CommandImageJobTimeout = time.Duration(profile.Command.ImageTimeoutMS) * time.Millisecond
	cfg.CommandLawJobTimeout = time.Duration(profile.Command.LawTimeoutMS) * time.Millisecond
	cfg.CommandSimJobTimeout = time.Duration(profile.Command.SimTimeoutMS) * time.Millisecond
	cfg.CommandMaxQueueAge = time.Duration(profile.Command.MaxQueueAgeMS) * time.Millisecond
	cfg.CommandCleanupTimeout = time.Duration(profile.Command.CleanupTimeoutMS) * time.Millisecond
}

func applyDrawJobProfile(cfg *Config, profile ChatBotJobProfile) {
	cfg.DrawWorkers = profile.DrawPool.Workers
	cfg.DrawQueueSize = profile.DrawPool.QueueSize
	cfg.DrawJobTimeout = time.Duration(profile.DrawPool.JobTimeoutMS) * time.Millisecond
	cfg.DrawMaxQueueAge = time.Duration(profile.DrawPool.MaxQueueAgeMS) * time.Millisecond
	cfg.DrawCleanupTimeout = time.Duration(profile.DrawPool.CleanupTimeoutMS) * time.Millisecond
	cfg.DrawPrimaryTimeout = time.Duration(profile.DrawPool.PrimaryTimeoutMS) * time.Millisecond
	cfg.DrawCleanupReserve = time.Duration(profile.DrawPool.CleanupReserveMS) * time.Millisecond
}

func applySummaryJobProfile(cfg *Config, profile ChatBotJobProfile) {
	cfg.ChatSummaryWorkers = profile.SummaryPool.Workers
	cfg.ChatSummaryQueueSize = profile.SummaryPool.QueueSize
	cfg.ChatSummaryJobTimeout = time.Duration(profile.SummaryPool.JobTimeoutMS) * time.Millisecond
	cfg.ChatSummaryMaxQueueAge = time.Duration(profile.SummaryPool.MaxQueueAgeMS) * time.Millisecond
	cfg.ChatSummaryCleanupTimeout = time.Duration(profile.SummaryPool.CleanupTimeoutMS) * time.Millisecond
}

func applyCaptureJobProfile(cfg *Config, profile ChatBotJobProfile) {
	cfg.MemoryIndexWorkers = profile.CapturePool.Workers
	cfg.MemoryIndexQueueSize = profile.CapturePool.QueueSize
	cfg.IndexingTimeout = time.Duration(profile.CapturePool.JobTimeoutMS) * time.Millisecond
	cfg.CaptureMaxQueueAge = time.Duration(profile.CapturePool.MaxQueueAgeMS) * time.Millisecond
	cfg.CaptureCleanupTimeout = time.Duration(profile.CapturePool.CleanupTimeoutMS) * time.Millisecond
	cfg.CaptureDBCommitReserve = time.Duration(profile.CapturePool.DBCommitReserveMS) * time.Millisecond
}

func applyCompactionJobProfile(cfg *Config, profile ChatBotJobProfile) {
	cfg.CompactionWorkers = profile.CompactionPool.Workers
	cfg.CompactionQueueSize = profile.CompactionPool.QueueSize
	cfg.CompactionJobTimeout = time.Duration(profile.CompactionPool.JobTimeoutMS) * time.Millisecond
	cfg.CompactionMaxQueueAge = time.Duration(profile.CompactionPool.MaxQueueAgeMS) * time.Millisecond
	cfg.CompactionCleanupTimeout = time.Duration(profile.CompactionPool.CleanupTimeoutMS) * time.Millisecond
}
