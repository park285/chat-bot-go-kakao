package config

import (
	"bytes"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"io"
	"os"
	"strings"
	"syscall"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	defaultDrawWorkers              = 2
	defaultDrawQueueSize            = 32
	defaultDrawWorkerProfileVersion = 2
	defaultDrawWorkerProfileID      = "chatbotgo-draw-env"
	defaultDrawQueueMinPerWorker    = 8
	defaultJobMaxQueueAgeMS         = 30_000
	defaultJobCleanupTimeoutMS      = 15_000
)

type ChatBotJobProfile struct {
	Version        int                         `json:"version"`
	ProfileID      string                      `json:"profile_id"`
	InboxPool      WorkerJobPoolProfile        `json:"inbox_pool"`
	Command        CommandJobProfile           `json:"command"`
	DrawPool       DrawWorkerPoolProfile       `json:"draw_pool"`
	SummaryPool    WorkerJobPoolProfile        `json:"summary_pool"`
	CompactionPool WorkerJobPoolProfile        `json:"compaction_pool"`
	Shutdown       WorkerShutdownProfile       `json:"shutdown"`
	Validation     DrawWorkerProfileValidation `json:"validation"`
	Source         string                      `json:"-"`
	Hash           string                      `json:"-"`
}

type DrawWorkerPoolProfile struct {
	Workers          int `json:"workers"`
	QueueSize        int `json:"queue_size"`
	JobTimeoutMS     int `json:"job_timeout_ms"`
	MaxQueueAgeMS    int `json:"max_queue_age_ms"`
	CleanupTimeoutMS int `json:"cleanup_timeout_ms"`
	PrimaryTimeoutMS int `json:"primary_timeout_ms"`
	CleanupReserveMS int `json:"cleanup_reserve_ms"`
}

type CommandJobProfile struct {
	AskTimeoutMS     int `json:"ask_timeout_ms"`
	ImageTimeoutMS   int `json:"image_timeout_ms"`
	LawTimeoutMS     int `json:"law_timeout_ms"`
	SimTimeoutMS     int `json:"sim_timeout_ms"`
	MaxQueueAgeMS    int `json:"max_queue_age_ms"`
	CleanupTimeoutMS int `json:"cleanup_timeout_ms"`
}

type WorkerJobPoolProfile struct {
	Workers          int `json:"workers"`
	QueueSize        int `json:"queue_size"`
	JobTimeoutMS     int `json:"job_timeout_ms"`
	MaxQueueAgeMS    int `json:"max_queue_age_ms"`
	CleanupTimeoutMS int `json:"cleanup_timeout_ms"`
}

type WorkerShutdownProfile struct {
	TimeoutMS int `json:"timeout_ms"`
}

type DrawWorkerProfileValidation struct {
	MinQueuePerWorker int `json:"min_queue_per_worker"`
}

func loadDrawWorkerProfileFromEnv(drawWorkers, drawQueueSize int) (ChatBotJobProfile, error) {
	raw, source, err := readDrawWorkerProfileJSON()
	if err != nil {
		return ChatBotJobProfile{}, fmt.Errorf("read draw worker profile json: %w", err)
	}

	if strings.TrimSpace(raw) == "" {
		return newEnvDrawWorkerProfile(drawWorkers, drawQueueSize), nil
	}

	var profile ChatBotJobProfile

	decoder := json.NewDecoder(bytes.NewReader([]byte(raw)))
	decoder.DisallowUnknownFields()

	if err := decoder.Decode(&profile); err != nil {
		return ChatBotJobProfile{}, fmt.Errorf("decode CHATBOTGO_WORKER_PROFILE_JSON: %w", err)
	}

	var trailing struct{}

	if err := decoder.Decode(&trailing); err == nil {
		return ChatBotJobProfile{}, errors.New("decode CHATBOTGO_WORKER_PROFILE_JSON: multiple JSON values")
	} else if !errors.Is(err, io.EOF) {
		return ChatBotJobProfile{}, fmt.Errorf("decode CHATBOTGO_WORKER_PROFILE_JSON trailing value: %w", err)
	}

	profile.Source = source
	profile = normalizeDrawWorkerProfile(profile)

	if err := validateLoadedDrawWorkerProfile(profile); err != nil {
		return ChatBotJobProfile{}, fmt.Errorf("validate ChatBotGo job worker profile: %w", err)
	}

	profile.Hash = hashDrawWorkerProfile(profile)

	return profile, nil
}

func readDrawWorkerProfileJSON() (string, string, error) {
	if raw := strings.TrimSpace(os.Getenv("CHATBOTGO_WORKER_PROFILE_JSON")); raw != "" {
		return raw, "profile-json", nil
	}

	filePath := strings.TrimSpace(os.Getenv("CHATBOTGO_WORKER_PROFILE_JSON_FILE"))
	if filePath == "" {
		return "", "", nil
	}

	data, err := readRegularFileWithoutBlocking(filePath)
	if err != nil {
		return "", "", fmt.Errorf("read CHATBOTGO_WORKER_PROFILE_JSON_FILE: %w", err)
	}

	raw := strings.TrimSpace(string(data))
	if raw == "" {
		return "", "", errors.New("CHATBOTGO_WORKER_PROFILE_JSON_FILE is empty")
	}

	return raw, "profile-json-file", nil
}

// O_NONBLOCK이 없으면 FIFO를 가리킬 때 open이 writer를 기다려 기동이 멈춘다.
// 경로가 아니라 열어 둔 fd를 Stat해야 open과 검사 사이의 symlink 교체가 끼어들지 못한다.
func readRegularFileWithoutBlocking(path string) ([]byte, error) {
	//nolint:gosec // 운영자가 제공하고 OpenBao Agent가 렌더링한 profile 파일 경로다.
	file, err := os.OpenFile(path, os.O_RDONLY|syscall.O_NONBLOCK, 0)
	if err != nil {
		return nil, fmt.Errorf("open %q: %w", path, err)
	}

	defer func() { _ = file.Close() }()

	info, err := file.Stat()
	if err != nil {
		return nil, fmt.Errorf("stat %q: %w", path, err)
	}

	if !info.Mode().IsRegular() {
		return nil, fmt.Errorf("%q must be a regular file, got mode %s", path, info.Mode().String())
	}

	data, err := io.ReadAll(file)
	if err != nil {
		return nil, fmt.Errorf("read %q: %w", path, err)
	}

	return data, nil
}

func newEnvDrawWorkerProfile(drawWorkers, drawQueueSize int) ChatBotJobProfile {
	profile := ChatBotJobProfile{
		Version:   defaultDrawWorkerProfileVersion,
		ProfileID: defaultDrawWorkerProfileID,
		DrawPool: DrawWorkerPoolProfile{
			Workers:   drawWorkers,
			QueueSize: drawQueueSize,
		},
		Validation: DrawWorkerProfileValidation{MinQueuePerWorker: defaultDrawQueueMinPerWorker},
		Source:     "env",
	}

	profile = normalizeDrawWorkerProfile(profile)
	profile.Hash = hashDrawWorkerProfile(profile)

	return profile
}

func normalizeDrawWorkerProfile(profile ChatBotJobProfile) ChatBotJobProfile {
	profile.ProfileID = strings.TrimSpace(profile.ProfileID)
	profile.Source = strings.TrimSpace(profile.Source)

	if profile.Validation.MinQueuePerWorker == 0 {
		profile.Validation.MinQueuePerWorker = defaultDrawQueueMinPerWorker
	}

	profile.Command.AskTimeoutMS = profileIntOrDefault(profile.Command.AskTimeoutMS, 180_000)
	profile.Command.ImageTimeoutMS = profileIntOrDefault(profile.Command.ImageTimeoutMS, 135_000)
	profile.Command.LawTimeoutMS = profileIntOrDefault(profile.Command.LawTimeoutMS, 90_000)
	profile.Command.SimTimeoutMS = profileIntOrDefault(profile.Command.SimTimeoutMS, 90_000)
	profile.Command.MaxQueueAgeMS = profileIntOrDefault(profile.Command.MaxQueueAgeMS, defaultJobMaxQueueAgeMS)
	profile.Command.CleanupTimeoutMS = profileIntOrDefault(profile.Command.CleanupTimeoutMS, defaultJobCleanupTimeoutMS)

	if profile.InboxPool.MaxQueueAgeMS == 0 {
		profile.InboxPool.MaxQueueAgeMS = 600_000
	}

	profile.InboxPool = normalizeWorkerJobPool(profile.InboxPool, 16, 128, 120_000, defaultJobCleanupTimeoutMS)

	profile.DrawPool.JobTimeoutMS = profileIntOrDefault(profile.DrawPool.JobTimeoutMS, 600_000)
	profile.DrawPool.MaxQueueAgeMS = profileIntOrDefault(profile.DrawPool.MaxQueueAgeMS, defaultJobMaxQueueAgeMS)
	profile.DrawPool.CleanupTimeoutMS = profileIntOrDefault(profile.DrawPool.CleanupTimeoutMS, defaultJobCleanupTimeoutMS)

	if profile.DrawPool.PrimaryTimeoutMS < 0 {
		profile.DrawPool.PrimaryTimeoutMS = 0
	}

	profile.DrawPool.CleanupReserveMS = profileIntOrDefault(profile.DrawPool.CleanupReserveMS, defaultJobCleanupTimeoutMS)

	profile.SummaryPool = normalizeWorkerJobPool(profile.SummaryPool, 4, 64, 120_000, defaultJobCleanupTimeoutMS)
	profile.CompactionPool = normalizeWorkerJobPool(profile.CompactionPool, 2, 64, 20_000, 5_000)
	profile.Shutdown.TimeoutMS = profileIntOrDefault(profile.Shutdown.TimeoutMS, 30_000)

	return profile
}

func normalizeWorkerJobPool(profile WorkerJobPoolProfile, workers, queueSize, jobTimeoutMS, cleanupTimeoutMS int) WorkerJobPoolProfile {
	profile.Workers = profileIntOrDefault(profile.Workers, workers)
	profile.QueueSize = profileIntOrDefault(profile.QueueSize, queueSize)
	profile.JobTimeoutMS = profileIntOrDefault(profile.JobTimeoutMS, jobTimeoutMS)
	profile.MaxQueueAgeMS = profileIntOrDefault(profile.MaxQueueAgeMS, defaultJobMaxQueueAgeMS)
	profile.CleanupTimeoutMS = profileIntOrDefault(profile.CleanupTimeoutMS, cleanupTimeoutMS)

	return profile
}

func profileIntOrDefault(value, fallback int) int {
	if value != 0 {
		return value
	}

	return fallback
}

func validateLoadedDrawWorkerProfile(profile ChatBotJobProfile) error {
	problems := validateDrawWorkerProfile(profile, true)
	if len(problems) == 0 {
		return nil
	}

	return fmt.Errorf("validate CHATBOTGO_WORKER_PROFILE_JSON: %s", strings.Join(problems, "; "))
}

func validateDrawWorkerProfile(profile ChatBotJobProfile, requireIdentity bool) []string {
	var problems []string

	if profile.Version != defaultDrawWorkerProfileVersion {
		problems = append(problems, "job worker profile version must be 2")
	}

	if requireIdentity && profile.ProfileID == "" {
		problems = append(problems, "job worker profile profile_id is required")
	}

	problems = appendMinInt(problems, profile.DrawPool.Workers, 1, "draw_pool.workers must be >= 1")
	problems = appendMinInt(problems, profile.DrawPool.QueueSize, 1, "draw_pool.queue_size must be >= 1")
	problems = append(problems, validateWorkerJobPool(profile.InboxPool, "inbox_pool")...)
	problems = appendMinInt(problems, profile.Command.AskTimeoutMS, 1, "command.ask_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.Command.ImageTimeoutMS, 1, "command.image_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.Command.LawTimeoutMS, 1, "command.law_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.Command.SimTimeoutMS, 1, "command.sim_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.Command.MaxQueueAgeMS, 1, "command.max_queue_age_ms must be >= 1")
	problems = appendMinInt(problems, profile.Command.CleanupTimeoutMS, 1, "command.cleanup_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.DrawPool.JobTimeoutMS, 1, "draw_pool.job_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.DrawPool.MaxQueueAgeMS, 1, "draw_pool.max_queue_age_ms must be >= 1")
	problems = appendMinInt(problems, profile.DrawPool.CleanupTimeoutMS, 1, "draw_pool.cleanup_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.DrawPool.PrimaryTimeoutMS, 0, "draw_pool.primary_timeout_ms must be >= 0")
	problems = appendMinInt(problems, profile.DrawPool.CleanupReserveMS, 1, "draw_pool.cleanup_reserve_ms must be >= 1")
	problems = append(problems, validateWorkerJobPool(profile.SummaryPool, "summary_pool")...)
	problems = append(problems, validateWorkerJobPool(profile.CompactionPool, "compaction_pool")...)
	problems = appendMinInt(problems, profile.Shutdown.TimeoutMS, 1, "shutdown.timeout_ms must be >= 1")

	problems = appendMinInt(problems, profile.Validation.MinQueuePerWorker, 1, "validation.min_queue_per_worker must be >= 1")

	if profile.DrawPool.Workers > 0 && profile.DrawPool.QueueSize > 0 && profile.Validation.MinQueuePerWorker > 0 {
		minQueueSize := profile.DrawPool.Workers * profile.Validation.MinQueuePerWorker
		if profile.DrawPool.QueueSize < minQueueSize {
			problems = append(problems, "draw_pool.queue_size must be >= draw_pool.workers * validation.min_queue_per_worker")
		}
	}

	return problems
}

func validateWorkerJobPool(profile WorkerJobPoolProfile, path string) []string {
	var problems []string

	problems = appendMinInt(problems, profile.Workers, 1, path+".workers must be >= 1")
	problems = appendMinInt(problems, profile.QueueSize, 1, path+".queue_size must be >= 1")
	problems = appendMinInt(problems, profile.JobTimeoutMS, 1, path+".job_timeout_ms must be >= 1")
	problems = appendMinInt(problems, profile.MaxQueueAgeMS, 1, path+".max_queue_age_ms must be >= 1")
	problems = appendMinInt(problems, profile.CleanupTimeoutMS, 1, path+".cleanup_timeout_ms must be >= 1")

	return problems
}

func hashDrawWorkerProfile(profile ChatBotJobProfile) string {
	canonical := struct {
		Version        int                         `json:"version"`
		ProfileID      string                      `json:"profile_id"`
		InboxPool      WorkerJobPoolProfile        `json:"inbox_pool"`
		Command        CommandJobProfile           `json:"command"`
		DrawPool       DrawWorkerPoolProfile       `json:"draw_pool"`
		SummaryPool    WorkerJobPoolProfile        `json:"summary_pool"`
		CompactionPool WorkerJobPoolProfile        `json:"compaction_pool"`
		Shutdown       WorkerShutdownProfile       `json:"shutdown"`
		Validation     DrawWorkerProfileValidation `json:"validation"`
	}{
		Version:        profile.Version,
		ProfileID:      profile.ProfileID,
		InboxPool:      profile.InboxPool,
		Command:        profile.Command,
		DrawPool:       profile.DrawPool,
		SummaryPool:    profile.SummaryPool,
		CompactionPool: profile.CompactionPool,
		Shutdown:       profile.Shutdown,
		Validation:     profile.Validation,
	}

	data, err := json.Marshal(canonical)
	if err != nil {
		return ""
	}

	sum := sha256.Sum256(data)

	return hex.EncodeToString(sum[:])
}
