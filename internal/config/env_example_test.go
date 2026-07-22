package config

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
	"time"

	json "github.com/park285/shared-go/pkg/json"
)

func TestEnvExampleWorkerProfileMeetsDefaultAskTimeoutBudget(t *testing.T) {
	t.Parallel()

	raw, err := os.ReadFile(filepath.Join("..", "..", ".env.example"))
	if err != nil {
		t.Fatalf("read .env.example: %v", err)
	}

	const prefix = "# CHATBOTGO_WORKER_PROFILE_JSON="

	var profileJSON string

	for line := range strings.SplitSeq(string(raw), "\n") {
		if profileJSON = strings.TrimPrefix(line, prefix); profileJSON != line {
			break
		}
	}

	if strings.TrimSpace(profileJSON) == "" {
		t.Fatal(".env.example worker profile JSON is missing")
	}

	var profile DrawWorkerProfile

	decoder := json.NewDecoder(strings.NewReader(profileJSON))
	decoder.DisallowUnknownFields()

	if err := decoder.Decode(&profile); err != nil {
		t.Fatalf("decode .env.example worker profile: %v", err)
	}

	minimum := minimumCommandAskJobTimeout(
		defaultCLIProxyStreamTimeout,
		time.Duration(profile.Command.CleanupTimeoutMS)*time.Millisecond,
	)
	actual := time.Duration(profile.Command.AskTimeoutMS) * time.Millisecond

	if actual < minimum {
		t.Fatalf(".env.example command ask timeout = %v, want >= %v", actual, minimum)
	}
}
