package session

import (
	"sync"
	"testing"
)

func TestNewSessionIDFormat(t *testing.T) {
	t.Parallel()

	id, err := NewSessionID()
	if err != nil {
		t.Fatalf("NewSessionID() error = %v", err)
	}

	// ULID는 26자 base32 문자열이다.
	if len(id) != 26 {
		t.Fatalf("NewSessionID() len = %d, want 26", len(id))
	}

	if !ValidateSessionID(id) {
		t.Fatalf("ValidateSessionID(%q) = false, want true", id)
	}
}

func TestNewSessionIDUniqueness(t *testing.T) {
	t.Parallel()

	// 100개 ULID를 생성하여 중복이 없는지 확인한다.
	const count = 100

	seen := make(map[string]struct{}, count)

	for range count {
		id, err := NewSessionID()
		if err != nil {
			t.Fatalf("NewSessionID() error = %v", err)
		}

		if _, exists := seen[id]; exists {
			t.Fatalf("NewSessionID() produced duplicate: %q", id)
		}

		seen[id] = struct{}{}
	}
}

func TestNewSessionIDConcurrentSafety(t *testing.T) {
	t.Parallel()

	// 동시 생성에서 panic이나 에러가 없는지 확인한다.
	const goroutines = 10

	var wg sync.WaitGroup

	errs := make(chan error, goroutines)

	for range goroutines {
		wg.Add(1)

		go func() {
			defer wg.Done()

			if _, err := NewSessionID(); err != nil {
				errs <- err
			}
		}()
	}

	wg.Wait()
	close(errs)

	for err := range errs {
		t.Fatalf("NewSessionID() concurrent error = %v", err)
	}
}

func TestValidateSessionIDRejectsInvalid(t *testing.T) {
	t.Parallel()

	invalid := []string{
		"",
		"short",
		"00000000000000000000000000000", // 29자 — 너무 길다
		"not-a-valid-ulid-string!!!!!",
	}

	for _, id := range invalid {
		if ValidateSessionID(id) {
			t.Fatalf("ValidateSessionID(%q) = true, want false", id)
		}
	}
}
