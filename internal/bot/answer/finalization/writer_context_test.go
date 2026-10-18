package finalization

import (
	"context"
	"fmt"
	"testing"
	"time"

	"github.com/stretchr/testify/require"
)

type writerContextKey struct{}

func TestWriterPreservesParentDeadlineValuesAndReleasesChild(t *testing.T) {
	t.Parallel()

	parent, cancel := context.WithTimeout(t.Context(), time.Minute)
	defer cancel()

	parent = context.WithValue(parent, writerContextKey{}, writerKey)

	appender := &recordingAppender{}
	writer := New(appender, nil, nil, nil, time.Hour)

	require.True(t, writer.FinalizeStaged(parent, writerStagedReply(), writerPrompt))
	require.Len(t, appender.contexts, 1)

	child := appender.contexts[0]
	wantDeadline, _ := parent.Deadline()
	gotDeadline, ok := child.Deadline()

	require.True(t, ok)
	require.Equal(t, wantDeadline, gotDeadline)
	require.Equal(t, writerKey, child.Value(writerContextKey{}))
	require.ErrorIs(t, child.Err(), context.Canceled)
	require.NoError(t, parent.Err())
}

func TestWriterManagedMetadataSharesRemainingAppendBudget(t *testing.T) {
	t.Parallel()

	parent := context.WithValue(t.Context(), writerContextKey{}, writerKey)
	appender := &recordingAppender{}
	metadata := &recordingMetadata{}
	staged := writerStagedReply()

	staged.ActiveSessionID = writerSession

	writer := New(appender, metadata, nil, nil, time.Second)

	require.True(t, writer.FinalizeStaged(parent, staged, writerPrompt))
	require.Len(t, appender.contexts, 1)
	require.Len(t, metadata.contexts, 1)

	appendDeadline, appendBounded := appender.contexts[0].Deadline()
	metadataDeadline, metadataBounded := metadata.contexts[0].Deadline()

	require.True(t, appendBounded)
	require.True(t, metadataBounded)
	require.Equal(t, appendDeadline, metadataDeadline)
	require.Equal(t, writerKey, metadata.contexts[0].Value(writerContextKey{}))
	require.ErrorIs(t, metadata.contexts[0].Err(), context.Canceled)
	require.NoError(t, parent.Err())
}

func TestWriterNonpositiveTimeoutDoesNotCancelParent(t *testing.T) {
	t.Parallel()

	for _, timeout := range []time.Duration{0, -time.Second} {
		t.Run(timeout.String(), func(t *testing.T) {
			t.Parallel()

			parent := t.Context()
			appender := &recordingAppender{}
			writer := New(appender, nil, nil, nil, timeout)

			require.True(t, writer.FinalizeStaged(parent, writerStagedReply(), writerPrompt))
			require.Same(t, parent, appender.contexts[0])
			require.NoError(t, parent.Err())
		})
	}
}

func TestWriterParentCancellationStopsMetadata(t *testing.T) {
	t.Parallel()

	parent, cancel := context.WithCancel(t.Context())
	cancel()

	appender := &recordingAppender{}
	metadata := &recordingMetadata{}
	metrics := &appendMetrics{}
	staged := writerStagedReply()

	staged.ActiveSessionID = writerSession

	writer := New(appender, metadata, metrics, nil, time.Second)

	require.False(t, writer.FinalizeStaged(parent, staged, writerPrompt))
	require.ErrorIs(t, appender.contexts[0].Err(), context.Canceled)
	require.Empty(t, metadata.calls)
	require.Equal(t, 1, metrics.failures)
}

func TestWriterAppendDeadlineStopsMetadataAndReleasesTimer(t *testing.T) {
	t.Parallel()

	parent, cancel := context.WithTimeout(t.Context(), time.Second)
	defer cancel()

	appender := &recordingAppender{onAppend: func(ctx context.Context) error {
		<-ctx.Done()

		return fmt.Errorf("append interrupted: %w", ctx.Err())
	}}
	metadata := &recordingMetadata{}
	metrics := &appendMetrics{}
	staged := writerStagedReply()

	staged.ActiveSessionID = writerSession

	writer := New(appender, metadata, metrics, nil, 10*time.Millisecond)

	require.False(t, writer.FinalizeStaged(parent, staged, writerPrompt))
	require.NoError(t, parent.Err())
	require.ErrorIs(t, appender.contexts[0].Err(), context.DeadlineExceeded)
	require.Empty(t, metadata.calls)
	require.Equal(t, 1, metrics.failures)
}

func TestWriterCleanupUsesCanceledParentAndReleasesChild(t *testing.T) {
	t.Parallel()

	parent, cancel := context.WithCancel(t.Context())
	cancel()

	cleaner := &recordingCleaner{recordingAppender: &recordingAppender{}, err: context.Canceled}
	writer := New(cleaner, nil, nil, nil, time.Second)

	require.ErrorIs(t, writer.CleanupStagedMarker(parent, writerStagedReply()), context.Canceled)
	require.Len(t, cleaner.contexts, 1)
	require.ErrorIs(t, cleaner.errorsAtCall[0], context.Canceled)
	require.ErrorIs(t, cleaner.contexts[0].Err(), context.Canceled)
}
