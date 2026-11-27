package statedbtest

import (
	"context"
	"sync"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

func HoldWriter(ctx context.Context, tb testing.TB, db *statedb.DB) (func(), error) {
	tb.Helper()

	entered, release, done := make(chan struct{}), make(chan struct{}), make(chan error, 1)

	go func() {
		done <- statedb.Write(context.WithoutCancel(ctx), db, func(*statedb.Tx) error {
			close(entered)
			<-release

			return nil
		})
	}()

	select {
	case <-entered:
	case err := <-done:
		return nil, err
	}

	var once sync.Once

	return func() {
		once.Do(func() {
			close(release)

			if err := <-done; err != nil {
				tb.Errorf("held state writer transaction: %v", err)
			}
		})
	}, nil
}
