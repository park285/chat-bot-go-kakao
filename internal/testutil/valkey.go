package testutil

import (
	"testing"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

func NewValkeyClient(tb testing.TB) valkey.Client {
	tb.Helper()

	server := miniredis.RunT(tb)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		tb.Fatalf("NewClient() error = %v", err)
	}

	tb.Cleanup(client.Close)

	return client
}
