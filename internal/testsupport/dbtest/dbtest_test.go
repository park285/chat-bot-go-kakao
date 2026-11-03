package dbtest

import (
	"errors"
	"regexp"
	"strings"
	"testing"
)

func TestValidateAdminOwnership(t *testing.T) {
	t.Run("rejects missing proof", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "")
		t.Setenv(allowExternalTestDBEnv, "")

		err := validateAdminOwnership("", errors.New("sentinel missing"))
		if err == nil || !strings.Contains(err.Error(), "unproven database ownership") {
			t.Fatalf("validateAdminOwnership() error = %v, want unproven ownership", err)
		}
	})

	t.Run("allows explicit disposable external server", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "")
		t.Setenv(allowExternalTestDBEnv, "true")

		if err := validateAdminOwnership("", errors.New("sentinel missing")); err != nil {
			t.Fatalf("validateAdminOwnership() error = %v, want nil", err)
		}
	})

	t.Run("accepts matching sentinel", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "owner-token")
		t.Setenv(allowExternalTestDBEnv, "")

		if err := validateAdminOwnership("owner-token", nil); err != nil {
			t.Fatalf("validateAdminOwnership() error = %v, want nil", err)
		}
	})

	t.Run("rejects missing sentinel", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "owner-token")

		err := validateAdminOwnership("", errors.New("relation does not exist"))
		if err == nil || !strings.Contains(err.Error(), "read ownership sentinel") {
			t.Fatalf("validateAdminOwnership() error = %v, want sentinel read failure", err)
		}
	})

	t.Run("rejects mismatched sentinel", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "owner-token")

		err := validateAdminOwnership("other-token", nil)
		if err == nil || !strings.Contains(err.Error(), "sentinel mismatch") {
			t.Fatalf("validateAdminOwnership() error = %v, want sentinel mismatch", err)
		}
	})
}

var uniqueDatabaseNamePattern = regexp.MustCompile(`^migration_test_case_[0-9a-f]{8}$`)

func TestUniqueDatabaseName(t *testing.T) {
	first := UniqueDatabaseName(t, "Migration Test/Case")
	second := UniqueDatabaseName(t, "Migration Test/Case")

	if !uniqueDatabaseNamePattern.MatchString(first) || !uniqueDatabaseNamePattern.MatchString(second) {
		t.Fatalf("UniqueDatabaseName() = %q, %q, want sanitized prefix and random suffix", first, second)
	}

	if first == second {
		t.Fatalf("UniqueDatabaseName() returned duplicate %q", first)
	}

	longName := UniqueDatabaseName(t, strings.Repeat("a", 80))
	if len(longName) > 63 {
		t.Fatalf("UniqueDatabaseName() length = %d, want <= 63", len(longName))
	}
}

// TestSchemaSnapshotControlCharacters는 정의 안의 제어문자가 이스케이프되어 객체 하나가 한 줄로 남는지,
// 이스케이프 목록 밖의 제어문자는 golden에 조용히 들어가지 않고 실패하는지 확인한다.
func TestSchemaSnapshotControlCharacters(t *testing.T) {
	dsn := RequireDSN(t)
	ctx := t.Context()
	pool := NewTempDB(t, dsn, t.Name())

	// 0038·0041의 btrim(resolved_by, E' \t\n\r\f\013')와 같은 문자 집합에 역슬래시를 더한다.
	if _, err := pool.Exec(ctx, `CREATE TABLE escape_probe (v text CONSTRAINT escape_probe_trim CHECK (v = btrim(v, E'\\ \t\n\r\f\013')))`); err != nil {
		t.Fatalf("create escape probe: %v", err)
	}

	got, err := SchemaSnapshot(ctx, pool)
	if err != nil {
		t.Fatalf("SchemaSnapshot() error = %v", err)
	}

	const wantEscaped = `escape_probe.escape_probe_trim CHECK ((v = btrim(v, '\\ \t\n\r\f\v'::text)))`

	if !strings.Contains(got, "\n"+wantEscaped+"\n") {
		t.Fatalf("SchemaSnapshot() missing escaped constraint line %q\n%s", wantEscaped, got)
	}

	if _, execErr := pool.Exec(ctx, `ALTER TABLE escape_probe ADD CONSTRAINT escape_probe_esc CHECK (v <> E'\033')`); execErr != nil {
		t.Fatalf("add escape probe constraint: %v", execErr)
	}

	_, err = SchemaSnapshot(ctx, pool)
	if err == nil || !strings.Contains(err.Error(), "unescaped control character") || !strings.Contains(err.Error(), "escape_probe_esc") {
		t.Fatalf("SchemaSnapshot() error = %v, want unescaped control character naming escape_probe_esc", err)
	}
}
