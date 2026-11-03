package app

import (
	"testing"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type testValkeyClientEnv struct {
	client  valkey.Client
	addr    string
	cleanup func()
}

func newTestValkeyClient(t *testing.T) testValkeyClientEnv {
	t.Helper()

	server := testutil.RunMiniredis(t)

	vc, err := valkey.NewClient(valkey.ClientOption{InitAddress: []string{server.Addr()}, DisableCache: true})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	return testValkeyClientEnv{
		client:  vc,
		addr:    server.Addr(),
		cleanup: func() { vc.Close(); server.Close() },
	}
}
