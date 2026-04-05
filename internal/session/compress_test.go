package session

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/alicebob/miniredis/v2"
	"github.com/valkey-io/valkey-go"
)

const (
	testRoom   = "test-room"
	testThread = "test-thread"
	testUser   = "test-user"
)

func testScope() string { return compressScope(testRoom, testThread, testUser) }

func TestCompressorMaybeCompressBelowThreshold(t *testing.T) {
	t.Parallel()

	gen := &stubCompressionGenerator{}
	compressor, _ := newTestCompressor(t, gen)
	turns := testTurns(4) // 2쌍 ≤ threshold(2쌍) → 압축 안 함

	got, compressed, err := compressor.MaybeCompress(t.Context(), testRoom, testThread, testUser, turns)
	if err != nil {
		t.Fatalf("MaybeCompress() error = %v", err)
	}

	if compressed {
		t.Fatalf("MaybeCompress() compressed = true, want false")
	}

	if got.Summary != "" {
		t.Fatalf("MaybeCompress() summary = %q, want empty", got.Summary)
	}

	assertTurnsEqual(t, got.Turns, turns)

	if gen.calls != 0 {
		t.Fatalf("generator calls = %d, want 0", gen.calls)
	}
}

func TestCompressorMaybeCompressUsesCachedSummary(t *testing.T) {
	t.Parallel()

	gen := &stubCompressionGenerator{}
	compressor, client := newTestCompressor(t, gen)
	turns := testTurns(10) // 5쌍 > threshold(2쌍) → 압축 시도
	ctx := t.Context()
	scope := testScope()
	wantSummary := "이 대화는 캐시된 요약으로 처리되어야 하는 충분히 긴 요약입니다."

	setValkeyString(t, client, summaryCacheKey(scope), wantSummary, 0)

	got, compressed, err := compressor.MaybeCompress(ctx, testRoom, testThread, testUser, turns)
	if err != nil {
		t.Fatalf("MaybeCompress() error = %v", err)
	}

	if !compressed {
		t.Fatalf("MaybeCompress() compressed = false, want true")
	}

	if got.Summary != wantSummary {
		t.Fatalf("MaybeCompress() summary = %q, want %q", got.Summary, wantSummary)
	}

	// recentTurns=2 → 2쌍(4 turns) 유지
	wantRecent := turns[len(turns)-4:]
	assertTurnsEqual(t, got.Turns, wantRecent)

	if gen.calls != 0 {
		t.Fatalf("generator calls = %d, want 0", gen.calls)
	}
}

func TestCompressorMaybeCompressSuccess(t *testing.T) {
	t.Parallel()

	gen := &stubCompressionGenerator{
		result: "사용자는 세션 압축 구현과 검증 절차를 논의했고, 최근 맥락만 남겨 이어서 답변받기를 원했다.",
	}
	compressor, client := newTestCompressor(t, gen)
	turns := testTurns(10) // 5쌍 > threshold(2쌍)
	ctx := t.Context()
	scope := testScope()

	// 세션 데이터 키에 TTL 설정 (summary TTL 정렬 검증용)
	setValkeyString(t, client, sessionKey(testRoom, testThread, testUser), "placeholder", 2*time.Minute)
	setValkeyString(t, client, revisionKey(scope), "7", 2*time.Minute)

	got, compressed, err := compressor.MaybeCompress(ctx, testRoom, testThread, testUser, turns)
	if err != nil {
		t.Fatalf("MaybeCompress() error = %v", err)
	}

	if !compressed {
		t.Fatalf("MaybeCompress() compressed = false, want true")
	}

	if got.Summary != gen.result {
		t.Fatalf("MaybeCompress() summary = %q, want %q", got.Summary, gen.result)
	}

	// recentTurns=2 → 2쌍(4 turns) 유지
	wantRecent := turns[len(turns)-4:]
	assertTurnsEqual(t, got.Turns, wantRecent)

	if gen.calls != 1 {
		t.Fatalf("generator calls = %d, want 1", gen.calls)
	}

	// 압축 대상은 전체 10 - 최근 4 = 6 turns + system prompt 1 = 7 messages
	wantMsgCount := 1 + (len(turns) - 4)
	if len(gen.lastReq.Messages) != wantMsgCount {
		t.Fatalf("len(generator messages) = %d, want %d", len(gen.lastReq.Messages), wantMsgCount)
	}

	if gen.lastReq.Messages[0].Role != "system" {
		t.Fatalf("generator system role = %q, want %q", gen.lastReq.Messages[0].Role, "system")
	}

	savedSummary := getValkeyString(t, client, summaryCacheKey(scope))
	if savedSummary != gen.result {
		t.Fatalf("cached summary = %q, want %q", savedSummary, gen.result)
	}

	ttl := getPTTL(t, client, summaryCacheKey(scope))
	if ttl <= 0 {
		t.Fatalf("summary cache ttl = %v, want > 0", ttl)
	}

	if keyExists(t, client, compressionLockKey(scope)) {
		t.Fatalf("compression lock still exists")
	}
}

func TestCompressorMaybeCompressLockContention(t *testing.T) {
	t.Parallel()

	gen := &stubCompressionGenerator{}
	compressor, client := newTestCompressor(t, gen)
	turns := testTurns(10)
	ctx := t.Context()
	scope := testScope()

	setValkeyString(t, client, compressionLockKey(scope), "busy", 30*time.Second)

	got, compressed, err := compressor.MaybeCompress(ctx, testRoom, testThread, testUser, turns)
	if err != nil {
		t.Fatalf("MaybeCompress() error = %v", err)
	}

	if compressed {
		t.Fatalf("MaybeCompress() compressed = true, want false")
	}

	assertTurnsEqual(t, got.Turns, turns)

	if gen.calls != 0 {
		t.Fatalf("generator calls = %d, want 0", gen.calls)
	}
}

func TestCompressorMaybeCompressRevisionMismatch(t *testing.T) {
	t.Parallel()

	scope := testScope()
	gen := &stubCompressionGenerator{
		result: "이 요약은 revision 변경 때문에 저장되면 안 되는 충분히 긴 요약입니다.",
	}
	compressor, client := newTestCompressor(t, gen)
	turns := testTurns(10)
	ctx := t.Context()

	setValkeyString(t, client, sessionKey(testRoom, testThread, testUser), "placeholder", time.Minute)
	setValkeyString(t, client, revisionKey(scope), "1", time.Minute)

	// LLM 호출 중 revision이 변경되는 시나리오
	gen.completeHook = func(ctx context.Context) error {
		setValkeyString(t, client, revisionKey(scope), "2", time.Minute)
		return nil
	}

	got, compressed, err := compressor.MaybeCompress(ctx, testRoom, testThread, testUser, turns)
	if err != nil {
		t.Fatalf("MaybeCompress() error = %v", err)
	}

	if compressed {
		t.Fatalf("MaybeCompress() compressed = true, want false")
	}

	assertTurnsEqual(t, got.Turns, turns)

	if keyExists(t, client, summaryCacheKey(scope)) {
		t.Fatalf("summary cache should not be written on revision mismatch")
	}
}

func TestCompressorMaybeCompressShortSummaryFallback(t *testing.T) {
	t.Parallel()

	gen := &stubCompressionGenerator{result: "너무 짧음"}
	compressor, client := newTestCompressor(t, gen)
	turns := testTurns(10)
	ctx := t.Context()
	scope := testScope()

	setValkeyString(t, client, sessionKey(testRoom, testThread, testUser), "placeholder", time.Minute)

	got, compressed, err := compressor.MaybeCompress(ctx, testRoom, testThread, testUser, turns)
	if err != nil {
		t.Fatalf("MaybeCompress() error = %v", err)
	}

	if compressed {
		t.Fatalf("MaybeCompress() compressed = true, want false")
	}

	assertTurnsEqual(t, got.Turns, turns)

	if keyExists(t, client, summaryCacheKey(scope)) {
		t.Fatalf("summary cache should not be written for invalid summary")
	}
}

func TestCompressorMaybeCompressGeneratorErrorFallback(t *testing.T) {
	t.Parallel()

	gen := &stubCompressionGenerator{err: errors.New("generator failed")}
	compressor, client := newTestCompressor(t, gen)
	turns := testTurns(10)
	ctx := t.Context()
	scope := testScope()

	setValkeyString(t, client, sessionKey(testRoom, testThread, testUser), "placeholder", time.Minute)

	got, compressed, err := compressor.MaybeCompress(ctx, testRoom, testThread, testUser, turns)
	if err != nil {
		t.Fatalf("MaybeCompress() error = %v", err)
	}

	if compressed {
		t.Fatalf("MaybeCompress() compressed = true, want false")
	}

	assertTurnsEqual(t, got.Turns, turns)

	if keyExists(t, client, summaryCacheKey(scope)) {
		t.Fatalf("summary cache should not be written for generator error")
	}
}

func TestAppendTurnPairIncrementsRevisionAndDeletesSummary(t *testing.T) {
	t.Parallel()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	store := NewStore(client, 24*time.Hour, 30)
	scope := compressScope(testRoom, testThread, testUser)

	// summary 캐시를 미리 설정
	setValkeyString(t, client, summaryCacheKey(scope), "old summary", 0)

	if err := store.AppendTurnPair(t.Context(), testRoom, testThread, testUser, "hello", "world"); err != nil {
		t.Fatalf("AppendTurnPair() error = %v", err)
	}

	// revision이 1로 증가했는지 확인
	rev := getValkeyString(t, client, revisionKey(scope))
	if rev != "1" {
		t.Fatalf("revision = %q, want %q", rev, "1")
	}

	// summary 캐시가 삭제되었는지 확인
	if keyExists(t, client, summaryCacheKey(scope)) {
		t.Fatalf("summary cache should be deleted after AppendTurnPair")
	}
}

func newTestCompressor(t *testing.T, gen *stubCompressionGenerator) (*Compressor, valkey.Client) {
	t.Helper()

	server := miniredis.RunT(t)
	client, err := valkey.NewClient(valkey.ClientOption{
		InitAddress:  []string{server.Addr()},
		DisableCache: true,
	})
	if err != nil {
		t.Fatalf("NewClient() error = %v", err)
	}

	t.Cleanup(client.Close)

	return NewCompressor(client, gen, 2, 2, time.Second), client
}

type stubCompressionGenerator struct {
	result       string
	err          error
	calls        int
	lastReq      CompletionRequest
	completeHook func(ctx context.Context) error
}

func (s *stubCompressionGenerator) Complete(ctx context.Context, req CompletionRequest) (string, error) {
	s.calls++
	s.lastReq = req

	if s.completeHook != nil {
		if err := s.completeHook(ctx); err != nil {
			return "", err
		}
	}

	if s.err != nil {
		return "", s.err
	}

	return s.result, nil
}

func testTurns(count int) []Turn {
	turns := make([]Turn, 0, count)
	now := time.Now().UTC()

	for i := range count {
		role := "user"
		if i%2 == 1 {
			role = "assistant"
		}

		turns = append(turns, Turn{
			Role:      role,
			Content:   role + " message " + time.Duration(i+1).String(),
			CreatedAt: now.Add(time.Duration(i) * time.Second),
		})
	}

	return turns
}

func setValkeyString(t *testing.T, client valkey.Client, key, value string, ttl time.Duration) {
	t.Helper()

	builder := client.B().Set().Key(key).Value(value)
	if ttl > 0 {
		if err := client.Do(t.Context(), builder.Px(ttl).Build()).Error(); err != nil {
			t.Fatalf("SET %q error = %v", key, err)
		}

		return
	}

	if err := client.Do(t.Context(), builder.Build()).Error(); err != nil {
		t.Fatalf("SET %q error = %v", key, err)
	}
}

func getValkeyString(t *testing.T, client valkey.Client, key string) string {
	t.Helper()

	resp := client.Do(t.Context(), client.B().Get().Key(key).Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("GET %q error = %v", key, err)
	}

	value, err := resp.ToString()
	if err != nil {
		t.Fatalf("GET %q string error = %v", key, err)
	}

	return value
}

func getPTTL(t *testing.T, client valkey.Client, key string) time.Duration {
	t.Helper()

	resp := client.Do(t.Context(), client.B().Pttl().Key(key).Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("PTTL %q error = %v", key, err)
	}

	ms, err := resp.AsInt64()
	if err != nil {
		t.Fatalf("PTTL %q decode error = %v", key, err)
	}

	return time.Duration(ms) * time.Millisecond
}

func keyExists(t *testing.T, client valkey.Client, key string) bool {
	t.Helper()

	resp := client.Do(t.Context(), client.B().Exists().Key(key).Build())
	if err := resp.Error(); err != nil {
		t.Fatalf("EXISTS %q error = %v", key, err)
	}

	n, err := resp.AsInt64()
	if err != nil {
		t.Fatalf("EXISTS %q decode error = %v", key, err)
	}

	return n == 1
}

func assertTurnsEqual(t *testing.T, got, want []Turn) {
	t.Helper()

	if len(got) != len(want) {
		t.Fatalf("len(turns) = %d, want %d", len(got), len(want))
	}

	for i := range want {
		if got[i].Role != want[i].Role || got[i].Content != want[i].Content || !got[i].CreatedAt.Equal(want[i].CreatedAt) {
			t.Fatalf("turns[%d] = %#v, want %#v", i, got[i], want[i])
		}
	}
}
