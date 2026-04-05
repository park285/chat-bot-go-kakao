package session

import (
	"testing"
)

// Lua 스크립트 상수가 비어있지 않은지 확인하는 기본 검증이다.
// 실제 Lua 동작은 통합 테스트에서 miniredis로 검증한다.

func TestLuaAppendTurnPairNotEmpty(t *testing.T) {
	t.Parallel()

	if luaAppendTurnPair == "" {
		t.Fatal("luaAppendTurnPair is empty")
	}
}

func TestLuaMigrateLegacySessionNotEmpty(t *testing.T) {
	t.Parallel()

	if luaMigrateLegacySession == "" {
		t.Fatal("luaMigrateLegacySession is empty")
	}
}
