package main

import (
	"strings"
	"testing"
)

// migration timeout env는 파싱 실패나 0 이하 값을 기본값으로 대체하지 않고 DB 연결 전에 실패해야 한다.
func TestRunRejectsInvalidMigrationTimeoutEnv(t *testing.T) {
	keys := []string{
		"DB_MIGRATE_COMMAND_TIMEOUT",
		"DB_MIGRATE_ADVISORY_LOCK_TIMEOUT",
		"DB_MIGRATE_LOCK_TIMEOUT",
		"DB_MIGRATE_STATEMENT_TIMEOUT",
	}

	for _, key := range keys {
		for _, value := range []string{"30sec", "0s", "-1s"} {
			t.Run(key+"="+value, func(t *testing.T) {
				t.Chdir(t.TempDir())
				// 연결 대상이 없으므로 timeout 검증을 건너뛰면 DATABASE_MIGRATION_URL 누락 오류로 끝난다.
				t.Setenv("DATABASE_MIGRATION_URL", "")
				t.Setenv(key, value)

				err := run(t.Context())
				if err == nil {
					t.Fatal("run() error = nil, want invalid timeout env error")
				}

				if want := "load " + key + ":"; !strings.Contains(err.Error(), want) {
					t.Fatalf("run() error = %v, want substring %q", err, want)
				}
			})
		}
	}
}
