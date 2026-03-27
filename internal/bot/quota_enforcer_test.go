package bot

import (
	"context"
	"errors"
	"log/slog"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

// stubQuotaRepo은 QuotaRepo 인터페이스의 테스트용 스텁이다.
type stubQuotaRepo struct {
	usage     int
	usageErr  error
	incrCount int
	incrErr   error
	incrCalls int
}

func (s *stubQuotaRepo) GetUsage(_ context.Context, _ string, _ time.Time) (int, error) {
	return s.usage, s.usageErr
}

func (s *stubQuotaRepo) Increment(_ context.Context, _ string, _ time.Time) (int, error) {
	s.incrCalls++

	return s.incrCount, s.incrErr
}

// nullLogger는 테스트용 무음 로거이다.
func nullLogger() *slog.Logger {
	return slog.New(slog.NewTextHandler(nullWriter{}, nil))
}

type nullWriter struct{}

func (nullWriter) Write(p []byte) (int, error) { return len(p), nil }

// TestKstToday는 UTC 시각을 KST 날짜로 변환하는 로직을 검증한다.
func TestKstToday(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name     string
		inputUTC time.Time
		wantDate [3]int // year, month, day in KST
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
			assert.Equal(t, kstLoc, got.Location(), "location must be KST")
		})
	}
}

// TestQuotaExceededError는 에러 타입 체인이 올바른지 검증한다.
func TestQuotaExceededError(t *testing.T) {
	t.Parallel()

	t.Run("errors.Is matches ErrQuotaExceeded", func(t *testing.T) {
		t.Parallel()

		err := &QuotaExceededError{Used: 5, Limit: 5}

		assert.ErrorIs(t, err, ErrQuotaExceeded)
	})

	t.Run("errors.As extracts Used and Limit", func(t *testing.T) {
		t.Parallel()

		original := &QuotaExceededError{Used: 3, Limit: 10}

		var target *QuotaExceededError

		require.ErrorAs(t, original, &target)
		assert.Equal(t, 3, target.Used)
		assert.Equal(t, 10, target.Limit)
	})

	t.Run("errors.Is via wrapped error", func(t *testing.T) {
		t.Parallel()

		inner := &QuotaExceededError{Used: 5, Limit: 5}
		wrapped := errors.Join(errors.New("outer"), inner)

		assert.ErrorIs(t, wrapped, ErrQuotaExceeded)
	})

	t.Run("Error message format", func(t *testing.T) {
		t.Parallel()

		err := &QuotaExceededError{Used: 4, Limit: 7}

		assert.Equal(t, "image quota exceeded: used 4 of 7", err.Error())
	})
}

func TestQuotaEnforcerSuccess(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &DrawImageResult{Text: "img", ImageData: []byte("data"), MIMEType: "image/png"}

	repo := &stubQuotaRepo{usage: 2, incrCount: 3}
	e := NewQuotaEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	result, remaining, err := e.Execute(t.Context(), "user1", func() (*DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	require.NoError(t, err)
	assert.True(t, fnCalled)
	assert.Equal(t, okResult, result)
	assert.Equal(t, 2, remaining) // 5 - 3 = 2
	assert.Equal(t, 1, repo.incrCalls)
}

func TestQuotaEnforcerExceeded(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &DrawImageResult{Text: "img", ImageData: []byte("data"), MIMEType: "image/png"}

	repo := &stubQuotaRepo{usage: 5}
	e := NewQuotaEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	result, remaining, err := e.Execute(t.Context(), "user1", func() (*DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	assert.Nil(t, result)
	assert.Equal(t, 0, remaining)
	assert.False(t, fnCalled, "fn must not be called when quota is exceeded")
	require.ErrorIs(t, err, ErrQuotaExceeded)

	var qe *QuotaExceededError

	require.ErrorAs(t, err, &qe)
	assert.Equal(t, 5, qe.Used)
	assert.Equal(t, 5, qe.Limit)
	assert.Equal(t, 0, repo.incrCalls)
}

func TestQuotaEnforcerExceededAboveLimit(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &DrawImageResult{Text: "img", ImageData: []byte("data"), MIMEType: "image/png"}

	repo := &stubQuotaRepo{usage: 7}
	e := NewQuotaEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	_, _, err := e.Execute(t.Context(), "user1", func() (*DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	assert.False(t, fnCalled)
	assert.ErrorIs(t, err, ErrQuotaExceeded)
}

func TestQuotaEnforcerGenerationFails(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	genErr := errors.New("generation failed")

	repo := &stubQuotaRepo{usage: 1}
	e := NewQuotaEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*DrawImageResult, error) {
		return nil, genErr
	})

	assert.Nil(t, result)
	assert.Equal(t, 0, remaining)
	require.ErrorIs(t, err, genErr)
	assert.Equal(t, 0, repo.incrCalls, "increment must not be called on fn error")
}

func TestQuotaEnforcerDBCheckError(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &DrawImageResult{Text: "img", ImageData: []byte("data"), MIMEType: "image/png"}
	dbErr := errors.New("db connection error")

	repo := &stubQuotaRepo{usageErr: dbErr}
	e := NewQuotaEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	fnCalled := false
	result, remaining, err := e.Execute(t.Context(), "user1", func() (*DrawImageResult, error) {
		fnCalled = true

		return okResult, nil
	})

	require.NoError(t, err)
	assert.True(t, fnCalled)
	assert.Equal(t, okResult, result)
	assert.Equal(t, -1, remaining)
	assert.Equal(t, 0, repo.incrCalls)
}

func TestQuotaEnforcerDBCheckErrorFnFails(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	genErr := errors.New("generation failed")

	repo := &stubQuotaRepo{usageErr: errors.New("db error")}
	e := NewQuotaEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*DrawImageResult, error) {
		return nil, genErr
	})

	assert.Nil(t, result)
	assert.Equal(t, -1, remaining)
	require.ErrorIs(t, err, genErr)
}

func TestQuotaEnforcerDBDeductError(t *testing.T) {
	t.Parallel()

	fixedTime := time.Date(2024, time.June, 1, 12, 0, 0, 0, time.UTC)
	okResult := &DrawImageResult{Text: "img", ImageData: []byte("data"), MIMEType: "image/png"}
	incrErr := errors.New("increment failed")

	repo := &stubQuotaRepo{usage: 2, incrErr: incrErr}
	e := NewQuotaEnforcer(repo, 5, nullLogger())

	e.now = func() time.Time { return fixedTime }

	result, remaining, err := e.Execute(t.Context(), "user1", func() (*DrawImageResult, error) {
		return okResult, nil
	})

	require.NoError(t, err, "no error returned even when deduct fails")
	assert.Equal(t, okResult, result)
	assert.Equal(t, -1, remaining)
	assert.Equal(t, 1, repo.incrCalls)
}

func TestQuotaEnforcerLimit(t *testing.T) {
	t.Parallel()

	e := NewQuotaEnforcer(&stubQuotaRepo{}, 7, nullLogger())

	assert.Equal(t, 7, e.Limit())
}

// TestQuotaEnforcer는 Execute 메서드의 각 시나리오를 검증하는 그룹이다.
func TestQuotaEnforcer(t *testing.T) {
	t.Parallel()

	t.Run("success", TestQuotaEnforcerSuccess)
	t.Run("exceeded at limit", TestQuotaEnforcerExceeded)
	t.Run("exceeded above limit", TestQuotaEnforcerExceededAboveLimit)
	t.Run("generation fails", TestQuotaEnforcerGenerationFails)
	t.Run("db check error fn runs", TestQuotaEnforcerDBCheckError)
	t.Run("db check error fn fails", TestQuotaEnforcerDBCheckErrorFnFails)
	t.Run("db deduct error", TestQuotaEnforcerDBDeductError)
	t.Run("limit accessor", TestQuotaEnforcerLimit)
}
