package userlock

import (
	"context"
	"errors"
	"net/url"
	"strings"
	"time"
)

var (
	ErrKeyUnavailable     = errors.New("user lock key unavailable")
	ErrBackendUnavailable = errors.New("user lock backend unavailable")
)

type Handle interface {
	Release(ctx context.Context) error
}

type Locker interface {
	Acquire(ctx context.Context, key string, ttl time.Duration) (Handle, bool, error)
}

func NormalizeLockKeyPart(raw, fallback string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		trimmed = fallback
	}

	return EscapeLockKeyPart(trimmed)
}

func EscapeLockKeyPart(raw string) string {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return ""
	}

	return url.QueryEscape(trimmed)
}
