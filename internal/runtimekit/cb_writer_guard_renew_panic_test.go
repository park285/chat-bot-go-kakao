package runtimekit

import (
	"context"
	"errors"
	"testing"
	"testing/synctest"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

func TestWriterGuard_RenewPanic_bb0c9786(t *testing.T) {
	t.Parallel()

	script := newRenewScript(t)

	synctest.Test(t, func(t *testing.T) {
		guard, _ := newScriptedWriterGuard(script, 3*time.Second, func(context.Context) valkey.ValkeyResult {
			panic("renew panic")
		})

		go panicguard.Run(nil, goroutinelog.Contract, "valkey_writer_guard_renew", func() {
			guard.renewLoop(t.Context())
		})

		<-guard.Lost()

		if err := guard.Err(); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Err() = %v, want %v after renew panic", err, ErrWriterGuardLost)
		}

		<-guard.Done()
	})
}
