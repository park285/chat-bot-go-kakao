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

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func TestEnforcerReleaseDecrementsReservedUnit(t *testing.T) {
	t.Parallel()

	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())

	reservation, err := e.Reserve(t.Context(), "user1")
	require.NoError(t, err)

	released := e.Release(t.Context(), "user1", reservation.UsedDate)

	assert.True(t, released)
	assert.Equal(t, 1, repo.releaseCalls)
	assert.Equal(t, repo.reserveDate, repo.releaseDate)
}

func TestEnforcerReleaseFailureIsLogged(t *testing.T) {
	t.Parallel()

	repo := &stubRepo{usage: 1, releaseErr: errors.New("release boom")}

	var buf bytes.Buffer

	logger := slog.New(slog.NewTextHandler(&buf, nil))
	e := NewEnforcer(repo, 5, logger)

	reservation, err := e.Reserve(t.Context(), "user1")
	require.NoError(t, err)

	released := e.Release(t.Context(), "user1", reservation.UsedDate)

	assert.False(t, released)
	assert.Equal(t, 1, repo.releaseCalls)
	assert.Contains(t, buf.String(), "quota_release_failed")
}

func TestEnforcerReleaseUsesReservedDateAcrossKSTMidnight(t *testing.T) {
	t.Parallel()

	beforeMidnight := time.Date(2026, time.July, 10, 23, 59, 59, 0, bottypes.KSTZone)
	afterMidnight := beforeMidnight.Add(2 * time.Second)
	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return beforeMidnight }

	reservation, err := e.Reserve(t.Context(), "user1")
	require.NoError(t, err)

	e.now = func() time.Time { return afterMidnight }

	released := e.Release(t.Context(), "user1", reservation.UsedDate)

	assert.True(t, released)
	assert.Equal(t, repo.reserveDate, repo.releaseDate)
	assert.Equal(t, 10, repo.releaseDate.Day())
}

func TestEnforcerReleaseIgnoresCanceledContext(t *testing.T) {
	t.Parallel()

	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())

	reservation, err := e.Reserve(t.Context(), "user1")
	require.NoError(t, err)

	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	released := e.Release(ctx, "user1", reservation.UsedDate)

	assert.True(t, released)
	assert.Equal(t, 1, repo.releaseCalls)
	assert.NoError(t, repo.releaseCtxErr)
}
