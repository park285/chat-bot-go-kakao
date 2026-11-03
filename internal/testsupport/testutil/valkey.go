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

// RunMiniredis는 DELIFEQ를 등록한 miniredis를 띄운다. Valkey 9.0의 DELIFEQ가 miniredis v2.40.0에는 없어
// 해제 경로를 지나가기만 하는 시험도 unknown command로 실패한다. 이 흉내는 호출 형태만 받아 주며 원자성과
// WRONGTYPE 같은 서버 의미는 보장하지 않으므로, 그 의미를 검증하는 시험은 valkeytest의 실제 Valkey를 쓴다.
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
