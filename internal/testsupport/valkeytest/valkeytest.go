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

	addr := strings.TrimSpace(os.Getenv(AddrEnv))
	if addr == "" {
		tb.Skipf("%s not set, skipping real Valkey test", AddrEnv)
	}

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{addr},
		DisableCache: true,
	})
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
