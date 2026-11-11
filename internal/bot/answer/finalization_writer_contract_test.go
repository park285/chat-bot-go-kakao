package answer

import (
	"context"
	"errors"
	"testing"
	"time"

	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
)

func writerStagedReply() usage.StagedReply {
	return usage.StagedReply{
		CanonicalMessageID: "  " + writerKey + "  ",
		RoomID:             writerRoom,
		UserID:             writerUser,
		SessionThreadID:    writerThread,
		StorageText:        writerAnswer,
		Model:              writerModel,
		ReplyText:          "wire-payload-is-not-session-storage",
		InputTokens:        101,
		OutputTokens:       23,
		TotalTokens:        124,
		CachedInput:        17,
		ReasoningOutput:    5,
	}
}

func TestWriterUsesOnlyAppendCapabilitiesAndStoredTarget(t *testing.T) {
	t.Parallel()

	for _, managed := range []bool{false, true} {
		name := "thread"

		if managed {
			name = "managed"
		}

		t.Run(name, func(t *testing.T) {
			t.Parallel()

			events := []string{}
			appender := &recordingAppender{events: &events}
			metadata := &recordingMetadata{events: &events}
			writer := NewFinalizationWriter(appender, metadata, nil, testLogger(), time.Second)
			staged := writerStagedReply()
			want := appendRecord{roomID: writerRoom, threadID: writerThread, userID: writerUser, prompt: writerPrompt, answer: writerAnswer, model: writerModel, key: writerKey, usage: ai.TokenUsage{
				InputTokens: 101, OutputTokens: 23, TotalTokens: 124, CachedInput: 17, ReasoningOutput: 5,
			}}

			if managed {
				staged.ActiveSessionID = writerSession
				want.sessionID = writerSession
				want.threadID = ""
			}

			require.True(t, writer.finalizeStaged(t.Context(), staged, writerPrompt))
			require.Equal(t, []appendRecord{want}, appender.calls)

			if managed {
				require.Equal(t, []string{"append", "metadata"}, events)
				require.Equal(t, [][3]string{{writerSession, writerKey, writerPrompt}}, metadata.calls)
			} else {
				require.Equal(t, []string{"append"}, events)
				require.Empty(t, metadata.calls)
			}
		})
	}
}

func TestWriterFailureStopsRemainingEffects(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name        string
		missingKey  bool
		appendError bool
		metadataErr bool
		missing     bool
		wantAppend  int
		wantMeta    int
		wantMetric  int
	}{
		{name: "missing key", missingKey: true, wantMetric: 1},
		{name: "append failure", appendError: true, wantAppend: 1, wantMetric: 1},
		{name: "metadata failure", metadataErr: true, wantAppend: 1, wantMeta: 1},
		{name: "deleted session", missing: true, wantAppend: 1, wantMeta: 1},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			appender := &recordingAppender{}
			metadata := &recordingMetadata{missing: tc.missing}
			metrics := &appendMetrics{}
			staged := writerStagedReply()

			staged.ActiveSessionID = writerSession

			if tc.missingKey {
				staged.CanonicalMessageID = "  "
			}

			if tc.appendError {
				appender.err = errors.New("append unavailable")
			}

			if tc.metadataErr {
				metadata.err = errors.New("metadata unavailable")
			}

			require.False(t, NewFinalizationWriter(appender, metadata, metrics, testLogger(), time.Second).finalizeStaged(t.Context(), staged, writerPrompt))
			require.Len(t, appender.calls, tc.wantAppend)
			require.Len(t, metadata.calls, tc.wantMeta)
			require.Equal(t, tc.wantMetric, metrics.failures)
		})
	}
}

func TestWriterRetryPreservesOnceKeyAfterMetadataFailure(t *testing.T) {
	t.Parallel()

	appender := &recordingAppender{}
	metadata := &recordingMetadata{err: errors.New("metadata interrupted")}
	writer := NewFinalizationWriter(appender, metadata, nil, testLogger(), time.Second)
	staged := writerStagedReply()

	staged.ActiveSessionID = writerSession

	require.False(t, writer.finalizeStaged(t.Context(), staged, writerPrompt))

	metadata.err = nil

	require.True(t, writer.finalizeStaged(t.Context(), staged, writerPrompt))
	require.Len(t, appender.calls, 2)
	require.Equal(t, appender.calls[0], appender.calls[1])
	require.Equal(t, [][3]string{{writerSession, writerKey, writerPrompt}, {writerSession, writerKey, writerPrompt}}, metadata.calls)
}

func TestWriterCleanupPreservesOptionalCapabilityAndErrorCause(t *testing.T) {
	t.Parallel()

	staged := writerStagedReply()
	withoutCleaner := NewFinalizationWriter(&recordingAppender{}, nil, nil, testLogger(), time.Second)

	require.ErrorContains(t, withoutCleaner.cleanupStagedMarker(t.Context(), staged), "capability unavailable")

	cause := errors.New("cleanup interrupted")
	cleaner := &recordingCleaner{recordingAppender: &recordingAppender{}, err: cause}
	writer := NewFinalizationWriter(cleaner, nil, nil, testLogger(), time.Second)

	require.ErrorIs(t, writer.cleanupStagedMarker(t.Context(), staged), cause)
	require.NoError(t, cleaner.errorsAtCall[0])
	require.ErrorIs(t, cleaner.contexts[0].Err(), context.Canceled)
	require.Equal(t, []appendRecord{{roomID: writerRoom, threadID: writerThread, userID: writerUser, key: writerKey}}, cleaner.calls)

	staged.ActiveSessionID = writerSession
	cleaner.err = nil

	require.NoError(t, writer.cleanupStagedMarker(t.Context(), staged))
	require.NoError(t, cleaner.errorsAtCall[1])
	require.ErrorIs(t, cleaner.contexts[1].Err(), context.Canceled)
	require.NoError(t, t.Context().Err())
	require.Equal(t, appendRecord{sessionID: writerSession, key: writerKey}, cleaner.calls[1])
	require.Empty(t, cleaner.recordingAppender.calls)

	staged.CanonicalMessageID = " "

	require.Error(t, writer.cleanupStagedMarker(t.Context(), staged))
	require.Len(t, cleaner.calls, 2)
}
