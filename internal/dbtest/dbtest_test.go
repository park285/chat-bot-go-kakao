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

func TestUniqueDatabaseName(t *testing.T) {
	first := UniqueDatabaseName(t, "Migration Test/Case")
	second := UniqueDatabaseName(t, "Migration Test/Case")

	pattern := regexp.MustCompile(`^migration_test_case_[0-9a-f]{8}$`)
	if !pattern.MatchString(first) || !pattern.MatchString(second) {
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
