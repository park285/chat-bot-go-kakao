package quota

import (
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

const (
	testMimePNG = "image/png"
	testImgText = "img"
)

type stubRepo struct {
	usage         int
	usageErr      error
	usageCalls    int
	usageDate     time.Time
	reserve       ReserveResult
	reserveErr    error
	reserveCalls  int
	releaseErr    error
	releaseCalls  int
	reserveDate   time.Time
	releaseDate   time.Time
	releaseCtxErr error
}

func (s *stubRepo) Release(ctx context.Context, _ string, date time.Time) error {
	s.releaseCalls++

	s.releaseDate = date
	s.releaseCtxErr = ctx.Err()

	return s.releaseErr
}

func (s *stubRepo) GetUsage(_ context.Context, _ string, date time.Time) (int, error) {
	s.usageCalls++

	s.usageDate = date

	return s.usage, s.usageErr
}

func (s *stubRepo) Reserve(_ context.Context, _ string, date time.Time, limit int) (ReserveResult, error) {
	s.reserveCalls++

	s.reserveDate = date

	if s.reserveErr != nil {
		return ReserveResult{}, s.reserveErr
	}

	if s.reserve != (ReserveResult{}) {
		return s.reserve, nil
	}

	if s.usage >= limit {
		return ReserveResult{Allowed: false, Used: s.usage}, nil
	}

	return ReserveResult{Allowed: true, Used: s.usage + 1}, nil
}

func nullLogger() *slog.Logger {
	return slog.New(slog.NewTextHandler(nullWriter{}, nil))
}

type nullWriter struct{}

func (nullWriter) Write(p []byte) (int, error) { return len(p), nil }

func TestKstToday(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name     string
		inputUTC time.Time
		wantDate [3]int
	}{
		{
			name:     "UTC 23:30 is next day in KST",
			inputUTC: time.Date(2024, time.March, 15, 23, 30, 0, 0, time.UTC),
			wantDate: [3]int{2024, 3, 16},
		},
		{
			name:     "UTC 14:59 is same day in KST",
			inputUTC: time.Date(2024, time.March, 15, 14, 59, 0, 0, time.UTC),
			wantDate: [3]int{2024, 3, 15},
		},
		{
			name:     "UTC 15:00 exact boundary is next day in KST",
			inputUTC: time.Date(2024, time.March, 15, 15, 0, 0, 0, time.UTC),
			wantDate: [3]int{2024, 3, 16},
		},
		{
			name:     "KST midnight boundary from UTC 14:59:59",
			inputUTC: time.Date(2024, time.March, 15, 14, 59, 59, 0, time.UTC),
			wantDate: [3]int{2024, 3, 15},
		},
		{
			name:     "year boundary: UTC Dec 31 23:30 becomes Jan 1 KST",
			inputUTC: time.Date(2023, time.December, 31, 23, 30, 0, 0, time.UTC),
			wantDate: [3]int{2024, 1, 1},
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			got := kstToday(tc.inputUTC)

			assert.Equal(t, tc.wantDate[0], got.Year(), "year")
			assert.Equal(t, time.Month(tc.wantDate[1]), got.Month(), "month")
			assert.Equal(t, tc.wantDate[2], got.Day(), "day")
			assert.Equal(t, 0, got.Hour(), "hour must be 0")
			assert.Equal(t, 0, got.Minute(), "minute must be 0")
			assert.Equal(t, 0, got.Second(), "second must be 0")
			assert.Equal(t, bottypes.KSTZone, got.Location(), "location must be KST")
		})
	}
}

func TestExceededError(t *testing.T) {
	t.Parallel()

	t.Run("errors.Is matches ErrExceeded", func(t *testing.T) {
		t.Parallel()

		err := &ExceededError{Used: 5, Limit: 5}

		assert.ErrorIs(t, err, ErrExceeded)
	})

	t.Run("errors.As extracts Used and Limit", func(t *testing.T) {
		t.Parallel()

		original := &ExceededError{Used: 3, Limit: 10}

		var target *ExceededError

		require.ErrorAs(t, original, &target)
		assert.Equal(t, 3, target.Used)
		assert.Equal(t, 10, target.Limit)
	})

	t.Run("errors.Is via wrapped error", func(t *testing.T) {
		t.Parallel()

		inner := &ExceededError{Used: 5, Limit: 5}
		wrapped := errors.Join(errors.New("outer"), inner)

		assert.ErrorIs(t, wrapped, ErrExceeded)
	})

	t.Run("Error message format", func(t *testing.T) {
		t.Parallel()

		err := &ExceededError{Used: 4, Limit: 7}

		assert.Equal(t, "image quota exceeded: used 4 of 7", err.Error())
	})
}

func TestEnforcerSuccess(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &draw.DrawImageResult{Text: testImgText, ImageData: []byte("data"), MIMEType: testMimePNG}

	repo := &stubRepo{usage: 2}
	e := NewEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	require.NoError(t, err)
	assert.True(t, fnCalled)
	assert.Equal(t, okResult, result)
	assert.Equal(t, 2, remaining)
	assert.Equal(t, 1, repo.reserveCalls)
}

func TestEnforcerExceeded(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &draw.DrawImageResult{Text: testImgText, ImageData: []byte("data"), MIMEType: testMimePNG}

	repo := &stubRepo{usage: 5}
	e := NewEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	assert.Nil(t, result)
	assert.Equal(t, 0, remaining)
	assert.False(t, fnCalled, "fn must not be called when quota is exceeded")
	require.ErrorIs(t, err, ErrExceeded)

	var qe *ExceededError

	require.ErrorAs(t, err, &qe)
	assert.Equal(t, 5, qe.Used)
	assert.Equal(t, 5, qe.Limit)
	assert.Equal(t, 1, repo.reserveCalls)
}

func TestEnforcerExceededAboveLimit(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &draw.DrawImageResult{Text: testImgText, ImageData: []byte("data"), MIMEType: testMimePNG}

	repo := &stubRepo{usage: 7}
	e := NewEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	_, _, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	assert.False(t, fnCalled)
	assert.ErrorIs(t, err, ErrExceeded)
}

func TestEnforcerGenerationFails(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	genErr := errors.New("generation failed")

	repo := &stubRepo{usage: 1}
	e := NewEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		return nil, genErr
	})

	assert.Nil(t, result)
	assert.Equal(t, 3, remaining)
	require.ErrorIs(t, err, genErr)
	assert.Equal(t, 1, repo.reserveCalls, "reserve must still be called before generation")
}

func TestEnforcerReserveError_FailClosed(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	dbErr := errors.New("db connection error")

	repo := &stubRepo{reserveErr: dbErr}
	e := NewEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		fnCalled = true
		return &draw.DrawImageResult{Text: testImgText}, nil
	})

	assert.Nil(t, result)
	assert.False(t, fnCalled)
	assert.Equal(t, -1, remaining)
	require.ErrorContains(t, err, "reserve image quota")
}

func TestEnforcerReserveError_FailOpen(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &draw.DrawImageResult{Text: testImgText, ImageData: []byte("data"), MIMEType: testMimePNG}
	dbErr := errors.New("db connection error")

	repo := &stubRepo{reserveErr: dbErr}
	e := NewEnforcerWithPolicy(repo, 5, true, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	require.NoError(t, err)
	assert.True(t, fnCalled)
	assert.Equal(t, okResult, result)
	assert.Equal(t, -1, remaining)
}

func TestEnforcerUnavailable_FailClosed(t *testing.T) {
	t.Parallel()

	e := NewUnavailableEnforcer(5, false, nullLogger())
	fnCalled := false

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		fnCalled = true
		return &draw.DrawImageResult{Text: testImgText}, nil
	})

	assert.Nil(t, result)
	assert.False(t, fnCalled)
	assert.Equal(t, -1, remaining)
	require.ErrorIs(t, err, ErrUnavailable)
}

func TestEnforcerUnavailable_FailOpen(t *testing.T) {
	t.Parallel()

	okResult := &draw.DrawImageResult{Text: testImgText, ImageData: []byte("data"), MIMEType: testMimePNG}
	e := NewUnavailableEnforcer(5, true, nullLogger())
	fnCalled := false

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		fnCalled = true
		return okResult, nil
	})

	require.NoError(t, err)
	assert.True(t, fnCalled)
	assert.Equal(t, okResult, result)
	assert.Equal(t, -1, remaining)
}

func TestEnforcerReserveError_FailOpen_GenerationFails(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	genErr := errors.New("generation failed")

	repo := &stubRepo{reserveErr: errors.New("db error")}
	e := NewEnforcerWithPolicy(repo, 5, true, nullLogger())

	e.now = func() time.Time { return fixedTime }

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*draw.DrawImageResult, error) {
		return nil, genErr
	})

	assert.Nil(t, result)
	assert.Equal(t, -1, remaining)
	require.ErrorIs(t, err, genErr)
}

func TestEnforcerLimit(t *testing.T) {
	t.Parallel()

	e := NewEnforcer(&stubRepo{}, 7, nullLogger())

	assert.Equal(t, 7, e.Limit())
}

func TestEnforcer(t *testing.T) {
	t.Parallel()

	t.Run("success", TestEnforcerSuccess)
	t.Run("exceeded at limit", TestEnforcerExceeded)
	t.Run("exceeded above limit", TestEnforcerExceededAboveLimit)
	t.Run("generation fails", TestEnforcerGenerationFails)
	t.Run("reserve error fail closed", TestEnforcerReserveError_FailClosed)
	t.Run("reserve error fail open", TestEnforcerReserveError_FailOpen)
	t.Run("reserve error fail open generation fails", TestEnforcerReserveError_FailOpen_GenerationFails)
	t.Run("unavailable fail closed", TestEnforcerUnavailable_FailClosed)
	t.Run("unavailable fail open", TestEnforcerUnavailable_FailOpen)
	t.Run("limit accessor", TestEnforcerLimit)
}
