package bot

import (
	"context"
	"fmt"
	"log/slog"
	"slices"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/media"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/question"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/platform/ttlwindow"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func applyTestStateStores(t *testing.T, opts *Options) {
	t.Helper()

	if opts.ObservedImageStore == nil {
		opts.ObservedImageStore = newTestObservedStore(t)
	}

	if opts.DrawStateStore == nil {
		opts.DrawStateStore = &testDrawStateStore{}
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

	if opts.UsageRepository == nil {
		opts.UsageRepository = noopReplyOutbox{}
	}

	if opts.UsageRetention == nil {
		opts.UsageRetention = question.NewPruneRotation()
	}

	if opts.Catalog == nil {
		opts.Catalog = &stubCatalogForResolve{}

		if opts.MetadataRepo == nil {
			opts.MetadataRepo = &stubMetadataRepoForResolve{}
		}
	}
}

type noopReplyOutbox struct{}

func (noopReplyOutbox) Get(context.Context, string) (usage.DailyUsage, error) {
	return usage.DailyUsage{}, nil
}

func (noopReplyOutbox) LoadReply(context.Context, string) (usage.StagedReply, bool, error) {
	return usage.StagedReply{}, false, nil
}

func (noopReplyOutbox) StageReply(_ context.Context, staged usage.StagedReply) (usage.StagedReply, error) {
	return staged, nil
}

func (noopReplyOutbox) MarkReplyDelivered(context.Context, string) error { return nil }

func (noopReplyOutbox) ClearReply(context.Context, string) error { return nil }

func (noopReplyOutbox) BlockReply(context.Context, string) error { return nil }

type testObservedStore struct {
	mu      sync.Mutex
	records map[string][]media.ImageSource
}

func newTestObservedStore(t *testing.T) *testObservedStore {
	t.Helper()

	return &testObservedStore{records: make(map[string][]media.ImageSource)}
}

func (s *testObservedStore) StoreSources(_ context.Context, meta *types.MessageContext, sources []media.ImageSource) error {
	key, err := imageobserved.StoreKey(meta)
	if err != nil {
		return fmt.Errorf("resolve image fixture key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	s.records[key] = media.CloneImageSources(sources)

	return nil
}

func (s *testObservedStore) GetSources(_ context.Context, meta *types.MessageContext) ([]media.ImageSource, bool, error) {
	key, err := imageobserved.LookupKey(meta)
	if err != nil {
		return nil, false, fmt.Errorf("resolve image fixture key: %w", err)
	}

	s.mu.Lock()
	defer s.mu.Unlock()

	sources, found := s.records[key]

	return media.CloneImageSources(sources), found, nil
}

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
		{"usage repository", func(o *Options) { o.UsageRepository = nil }},
		{"usage repository typed nil", func(o *Options) { o.UsageRepository = (*usage.Repository)(nil) }},
		{"usage retention", func(o *Options) { o.UsageRetention = nil }},
		{"observed image store typed nil", func(o *Options) { o.ObservedImageStore = (*imageobserved.StateStore)(nil) }},
	} {
		t.Run(entry.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			opts := &Options{MarkdownReplier: testMarkdownReplierAdapter{replier: replier}, AnswerRenderer: identityAnswerRenderer}
			applyTestWorkerOptions(opts)
			applyTestStateStores(t, opts)
			applyStructuredOutputTestOptions(t, opts)
			entry.removeStore(opts)

			service, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
				allowGuard{}, testMessages(t), testPrompts(t), nil, opts, slog.New(slog.DiscardHandler))
			require.Nil(t, service)
			require.ErrorContains(t, err, strings.TrimSuffix(entry.name, " typed nil")+" is required")
		})
	}
}

func TestNewServiceRequiresSessionCatalog(t *testing.T) {
	t.Parallel()

	for name, catalog := range map[string]sessioncmd.Catalog{
		"nil":       nil,
		"typed nil": (*session.StateSessionCatalog)(nil),
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			opts := &Options{MarkdownReplier: testMarkdownReplierAdapter{replier: replier}, AnswerRenderer: identityAnswerRenderer}
			applyTestWorkerOptions(opts)
			applyTestStateStores(t, opts)
			applyStructuredOutputTestOptions(t, opts)

			opts.Catalog = catalog

			service, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
				allowGuard{}, testMessages(t), testPrompts(t), nil, opts, slog.New(slog.DiscardHandler))
			if service != nil {
				require.NoError(t, service.Close())
			}

			require.Nil(t, service)
			require.ErrorContains(t, err, "session catalog is required")
		})
	}
}

func TestNewServiceRejectsNilLogger(t *testing.T) {
	t.Parallel()

	replier := &stubReplier{}
	opts := &Options{MarkdownReplier: testMarkdownReplierAdapter{replier: replier}, AnswerRenderer: identityAnswerRenderer}
	applyTestWorkerOptions(opts)
	applyTestStateStores(t, opts)
	applyStructuredOutputTestOptions(t, opts)

	service, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
		allowGuard{}, testMessages(t), testPrompts(t), nil, opts, nil)
	if service != nil {
		require.NoError(t, service.Close())
	}

	require.Nil(t, service)
	require.ErrorContains(t, err, "must not be nil")
}

type testDrawScope struct {
	room, user, thread string
}

type testDrawStateStore struct {
	mu     sync.Mutex
	states map[testDrawScope]draw.ImageState
}

func (s *testDrawStateStore) Store(_ context.Context, state *draw.ImageState, meta *types.MessageContext) error {
	s.mu.Lock()
	defer s.mu.Unlock()

	if s.states == nil {
		s.states = make(map[testDrawScope]draw.ImageState)
	}

	stored := *state

	stored.Image.Data = slices.Clone(state.Image.Data)
	s.states[testDrawScope{meta.RoomID, meta.UserID, meta.ThreadID}] = stored

	return nil
}

func (s *testDrawStateStore) Get(_ context.Context, meta *types.MessageContext) (*draw.ImageState, bool, error) {
	s.mu.Lock()
	defer s.mu.Unlock()

	state, found := s.states[testDrawScope{meta.RoomID, meta.UserID, meta.ThreadID}]
	if !found {
		return nil, false, nil //nolint:nilnil // DrawStateStore 계약: bool=false가 미존재를 뜻한다.
	}

	state.Image.Data = slices.Clone(state.Image.Data)

	return &state, true, nil
}

func applyBubbleStateStores(opts *Options) {
	opts.ObservedImageStore = &testObservedStore{records: make(map[string][]media.ImageSource)}
	opts.DrawStateStore = &testDrawStateStore{}
	opts.TTLWindows = &bubbleTTLWindows{}
}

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
		"generation timeout":         func(o *Options) { o.GenerationTimeout = -time.Second },
		"session append timeout":     func(o *Options) { o.SessionAppendTimeout = -time.Second },
		"usage retention days":       func(o *Options) { o.AIUsageRetentionDays = -1 },
		"stream notify first delay":  func(o *Options) { o.StreamNotifyFirstDelay = 0 },
		"stream notify second delay": func(o *Options) { o.StreamNotifySecondDelay = 0 },
		"session max count":          func(o *Options) { o.SessionMaxCount = 0 },
		"session max list size":      func(o *Options) { o.SessionMaxListSize = 0 },
		"session max pinned":         func(o *Options) { o.SessionMaxPinned = 0 },
	} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			opts := &Options{MarkdownReplier: testMarkdownReplierAdapter{replier: replier}}
			applyTestWorkerOptions(opts)
			applyTestStateStores(t, opts)
			mutate(opts)

			service, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
				allowGuard{}, testMessages(t), testPrompts(t), nil, opts, slog.New(slog.DiscardHandler))
			require.Nil(t, service)
			require.ErrorContains(t, err, "must be positive")
		})
	}
}
