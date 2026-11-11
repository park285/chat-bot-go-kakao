package session

import (
	"context"
	"slices"
	"sync"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2/memtypes"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

type commandRecordingClient struct {
	valkey.Client

	mu    sync.Mutex
	names []string
}

func (c *commandRecordingClient) Do(ctx context.Context, cmd valkey.Completed) valkey.ValkeyResult {
	c.record(cmd)

	return c.Client.Do(ctx, cmd)
}

func (c *commandRecordingClient) DoMulti(ctx context.Context, multi ...valkey.Completed) []valkey.ValkeyResult {
	c.record(multi...)

	return c.Client.DoMulti(ctx, multi...)
}

func (c *commandRecordingClient) record(commands ...valkey.Completed) {
	c.mu.Lock()
	defer c.mu.Unlock()

	for _, cmd := range commands {
		c.names = append(c.names, cmd.Commands()[0])
	}
}

func (c *commandRecordingClient) sawCommand(name string) bool {
	c.mu.Lock()
	defer c.mu.Unlock()

	return slices.Contains(c.names, name)
}

// 압축이 필요 없는 턴은 recent 리스트 본문을 내려받지 않아야 한다. 본문은 프롬프트 구성용 Load만 읽는다.
func TestMemoryV2AppendAndIdleCompactionChecksSkipRecentListRead(t *testing.T) {
	t.Parallel()

	client := &commandRecordingClient{Client: testutil.NewValkeyClient(t)}
	store := NewStore(client, time.Minute)

	store.memoryV2.defaultModel = unknownMemoryV2TestModel
	store.memoryV2.compactTimeout = 5 * time.Second
	store.memoryV2.contextWindows = memoryv2.NewContextWindowResolver(nil, 32000)

	generator := &stubMemoryV2PatchGenerator{
		patch: memtypes.Patch{PatchSchemaVersion: 1, MergeVersion: 1, SegmentSummary: testNoopSummary},
	}

	store.memoryV2.generator = generator

	const sid = "sid-no-bundle-read"

	seedMemoryV2Exchange(t, store, sid, 5000)

	if err := store.AppendTurnPairManagedIdempotent(t.Context(), sid, "room", "user", "질문", "답변", ai.TokenUsage{InputTokens: 5000, OutputTokens: 300}, unknownMemoryV2TestModel, "message:1"); err != nil {
		t.Fatalf("AppendTurnPairManagedIdempotent() error = %v", err)
	}

	if compacted, err := store.maybeCompactMemoryV2(t.Context(), sid); err != nil || compacted {
		t.Fatalf("maybeCompactMemoryV2() = (%v, %v), want (false, nil)", compacted, err)
	}

	if compacted, err := store.CompactBeforeGeneration(t.Context(), sid, "", "", unknownMemoryV2TestModel, 5000, false); err != nil || compacted {
		t.Fatalf("CompactBeforeGeneration() = (%v, %v), want (false, nil)", compacted, err)
	}

	if generator.calls != 0 {
		t.Fatalf("generator.calls = %d, want 0 below the compaction trigger", generator.calls)
	}

	if client.sawCommand("LRANGE") {
		t.Fatal("append or idle compaction check read the recent list")
	}

	loaded, err := store.Load(t.Context(), sid, "", "")
	if err != nil || len(loaded.Turns) != 4 {
		t.Fatalf("Load() = %d turns, %v; want 4 turns", len(loaded.Turns), err)
	}

	if !client.sawCommand("LRANGE") {
		t.Fatal("recorder did not see the Load recent list read; the assertion above would be vacuous")
	}
}
