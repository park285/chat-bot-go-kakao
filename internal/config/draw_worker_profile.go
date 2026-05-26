package config

import (
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"os"
	"strings"

	json "github.com/park285/shared-go/pkg/json"
)

const (
	defaultDrawWorkers              = 2
	defaultDrawQueueSize            = 32
	defaultDrawWorkerProfileVersion = 1
	defaultDrawWorkerProfileID      = "chatbotgo-draw-env"
	defaultDrawQueueMinPerWorker    = 8
)

type DrawWorkerProfile struct {
	Version    int                         `json:"version"`
	ProfileID  string                      `json:"profile_id"`
	DrawPool   DrawWorkerPoolProfile       `json:"draw_pool"`
	Validation DrawWorkerProfileValidation `json:"validation"`
	Source     string                      `json:"-"`
	Hash       string                      `json:"-"`
}

type DrawWorkerPoolProfile struct {
	Workers   int `json:"workers"`
	QueueSize int `json:"queue_size"`
}

type DrawWorkerProfileValidation struct {
	MinQueuePerWorker int `json:"min_queue_per_worker"`
}

func loadDrawWorkerProfileFromEnv(drawWorkers, drawQueueSize int) (DrawWorkerProfile, error) {
	raw, source, err := readDrawWorkerProfileJSON()
	if err != nil {
		return DrawWorkerProfile{}, fmt.Errorf("read draw worker profile json: %w", err)
	}

	if strings.TrimSpace(raw) == "" {
		return newEnvDrawWorkerProfile(drawWorkers, drawQueueSize), nil
	}

	var profile DrawWorkerProfile

	if err := json.Unmarshal([]byte(raw), &profile); err != nil {
		return DrawWorkerProfile{}, fmt.Errorf("decode CHATBOTGO_WORKER_PROFILE_JSON: %w", err)
	}

	profile.Source = source
	profile = normalizeDrawWorkerProfile(profile)

	if err := validateLoadedDrawWorkerProfile(profile); err != nil {
		return DrawWorkerProfile{}, fmt.Errorf("validate draw worker profile: %w", err)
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

	//nolint:gosec // Operator supplied profile file path rendered from OpenBao Agent.
	data, err := os.ReadFile(filePath)
	if err != nil {
		return "", "", fmt.Errorf("read CHATBOTGO_WORKER_PROFILE_JSON_FILE: %w", err)
	}

	raw := strings.TrimSpace(string(data))
	if raw == "" {
		return "", "", errors.New("CHATBOTGO_WORKER_PROFILE_JSON_FILE is empty")
	}

	return raw, "profile-json-file", nil
}

func newEnvDrawWorkerProfile(drawWorkers, drawQueueSize int) DrawWorkerProfile {
	profile := DrawWorkerProfile{
		Version:   defaultDrawWorkerProfileVersion,
		ProfileID: defaultDrawWorkerProfileID,
		DrawPool: DrawWorkerPoolProfile{
			Workers:   drawWorkers,
			QueueSize: drawQueueSize,
		},
		Validation: DrawWorkerProfileValidation{MinQueuePerWorker: defaultDrawQueueMinPerWorker},
		Source:     "env",
	}

	profile.Hash = hashDrawWorkerProfile(profile)

	return profile
}

func normalizeDrawWorkerProfile(profile DrawWorkerProfile) DrawWorkerProfile {
	profile.ProfileID = strings.TrimSpace(profile.ProfileID)
	profile.Source = strings.TrimSpace(profile.Source)

	if profile.Validation.MinQueuePerWorker == 0 {
		profile.Validation.MinQueuePerWorker = defaultDrawQueueMinPerWorker
	}

	return profile
}

func validateLoadedDrawWorkerProfile(profile DrawWorkerProfile) error {
	problems := validateDrawWorkerProfile(profile, true)
	if len(problems) == 0 {
		return nil
	}

	return fmt.Errorf("validate CHATBOTGO_WORKER_PROFILE_JSON: %s", strings.Join(problems, "; "))
}

func validateDrawWorkerProfile(profile DrawWorkerProfile, requireIdentity bool) []string {
	var problems []string

	if profile.Version != defaultDrawWorkerProfileVersion {
		problems = append(problems, "draw worker profile version must be 1")
	}

	if requireIdentity && profile.ProfileID == "" {
		problems = append(problems, "draw worker profile profile_id is required")
	}

	problems = appendMinInt(problems, profile.DrawPool.Workers, 1, "draw_pool.workers must be >= 1")
	problems = appendMinInt(problems, profile.DrawPool.QueueSize, 1, "draw_pool.queue_size must be >= 1")
	problems = appendMinInt(problems, profile.Validation.MinQueuePerWorker, 1, "validation.min_queue_per_worker must be >= 1")

	if profile.DrawPool.Workers > 0 && profile.DrawPool.QueueSize > 0 && profile.Validation.MinQueuePerWorker > 0 {
		minQueueSize := profile.DrawPool.Workers * profile.Validation.MinQueuePerWorker
		if profile.DrawPool.QueueSize < minQueueSize {
			problems = append(problems, "draw_pool.queue_size must be >= draw_pool.workers * validation.min_queue_per_worker")
		}
	}

	return problems
}

func hashDrawWorkerProfile(profile DrawWorkerProfile) string {
	canonical := struct {
		Version    int                         `json:"version"`
		ProfileID  string                      `json:"profile_id"`
		DrawPool   DrawWorkerPoolProfile       `json:"draw_pool"`
		Validation DrawWorkerProfileValidation `json:"validation"`
	}{
		Version:    profile.Version,
		ProfileID:  profile.ProfileID,
		DrawPool:   profile.DrawPool,
		Validation: profile.Validation,
	}

	data, err := json.Marshal(canonical)
	if err != nil {
		return ""
	}

	sum := sha256.Sum256(data)

	return hex.EncodeToString(sum[:])
}
