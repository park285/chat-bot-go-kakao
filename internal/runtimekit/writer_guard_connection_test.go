package runtimekit

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

// 실제 응답을 유지하며 WATCH 적용 뒤의 취소·외부 변경 경계만 주입한다.
type writerWatchBoundaryClient struct {
	valkey.Client

	afterWatch func()
}

type writerWatchBoundaryConnection struct {
	valkey.DedicatedClient

	afterWatch func()
}

func (c *writerWatchBoundaryClient) Dedicated(fn func(valkey.DedicatedClient) error) error {
	return c.Client.Dedicated(func(connection valkey.DedicatedClient) error {
		return fn(&writerWatchBoundaryConnection{DedicatedClient: connection, afterWatch: c.afterWatch})
	})
}

func (c *writerWatchBoundaryConnection) Do(ctx context.Context, command valkey.Completed) valkey.ValkeyResult {
	watch := command.Commands()[0] == "WATCH"
	result := c.DedicatedClient.Do(ctx, command)

	if watch && result.Error() == nil {
		c.afterWatch()
	}

	return result
}

func TestWriterGuardCanceledWatchCannotInvalidateAnotherOwner(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)

	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress: []string{server.Addr()}, DisableCache: true, DisableRetry: true,
		ForceSingleClient: true, BlockingPoolSize: 1,
	})
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(client.Close)

	for _, key := range []string{"first-owner", "second-owner"} {
		if err := server.Set(key, "owner"); err != nil {
			t.Fatal(err)
		}
	}

	firstContext, cancelFirst := context.WithCancel(context.WithoutCancel(t.Context()))

	defer cancelFirst()

	wrapped := &writerWatchBoundaryClient{Client: client, afterWatch: cancelFirst}
	first := &ValkeyWriterGuard{client: wrapped, key: "first-owner", token: "owner"}

	if err := first.casOwnedKey(firstContext, func(b valkey.Builder) valkey.Completed {
		return b.Del().Key("first-owner").Build()
	}); !errors.Is(err, context.Canceled) {
		t.Fatalf("canceled ownership operation: %v", err)
	}

	wrapped.afterWatch = func() {
		if err := server.Set("first-owner", "changed"); err != nil {
			t.Fatal(err)
		}
	}

	secondContext, cancelSecond := context.WithTimeout(t.Context(), time.Second)

	defer cancelSecond()

	second := &ValkeyWriterGuard{client: wrapped, key: "second-owner", token: "owner"}
	if err := second.casOwnedKey(secondContext, func(b valkey.Builder) valkey.Completed {
		return b.Del().Key("second-owner").Build()
	}); err != nil {
		t.Fatalf("unchanged owner was invalidated by an abandoned WATCH: %v", err)
	}

	if server.Exists("second-owner") {
		t.Fatal("confirmed second owner was not released")
	}
}
