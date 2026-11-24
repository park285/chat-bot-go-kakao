package runtimekit

import (
	"context"
	"errors"
	"testing"
	"testing/synctest"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

func TestWriterGuard_RenewPanic_bb0c9786(t *testing.T) {
	t.Parallel()

	synctest.Test(t, func(t *testing.T) {
		guard, _ := newScriptedWriterGuard(3*time.Second, func(context.Context) renewResult {
			panic("renew panic")
		})

		go panicguard.Run(nil, goroutinelog.Contract, "postgres_writer_guard_renew", func() {
			guard.renewLoop(t.Context(), time.Now().Add(guard.ttl/3))
		})

		<-guard.Lost()

		if err := guard.Err(); !errors.Is(err, ErrWriterGuardLost) {
			t.Fatalf("Err() = %v, want %v after renew panic", err, ErrWriterGuardLost)
		}

		<-guard.Done()
	})
}
