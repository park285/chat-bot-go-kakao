package quota

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestEnforcerGenerationFailureReleasesReservation(t *testing.T) {
	t.Parallel()

	genErr := errors.New("generation failed")
	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		return nil, genErr
	})

	assert.Nil(t, result)
	assert.Equal(t, 3, remaining)
	require.ErrorIs(t, err, genErr)
	assert.Equal(t, 1, repo.releaseCalls, "failed generation must release the reserved quota unit")
}

func TestEnforcerGenerationSuccessDoesNotRelease(t *testing.T) {
	t.Parallel()

	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())

	_, _, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		return &draw.DrawImageResult{Text: testImgText}, nil
	})

	require.NoError(t, err)
	assert.Equal(t, 0, repo.releaseCalls)
}

func TestEnforcerFailOpenGenerationFailureDoesNotRelease(t *testing.T) {
	t.Parallel()

	genErr := errors.New("generation failed")
	repo := &stubRepo{reserveErr: errors.New("db error")}
	e := NewEnforcerWithPolicy(repo, 5, true, nullLogger())

	_, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		return nil, genErr
	})

	assert.Equal(t, -1, remaining)
	require.ErrorIs(t, err, genErr)
	assert.Equal(t, 0, repo.releaseCalls, "nothing was reserved, nothing to release")
}

func TestEnforcerReleaseFailureIsLoggedAndDoesNotMaskGenerationError(t *testing.T) {
	t.Parallel()

	genErr := errors.New("generation failed")
	repo := &stubRepo{usage: 1, releaseErr: errors.New("release boom")}

	var buf bytes.Buffer

	logger := slog.New(slog.NewTextHandler(&buf, nil))
	e := NewEnforcer(repo, 5, logger)

	_, _, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		return nil, genErr
	})

	require.ErrorIs(t, err, genErr)
	assert.Equal(t, 1, repo.releaseCalls)
	assert.Contains(t, buf.String(), "quota_release_failed")
}

func TestEnforcerGenerationFailureReleasesReservedDateAcrossKSTMidnight(t *testing.T) {
	t.Parallel()

	beforeMidnight := time.Date(2026, time.July, 10, 23, 59, 59, 0, bottypes.KSTZone)
	afterMidnight := beforeMidnight.Add(2 * time.Second)
	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())

	nowCalls := 0

	e.now = func() time.Time {
		nowCalls++
		if nowCalls == 1 {
			return beforeMidnight
		}

		return afterMidnight
	}

	_, _, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		return nil, errors.New("generation failed")
	})

	require.Error(t, err)
	assert.Equal(t, 1, nowCalls)
	assert.Equal(t, repo.reserveDate, repo.releaseDate)
	assert.Equal(t, 10, repo.releaseDate.Day())
}

func TestEnforcerGenerationFailureReleaseIgnoresCanceledContext(t *testing.T) {
	t.Parallel()

	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())
	ctx, cancel := context.WithCancel(t.Context())

	_, _, err := e.Execute(ctx, "user1", func() (*draw.DrawImageResult, error) {
		cancel()

		return nil, context.Canceled
	})

	require.ErrorIs(t, err, context.Canceled)
	assert.Equal(t, 1, repo.releaseCalls)
	assert.NoError(t, repo.releaseCtxErr)
}
