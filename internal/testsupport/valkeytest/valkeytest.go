package valkeytest

import (
	"context"
	"crypto/rand"
	"errors"
	"fmt"
	"os"
	"strings"
	"testing"

	"github.com/valkey-io/valkey-go"
)

const AddrEnv = "TEST_VALKEY_ADDR"

const (
	ownerTokenEnv              = "TEST_VALKEY_OWNER_TOKEN" //nolint:gosec // 환경변수 이름이며 자격 증명 값이 아니다.
	allowExternalTestValkeyEnv = "ALLOW_EXTERNAL_TEST_VALKEY"
	ownerSentinelKey           = "ci:ephemeral-valkey:owner-token"
)

func NewClient(tb testing.TB) valkey.Client {
	tb.Helper()

	return connect(tb, valkey.ClientOption{})
}

func NewExclusiveDBClient(tb testing.TB, db int) valkey.Client {
	tb.Helper()

	client := connect(tb, valkey.ClientOption{SelectDB: db, ForceSingleClient: true})
	if err := client.Do(tb.Context(), client.B().Flushdb().Build()).Error(); err != nil {
		tb.Fatalf("flush real Valkey db %d: %v", db, err)
	}

	tb.Cleanup(func() {
		if err := client.Do(context.WithoutCancel(tb.Context()), client.B().Flushdb().Build()).Error(); err != nil {
			tb.Errorf("flush real Valkey db %d after test: %v", db, err)
		}
	})

	return client
}

func connect(tb testing.TB, option valkey.ClientOption) valkey.Client {
	tb.Helper()

	addr := strings.TrimSpace(os.Getenv(AddrEnv))
	if addr == "" {
		tb.Skipf("%s not set, skipping real Valkey test", AddrEnv)
	}

	requireOwnedServer(tb, addr)

	client := open(tb, addr, option)
	tb.Cleanup(client.Close)

	return client
}

func requireOwnedServer(tb testing.TB, addr string) {
	tb.Helper()

	client := open(tb, addr, valkey.ClientOption{ForceSingleClient: true})
	defer client.Close()

	gotToken, readErr := client.Do(tb.Context(), client.B().Get().Key(ownerSentinelKey).Build()).ToString()
	if err := validateOwnership(gotToken, readErr); err != nil {
		tb.Fatal(err)
	}
}

func validateOwnership(gotToken string, readErr error) error {
	expectedToken := strings.TrimSpace(os.Getenv(ownerTokenEnv))
	if expectedToken == "" {
		if os.Getenv(allowExternalTestValkeyEnv) == "true" {
			return nil
		}

		return fmt.Errorf("valkeytest: unproven Valkey ownership; use scripts/ci/lib/ephemeral-valkey.sh or opt in to a dedicated disposable server with %s=true", allowExternalTestValkeyEnv)
	}

	if readErr != nil {
		return fmt.Errorf("valkeytest: read ownership sentinel: %w", readErr)
	}

	if gotToken != expectedToken {
		return errors.New("valkeytest: ownership sentinel mismatch")
	}

	return nil
}

func open(tb testing.TB, addr string, option valkey.ClientOption) valkey.Client {
	tb.Helper()

	option.InitAddress = []string{addr}
	option.DisableCache = true

	client, err := valkey.NewClient(option)
	if err != nil {
		tb.Fatalf("connect real Valkey %s: %v", addr, err)
	}

	return client
}

func Key(tb testing.TB, base string) string {
	tb.Helper()

	return base + ":" + tb.Name() + ":" + rand.Text()
}
