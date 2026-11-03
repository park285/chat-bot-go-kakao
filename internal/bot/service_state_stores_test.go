package bot

import (
	"context"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

// applyTestStateStores는 테스트마다 독립된 miniredis 위의 Valkey 관찰 이미지·그림 상태 저장소와
// 요약 cursor fake를 채운다. 운영 기동은 Valkey와 PostgreSQL 저장소만 쓴다.
func applyTestStateStores(t *testing.T, opts *Options) {
	t.Helper()

	if opts.ObservedImageStore == nil {
		opts.ObservedImageStore = newTestObservedStore(t)
	}

	if opts.DrawStateStore == nil {
		opts.DrawStateStore = draw.NewValkeyDrawStateStore(testutil.NewValkeyClient(t), 0, nil)
	}

	if opts.ChatSummaryCursorStore == nil {
		opts.ChatSummaryCursorStore = newFakeCursorStore()
	}

	if opts.UserLocker == nil {
		opts.UserLocker = userlock.NewInMemoryLocker()
	}

	if opts.TTLWindows == nil {
		opts.TTLWindows = ttlwindow.NewValkeyStore(testutil.NewValkeyClient(t))
	}
}

func newTestObservedStore(t *testing.T) *imageobserved.ValkeyStore {
	t.Helper()

	return imageobserved.NewValkeyStore(testutil.NewValkeyClient(t), 0, nil)
}

// fakeCursorStore는 요약 흐름 테스트용 map 저장소다.
type fakeCursorStore struct {
	mu      sync.Mutex
	cursors map[chatstats.Scope]int64
}

func newFakeCursorStore() *fakeCursorStore {
	return &fakeCursorStore{cursors: map[chatstats.Scope]int64{}}
}

func (s *fakeCursorStore) Load(_ context.Context, scope chatstats.Scope) (int64, bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	value, ok := s.cursors[chatstats.NormalizeScope(scope)]

	return value, ok, nil
}

func (s *fakeCursorStore) Store(_ context.Context, scope chatstats.Scope, cursor int64) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	scope = chatstats.NormalizeScope(scope)
	if current, ok := s.cursors[scope]; !ok || cursor > current {
		s.cursors[scope] = cursor
	}

	return nil
}

func (s *fakeCursorStore) Rebase(_ context.Context, scope chatstats.Scope, cursor int64) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	s.cursors[chatstats.NormalizeScope(scope)] = cursor

	return nil
}

func TestNewServiceRequiresAssembledStateStores(t *testing.T) {
	t.Parallel()

	for _, entry := range []struct {
		name        string
		removeStore func(*Options)
	}{
		{"observed image store", func(o *Options) { o.ObservedImageStore = nil }},
		{"draw state store", func(o *Options) { o.DrawStateStore = nil }},
		{"chat summary cursor store", func(o *Options) { o.ChatSummaryCursorStore = nil }},
		{"user locker", func(o *Options) { o.UserLocker = nil }},
		{"observed image store typed nil", func(o *Options) { o.ObservedImageStore = (*imageobserved.ValkeyStore)(nil) }},
	} {
		t.Run(entry.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			opts := &Options{MarkdownReplier: testMarkdownReplierAdapter{replier: replier}}
			applyTestWorkerOptions(opts)
			applyTestStateStores(t, opts)
			entry.removeStore(opts)

			service, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
				allowGuard{}, testMessages(t), testPrompts(t), nil, opts, nil)
			require.Nil(t, service)
			require.ErrorContains(t, err, "is required")
		})
	}
}

// bubbleObservedStore와 bubbleDrawStateStore는 synctest bubble 안의 잠금 수명 테스트용 빈 저장소다.
// 테스트용 miniredis의 네트워크 goroutine은 durable block이 아니어서 bubble 안에서 synctest.Wait를 끝내지 못한다.
type bubbleObservedStore struct{}

func (bubbleObservedStore) StoreSources(context.Context, *types.MessageContext, []media.ImageSource) error {
	return nil
}

func (bubbleObservedStore) GetSources(context.Context, *types.MessageContext) ([]media.ImageSource, bool, error) {
	return nil, false, nil
}

type bubbleDrawStateStore struct{}

func (bubbleDrawStateStore) Store(context.Context, *draw.ImageState, *types.MessageContext) error {
	return nil
}

func (bubbleDrawStateStore) Get(context.Context, *types.MessageContext) (*draw.ImageState, bool, error) {
	return nil, false, nil //nolint:nilnil // DrawStateStore 계약: bool=false가 미존재를 뜻한다.
}

func applyBubbleStateStores(opts *Options) {
	opts.ObservedImageStore = bubbleObservedStore{}
	opts.DrawStateStore = bubbleDrawStateStore{}
	opts.TTLWindows = &bubbleTTLWindows{}
}

// bubbleTTLWindows는 synctest bubble 안에서 쓰는 메모리 TTL 창이다. 만료는 bubble의 가짜 시간을 따른다.
type bubbleTTLWindows struct {
	mu      sync.Mutex
	windows map[string]bubbleTTLWindow
}

type bubbleTTLWindow struct {
	token string
	until time.Time
}

func (s *bubbleTTLWindows) Reserve(_ context.Context, key, token string, ttl time.Duration) (bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	now := time.Now()
	if window, ok := s.windows[key]; ok && now.Before(window.until) {
		return false, nil
	}

	if s.windows == nil {
		s.windows = make(map[string]bubbleTTLWindow)
	}

	s.windows[key] = bubbleTTLWindow{token: token, until: now.Add(ttl)}

	return true, nil
}

func (s *bubbleTTLWindows) Release(_ context.Context, key, token string) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	if window, ok := s.windows[key]; ok && window.token == token {
		delete(s.windows, key)
	}

	return nil
}

func TestNewServiceRejectsNonPositiveBudgets(t *testing.T) {
	t.Parallel()

	for name, mutate := range map[string]func(*Options){
		"generation timeout":     func(o *Options) { o.GenerationTimeout = -time.Second },
		"session append timeout": func(o *Options) { o.SessionAppendTimeout = -time.Second },
		"usage retention days":   func(o *Options) { o.AIUsageRetentionDays = -1 },
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			opts := &Options{MarkdownReplier: testMarkdownReplierAdapter{replier: replier}}
			applyTestWorkerOptions(opts)
			applyTestStateStores(t, opts)
			mutate(opts)

			service, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
				allowGuard{}, testMessages(t), testPrompts(t), nil, opts, nil)
			require.Nil(t, service)
			require.ErrorContains(t, err, "must be positive")
		})
	}
}
