package testutil

import (
	"errors"
	"testing"

	"github.com/alicebob/miniredis/v2"
	"github.com/alicebob/miniredis/v2/server"
	"github.com/valkey-io/valkey-go"
)

func NewValkeyClient(tb testing.TB) valkey.Client {
	tb.Helper()

	mini := RunMiniredis(tb)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{mini.Addr()},
		DisableCache: true,
	})
	if err != nil {
		tb.Fatalf("NewClient() error = %v", err)
	}

	tb.Cleanup(client.Close)

	return client
}

func RunMiniredis(tb testing.TB) *miniredis.Miniredis {
	tb.Helper()

	mini := miniredis.RunT(tb)

	err := mini.Server().Register("DELIFEQ", func(peer *server.Peer, _ string, args []string) {
		if len(args) != 2 {
			peer.WriteError("ERR wrong number of arguments for 'delifeq' command")

			return
		}

		value, err := mini.Get(args[0])
		if errors.Is(err, miniredis.ErrWrongType) {
			peer.WriteError(miniredis.ErrWrongType.Error())

			return
		}

		if err != nil || value != args[1] {
			peer.WriteInt(0)

			return
		}

		mini.Del(args[0])
		peer.WriteInt(1)
	})
	if err != nil {
		tb.Fatalf("register DELIFEQ on miniredis: %v", err)
	}

	return mini
}
