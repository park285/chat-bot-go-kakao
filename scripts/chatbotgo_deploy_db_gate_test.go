package scripts

import (
	"os"
	"path/filepath"
	"strings"
	"testing"
)

func TestChatbotgoRedeployOrdersSchemaMigrationSafely(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)
	if !strings.HasPrefix(content, "#!/usr/bin/env bash\nset -euo pipefail\n") {
		t.Fatal("redeploy must exit before infra mutation when stopping the old bot fails")
	}

	infraGuard := `guard_postgres_image_transition`
	stop := `compose stop bot-chatbotgo`
	infraUp := `infra_compose up -d valkey postgres`
	valkeyHealthy := `wait_for_infra_service_healthy valkey`
	postgresHealthy := `wait_for_infra_service_healthy postgres`
	migration := `compose run --rm --no-deps --entrypoint /app/db-migrate bot-chatbotgo`
	start := `compose up -d --force-recreate bot-chatbotgo`

	for _, fragment := range []string{
		infraGuard,
		stop,
		infraUp,
		valkeyHealthy,
		postgresHealthy,
		migration,
		start,
	} {
		if !strings.Contains(content, fragment) {
			t.Fatalf("chatbotgo-redeploy.sh missing deploy ordering fragment %q", fragment)
		}
	}

	infraGuardIndex := strings.LastIndex(content, infraGuard)
	stopIndex := strings.Index(content, stop)
	infraUpIndex := strings.Index(content, infraUp)
	valkeyHealthyIndex := strings.Index(content, valkeyHealthy)
	postgresHealthyIndex := strings.Index(content, postgresHealthy)
	migrationIndex := strings.Index(content, migration)
	startIndex := strings.Index(content, start)

	if infraGuardIndex >= stopIndex ||
		stopIndex >= infraUpIndex ||
		infraUpIndex >= valkeyHealthyIndex ||
		valkeyHealthyIndex >= postgresHealthyIndex ||
		postgresHealthyIndex >= migrationIndex ||
		migrationIndex >= startIndex {
		t.Fatal("redeploy must preflight the infra transition, stop the old bot before infra mutation, wait for infra, migrate, then start the new bot")
	}
}

func TestChatbotgoRedeployPreflightsSecretFilesBeforeStoppingBot(t *testing.T) {
	data, err := os.ReadFile(filepath.Join(repoRoot(t), "scripts", "chatbotgo-redeploy.sh"))
	if err != nil {
		t.Fatalf("ReadFile chatbotgo-redeploy.sh error = %v", err)
	}

	content := string(data)
	preflight := "\nrequire_runtime_secret_files "
	stop := "compose stop bot-chatbotgo"
	build := "compose build bot-chatbotgo"

	preflightIndex := strings.Index(content, preflight)
	if preflightIndex < 0 {
		t.Fatal("chatbotgo-redeploy.sh must run require_runtime_secret_files before mutating the stack")
	}

	stopIndex := strings.Index(content, stop)
	buildIndex := strings.Index(content, build)

	if preflightIndex >= stopIndex || preflightIndex >= buildIndex {
		t.Fatal("secret file preflight must run before the bot is stopped and before images are built, so a missing OpenBao render cannot strand the bot")
	}
}
