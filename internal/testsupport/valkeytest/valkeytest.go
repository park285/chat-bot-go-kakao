// Package valkeytest는 실제 Valkey 서버가 필요한 시험의 접속을 제공한다.
// miniredis가 지원하지 않는 Valkey 명령(DELIFEQ, SET IFEQ)의 서버 의미를 검증할 때 쓴다.
package valkeytest

import (
	"crypto/rand"
	"os"
	"strings"
	"testing"

	"github.com/valkey-io/valkey-go"
)

// AddrEnv는 시험용 Valkey 주소(host:port)를 담는 환경변수다. 일회용 컨테이너를 띄우는 pre-push gate가 채운다.
const AddrEnv = "TEST_VALKEY_ADDR"

// NewClient는 TEST_VALKEY_ADDR의 Valkey에 접속한다. 값이 없으면 시험을 건너뛴다.
// 여러 시험과 패키지가 같은 서버를 함께 쓰므로 key는 Key로 시험마다 따로 만든다.
func NewClient(tb testing.TB) valkey.Client {
	tb.Helper()

	return connect(tb, valkey.ClientOption{})
}

// NewExclusiveDBClient는 key 이름을 시험마다 바꿀 수 없는 저장소를 위해 논리 DB db를 비운 뒤 그 DB에 접속한다.
// NewClient가 쓰는 DB 0이 아닌 패키지 전용 db를 고르고, 같은 db를 쓰는 시험은 병렬로 돌리지 않는다.
func NewExclusiveDBClient(tb testing.TB, db int) valkey.Client {
	tb.Helper()

	client := connect(tb, valkey.ClientOption{SelectDB: db, ForceSingleClient: true})
	if err := client.Do(tb.Context(), client.B().Flushdb().Build()).Error(); err != nil {
		tb.Fatalf("flush real Valkey db %d: %v", db, err)
	}

	return client
}

func connect(tb testing.TB, option valkey.ClientOption) valkey.Client {
	tb.Helper()

	addr := strings.TrimSpace(os.Getenv(AddrEnv))
	if addr == "" {
		tb.Skipf("%s not set, skipping real Valkey test", AddrEnv)
	}

	option.InitAddress = []string{addr}
	option.DisableCache = true

	client, err := valkey.NewClient(option)
	if err != nil {
		tb.Fatalf("connect real Valkey %s: %v", addr, err)
	}

	tb.Cleanup(client.Close)

	return client
}

// Key는 base 뒤에 시험 이름과 무작위 접미사를 붙여 시험끼리 겹치지 않는 key를 만든다.
func Key(tb testing.TB, base string) string {
	tb.Helper()

	return base + ":" + tb.Name() + ":" + rand.Text()
}
