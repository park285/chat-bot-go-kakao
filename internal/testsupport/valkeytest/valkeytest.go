// Package valkeytest는 실제 Valkey 서버가 필요한 시험의 접속을 제공한다.
// miniredis가 지원하지 않는 Valkey 명령(DELIFEQ, SET IFEQ)의 서버 의미를 검증할 때 쓴다.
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

// AddrEnv는 시험용 Valkey 주소(host:port)를 담는 환경변수이며, 일회용 서버를 띄우는 ephemeral-valkey.sh가 채운다.
const AddrEnv = "TEST_VALKEY_ADDR"

const (
	ownerTokenEnv              = "TEST_VALKEY_OWNER_TOKEN" //nolint:gosec // 환경변수 이름이며 자격 증명 값이 아니다.
	allowExternalTestValkeyEnv = "ALLOW_EXTERNAL_TEST_VALKEY"
	// DB 0에 있는 이 key의 이름은 ephemeral-valkey.sh의 VALKEY_TEST_OWNER_SENTINEL_KEY와 같아야 한다.
	ownerSentinelKey = "ci:ephemeral-valkey:owner-token"
)

// NewClient는 TEST_VALKEY_ADDR의 Valkey에 접속한다. 값이 없으면 시험을 건너뛰고, 일회용 서버임을 확인하지 못하면 실패한다.
// 여러 시험과 패키지가 같은 서버를 함께 쓰므로 key는 Key로 시험마다 따로 만든다.
func NewClient(tb testing.TB) valkey.Client {
	tb.Helper()

	return connect(tb, valkey.ClientOption{})
}

// NewExclusiveDBClient는 고정 key 이름을 쓰는 시험을 위해 논리 DB db를 비우고 접속하며, 시험이 끝나면 다시 비운다.
// 패키지마다 DB 0이 아닌 전용 db 번호를 고르고, 같은 db를 쓰는 시험은 병렬로 돌리지 않는다.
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

// requireOwnedServer는 FLUSHDB·고정 key 쓰기 전에 소유 토큰이나 ALLOW_EXTERNAL_TEST_VALKEY=true로 일회용 서버임을 확인한다.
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

// Key는 base 뒤에 시험 이름과 무작위 접미사를 붙여 시험끼리 겹치지 않는 key를 만든다.
func Key(tb testing.TB, base string) string {
	tb.Helper()

	return base + ":" + tb.Name() + ":" + rand.Text()
}
