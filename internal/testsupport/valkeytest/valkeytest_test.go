package valkeytest

import (
	"errors"
	"strings"
	"testing"
)

func TestValidateOwnership(t *testing.T) {
	t.Run("rejects missing proof", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "")
		t.Setenv(allowExternalTestValkeyEnv, "")

		err := validateOwnership("", errors.New("valkey nil message"))
		if err == nil || !strings.Contains(err.Error(), "unproven Valkey ownership") {
			t.Fatalf("validateOwnership() error = %v, want unproven ownership", err)
		}
	})

	t.Run("allows explicit disposable external server", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "")
		t.Setenv(allowExternalTestValkeyEnv, "true")

		if err := validateOwnership("", errors.New("valkey nil message")); err != nil {
			t.Fatalf("validateOwnership() error = %v, want nil", err)
		}
	})

	t.Run("accepts matching sentinel", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "owner-token")
		t.Setenv(allowExternalTestValkeyEnv, "")

		if err := validateOwnership("owner-token", nil); err != nil {
			t.Fatalf("validateOwnership() error = %v, want nil", err)
		}
	})

	t.Run("rejects missing sentinel", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "owner-token")

		err := validateOwnership("", errors.New("valkey nil message"))
		if err == nil || !strings.Contains(err.Error(), "read ownership sentinel") {
			t.Fatalf("validateOwnership() error = %v, want sentinel read failure", err)
		}
	})

	t.Run("rejects another run's sentinel", func(t *testing.T) {
		t.Setenv(ownerTokenEnv, "owner-token")

		err := validateOwnership("other-token", nil)
		if err == nil || !strings.Contains(err.Error(), "sentinel mismatch") {
			t.Fatalf("validateOwnership() error = %v, want sentinel mismatch", err)
		}
	})
}
