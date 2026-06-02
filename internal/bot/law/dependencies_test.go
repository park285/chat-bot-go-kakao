package law

import (
	"context"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
)

func TestMessageMeta_SessionKeyArgs(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name       string
		meta       *MessageMeta
		wantRoom   string
		wantThread string
		wantUser   string
	}{
		{
			name:     "nil_meta",
			meta:     nil,
			wantRoom: "", wantThread: "", wantUser: "",
		},
		{
			name: "active_session_id_takes_precedence",
			meta: &MessageMeta{
				RoomID:          testRoomID,
				ThreadID:        testThreadID,
				UserID:          testUserID,
				ActiveSessionID: "session-override",
			},
			wantRoom: "session-override", wantThread: "", wantUser: "",
		},
		{
			name: "fallback_to_room_thread_user",
			meta: &MessageMeta{
				RoomID:   testRoomID,
				ThreadID: testThreadID,
				UserID:   testUserID,
			},
			wantRoom: testRoomID, wantThread: testThreadID, wantUser: testUserID,
		},
		{
			name: "thread_trimmed",
			meta: &MessageMeta{
				RoomID:   testRoomID,
				ThreadID: "  thread-1  ",
				UserID:   testUserID,
			},
			wantRoom: testRoomID, wantThread: testThreadID, wantUser: testUserID,
		},
		{
			name: "empty_thread",
			meta: &MessageMeta{
				RoomID: testRoomID,
				UserID: testUserID,
			},
			wantRoom: testRoomID, wantThread: "", wantUser: testUserID,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			keys := tt.meta.SessionKeyArgs()
			assert.Equal(t, tt.wantRoom, keys.RoomID, "RoomID")
			assert.Equal(t, tt.wantThread, keys.ThreadID, "ThreadID")
			assert.Equal(t, tt.wantUser, keys.UserID, "UserID")
		})
	}
}

func TestMessageMeta_SessionThreadKey(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		meta *MessageMeta
		want string
	}{
		{name: "nil_meta", meta: nil, want: ""},
		{name: "empty_thread", meta: &MessageMeta{}, want: ""},
		{name: "trimmed", meta: &MessageMeta{ThreadID: "  t-1  "}, want: "t-1"},
		{name: "normal", meta: &MessageMeta{ThreadID: testThreadID}, want: testThreadID},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			got := tt.meta.SessionThreadKey()
			assert.Equal(t, tt.want, got)
		})
	}
}

func TestNewController_CopiesFields(t *testing.T) {
	t.Parallel()

	called := false

	deps := Dependencies{
		LawSystemPrompt:            "system prompt",
		LawStructuredSystemPrompt:  "structured prompt",
		LawKeywordExtractionPrompt: "keyword prompt",
		LawNoResultsMsg:            "no results",
		GenerationTimeout:          5 * time.Second,
		KeywordExtractionTimeout:   2 * time.Second,
		RejectIfBanned: func(_ *MessageMeta) bool {
			called = true
			return true
		},
	}

	ctrl := NewController(deps)

	assert.Equal(t, "system prompt", ctrl.lawSystemPrompt)
	assert.Equal(t, "structured prompt", ctrl.lawStructuredSystemPrompt)
	assert.Equal(t, "keyword prompt", ctrl.lawKeywordExtractionPrompt)
	assert.Equal(t, "no results", ctrl.lawNoResultsMsg)
	assert.Equal(t, 5*time.Second, ctrl.generationTimeout)
	assert.Equal(t, 2*time.Second, ctrl.keywordExtractionTimeout)

	ctrl.rejectIfBanned(nil)
	assert.True(t, called, "function field wired through NewController")
}

func TestController_GenerationContext_DefaultFallback(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}
	ctx, cancel := ctrl.generationContext(t.Context(), 100*time.Millisecond)

	defer cancel()

	deadline, ok := ctx.Deadline()
	assert.True(t, ok, "context should have deadline")
	assert.WithinDuration(t, time.Now().Add(100*time.Millisecond), deadline, 50*time.Millisecond)
}

func TestController_GenerationContext_CustomProvider(t *testing.T) {
	t.Parallel()

	customCalled := false

	ctrl := Controller{
		newGenerationContext: func(ctx context.Context, _ time.Duration) (context.Context, context.CancelFunc) {
			customCalled = true
			return context.WithCancel(ctx)
		},
	}

	_, cancel := ctrl.generationContext(t.Context(), time.Second)
	defer cancel()

	assert.True(t, customCalled)
}

func TestController_DependencyContext_DefaultFallback(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}
	ctx, cancel := ctrl.dependencyContext(t.Context())

	defer cancel()

	assert.NotNil(t, ctx)
}

func TestController_DetachedTimeout_DefaultFallback(t *testing.T) {
	t.Parallel()

	t.Run("with_positive_timeout", func(t *testing.T) {
		t.Parallel()

		ctrl := Controller{}
		ctx, cancel := ctrl.detachedTimeout(t.Context(), 100*time.Millisecond)

		defer cancel()

		_, ok := ctx.Deadline()
		assert.True(t, ok, "positive timeout should produce deadline")
	})

	t.Run("with_zero_timeout", func(t *testing.T) {
		t.Parallel()

		ctrl := Controller{}
		ctx, cancel := ctrl.detachedTimeout(t.Context(), 0)

		defer cancel()

		_, ok := ctx.Deadline()
		assert.False(t, ok, "zero timeout should not produce deadline")
	})

	t.Run("with_negative_timeout", func(t *testing.T) {
		t.Parallel()

		ctrl := Controller{}
		ctx, cancel := ctrl.detachedTimeout(t.Context(), -1)

		defer cancel()

		_, ok := ctx.Deadline()
		assert.False(t, ok, "negative timeout should not produce deadline")
	})
}

func TestController_DetachedTimeout_ParentCancelDoesNotPropagate(t *testing.T) {
	t.Parallel()

	ctrl := Controller{}
	parent, parentCancel := context.WithCancel(t.Context())

	ctx, cancel := ctrl.detachedTimeout(parent, 5*time.Second)
	defer cancel()

	parentCancel()

	select {
	case <-ctx.Done():
		t.Fatal("detached context should not be canceled when parent is canceled")
	default:
	}
}
