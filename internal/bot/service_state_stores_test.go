package bot

import (
	"testing"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
)

func applyTestMemoryStores(opts *Options) {
	if opts.ObservedImageStore == nil {
		opts.ObservedImageStore = imageobserved.NewInMemoryStore()
	}

	if opts.DrawStateStore == nil {
		opts.DrawStateStore = draw.NewInMemoryStateStore()
	}

	if opts.ChatSummaryCursorStore == nil {
		opts.ChatSummaryCursorStore = chatstats.NewInMemoryCursorStore()
	}

	if opts.UserLocker == nil {
		opts.UserLocker = userlock.NewInMemoryLocker()
	}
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
		{"observed image store typed nil", func(o *Options) { o.ObservedImageStore = (*imageobserved.InMemoryStore)(nil) }},
	} {
		t.Run(entry.name, func(t *testing.T) {
			t.Parallel()

			replier := &stubReplier{}
			opts := &Options{MarkdownReplier: testMarkdownReplierAdapter{replier: replier}}
			applyTestWorkerOptions(opts)
			applyTestMemoryStores(opts)
			entry.removeStore(opts)

			service, err := NewService(&stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, replier,
				allowGuard{}, testMessages(t), testPrompts(t), nil, opts, nil)
			require.Nil(t, service)
			require.ErrorContains(t, err, "is required")
		})
	}
}
