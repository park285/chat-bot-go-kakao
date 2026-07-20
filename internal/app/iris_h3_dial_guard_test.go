package app

import (
	"context"
	"errors"
	"fmt"
	"net"
	"strings"
	"sync"
	"testing"
)

func TestBuildIrisH3DialGuardIPv4LiteralAllowsAndDenies(t *testing.T) {
	t.Parallel()

	guard := buildIrisH3DialGuard(t.Context(), "https://192.0.2.10:31001", nil)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuard returned nil for IPv4 literal base URL")
	}

	if err := guard(t.Context(), net.ParseIP("192.0.2.10")); err != nil {
		t.Fatalf("guard denied allowed IP: %v", err)
	}

	if err := guard(t.Context(), net.IPv4(192, 0, 2, 10)); err != nil {
		t.Fatalf("guard denied allowed IP (4-byte form): %v", err)
	}

	err := guard(t.Context(), net.ParseIP("198.51.100.7"))
	if err == nil {
		t.Fatal("guard allowed disallowed IP")
	}

	if !strings.Contains(err.Error(), "198.51.100.7") {
		t.Fatalf("deny error missing denied IP: %v", err)
	}

	if !strings.Contains(err.Error(), "192.0.2.10") {
		t.Fatalf("deny error missing allowed set: %v", err)
	}
}

func TestBuildIrisH3DialGuardIPv6LiteralAllowsAndDenies(t *testing.T) {
	t.Parallel()

	guard := buildIrisH3DialGuard(t.Context(), "https://[2001:db8::1]:31001", nil)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuard returned nil for IPv6 literal base URL")
	}

	if err := guard(t.Context(), net.ParseIP("2001:db8::1")); err != nil {
		t.Fatalf("guard denied allowed IPv6: %v", err)
	}

	if err := guard(t.Context(), net.ParseIP("2001:db8::2")); err == nil {
		t.Fatal("guard allowed disallowed IPv6")
	}
}

func TestBuildIrisH3DialGuardEmptyBaseURLReturnsNil(t *testing.T) {
	t.Parallel()

	if guard := buildIrisH3DialGuard(t.Context(), "   ", nil); guard != nil {
		t.Fatal("buildIrisH3DialGuard returned non-nil for empty base URL")
	}
}

func TestBuildIrisH3DialGuardResolveFailureDeniesAll(t *testing.T) {
	t.Parallel()

	guard := buildIrisH3DialGuard(t.Context(), "https://iris-h3-guard.invalid:31001", nil)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuard returned nil for unresolvable host")
	}

	if err := guard(t.Context(), net.ParseIP("192.0.2.10")); err == nil {
		t.Fatal("guard allowed egress after base host resolution failed")
	}
}

func TestIrisH3IPAllowGuardMultipleAllowed(t *testing.T) {
	t.Parallel()

	guard := irisH3IPAllowGuard([]net.IP{
		net.ParseIP("192.0.2.10"),
		net.ParseIP("192.0.2.11"),
	})

	for _, ip := range []string{"192.0.2.10", "192.0.2.11"} {
		if err := guard(net.ParseIP(ip)); err != nil {
			t.Fatalf("guard denied allowed IP %s: %v", ip, err)
		}
	}

	if err := guard(net.ParseIP("192.0.2.12")); err == nil {
		t.Fatal("guard allowed IP outside allowed set")
	}
}

type fakeIrisH3DialResolveResponse struct {
	ips            []net.IPAddr
	err            error
	started        chan struct{}
	release        chan struct{}
	finished       chan struct{}
	waitForContext bool
	contextKey     any
	contextValue   any
}

type fakeIrisH3DialResolver struct {
	mu               sync.Mutex
	responses        []fakeIrisH3DialResolveResponse
	calls            int
	lastContextErr   error
	lastContextValue any
}

func (r *fakeIrisH3DialResolver) LookupIPAddr(ctx context.Context, _ string) ([]net.IPAddr, error) {
	r.mu.Lock()

	index := r.calls
	r.calls++

	if index >= len(r.responses) {
		index = len(r.responses) - 1
	}

	response := r.responses[index]
	if response.contextKey != nil {
		r.lastContextValue = ctx.Value(response.contextKey)
	}

	r.mu.Unlock()

	if response.contextValue != nil && r.LastContextValue() != response.contextValue {
		return nil, errors.New("context value mismatch")
	}

	if response.started != nil {
		close(response.started)
	}

	if response.release != nil {
		select {
		case <-response.release:
		case <-ctx.Done():
			r.recordContextError(ctx.Err())

			return nil, fmt.Errorf("fake resolve canceled: %w", ctx.Err())
		}
	}

	if response.waitForContext {
		<-ctx.Done()
		r.recordContextError(ctx.Err())

		return nil, fmt.Errorf("fake resolve canceled: %w", ctx.Err())
	}

	if response.finished != nil {
		close(response.finished)
	}

	return response.ips, response.err
}

func (r *fakeIrisH3DialResolver) CallCount() int {
	r.mu.Lock()
	defer r.mu.Unlock()

	return r.calls
}

func (r *fakeIrisH3DialResolver) LastContextError() error {
	r.mu.Lock()
	defer r.mu.Unlock()

	return r.lastContextErr
}

func (r *fakeIrisH3DialResolver) LastContextValue() any {
	r.mu.Lock()
	defer r.mu.Unlock()

	return r.lastContextValue
}

func (r *fakeIrisH3DialResolver) recordContextError(err error) {
	r.mu.Lock()
	defer r.mu.Unlock()

	r.lastContextErr = err
}
