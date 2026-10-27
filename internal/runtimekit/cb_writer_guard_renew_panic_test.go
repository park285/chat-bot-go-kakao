package runtimekit

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/park285/shared-go/v2/pkg/panicguard"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/goroutinelog"
)

func TestWriterGuard_RenewPanic_bb0c9786(t *testing.T) {
	t.Parallel()

	guard := &ValkeyWriterGuard{
		key:   defaultWriterGuardKey,
		token: "owner-1",
		// ttl/3이 renew tick과 attempt context 예산을 겸한다. 짧으면 CPU 경합 시 attempt가
		// 스케줄되기 전에 예산이 소진되어 panic 경로 대신 deadline 경로로 lost가 기록된다.
		ttl:  3 * time.Second,
		stop: make(chan struct{}),
		done: make(chan struct{}),
		lost: make(chan struct{}),
	}

	guard.renewOwnedKey = func(context.Context) error {
		panic("renew panic")
	}

	go panicguard.Run(nil, goroutinelog.Contract, "valkey_writer_guard_renew", func() {
		guard.renewLoop(t.Context())
	})

	select {
	case <-guard.Lost():
	case <-time.After(10 * time.Second):
		t.Fatal("renew panic did not mark the guard as lost; split-brain risk")
	}

	if err := guard.Err(); !errors.Is(err, ErrWriterGuardLost) {
		t.Fatalf("Err() = %v, want %v after renew panic", err, ErrWriterGuardLost)
	}

	select {
	case <-guard.Done():
	case <-time.After(10 * time.Second):
		t.Fatal("renew loop did not close done after panic")
	}
}
