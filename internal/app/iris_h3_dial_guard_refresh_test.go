package app

import (
	"bytes"
	"context"
	"errors"
	"log/slog"
	"net"
	"strings"
	"sync"
	"testing"
	"time"
)

func TestBuildIrisH3DialGuardRefreshesExpiredAllowset(t *testing.T) {
	resolver := &fakeIrisH3DialResolver{responses: []fakeIrisH3DialResolveResponse{
		{ips: []net.IPAddr{{IP: net.ParseIP("192.0.2.10")}}},
		{ips: []net.IPAddr{{IP: net.ParseIP("192.0.2.11")}}},
	}}
	currentTime := time.Unix(1_700_000_000, 0)

	guard := buildIrisH3DialGuardWithResolver(
		t.Context(),
		"https://iris.internal:31001",
		nil,
		resolver,
		func() time.Time { return currentTime },
		time.Minute,
	)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuardWithResolver returned nil")
	}

	if err := guard(t.Context(), net.ParseIP("192.0.2.10")); err != nil {
		t.Fatalf("guard denied initial IP: %v", err)
	}

	currentTime = currentTime.Add(time.Minute)

	if err := guard(t.Context(), net.ParseIP("192.0.2.11")); err != nil {
		t.Fatalf("guard denied refreshed IP: %v", err)
	}

	if err := guard(t.Context(), net.ParseIP("192.0.2.10")); err == nil {
		t.Fatal("guard allowed IP removed by successful refresh")
	}

	if got := resolver.CallCount(); got != 2 {
		t.Fatalf("resolver calls = %d, want 2", got)
	}
}

func TestBuildIrisH3DialGuardConcurrentDialsUseStaleAllowsetDuringRefresh(t *testing.T) {
	start := time.Unix(1_700_000_000, 0)
	currentTime := start
	refreshStarted := make(chan struct{})
	releaseRefresh := make(chan struct{})
	resolver := &fakeIrisH3DialResolver{responses: []fakeIrisH3DialResolveResponse{
		{ips: []net.IPAddr{{IP: net.ParseIP("192.0.2.10")}}},
		{started: refreshStarted, release: releaseRefresh, ips: []net.IPAddr{{IP: net.ParseIP("192.0.2.11")}}},
	}}

	guard := buildIrisH3DialGuardWithResolver(
		t.Context(),
		"https://iris.internal:31001",
		nil,
		resolver,
		func() time.Time { return currentTime },
		time.Minute,
	)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuardWithResolver returned nil")
	}

	currentTime = start.Add(time.Minute)

	refreshResult := make(chan error, 1)

	go func() {
		refreshResult <- guard(t.Context(), net.ParseIP("192.0.2.11"))
	}()

	select {
	case <-refreshStarted:
	case <-time.After(time.Second):
		close(releaseRefresh)
		t.Fatal("expired allowset did not start refresh")
	}

	staleResults, blocked := runStaleIrisH3DialsDuringRefresh(t, guard, releaseRefresh)

	for err := range staleResults {
		if err != nil {
			t.Errorf("guard denied stale IP during refresh: %v", err)
		}
	}

	if err := <-refreshResult; err != nil {
		t.Errorf("guard denied refreshed IP: %v", err)
	}

	if blocked {
		t.Fatal("concurrent dial blocked while hostname refresh was in progress")
	}

	if got := resolver.CallCount(); got != 2 {
		t.Fatalf("resolver calls = %d, want 2", got)
	}
}

func runStaleIrisH3DialsDuringRefresh(t *testing.T, guard func(context.Context, net.IP) error, releaseRefresh chan struct{}) (chan error, bool) {
	t.Helper()

	const concurrentDials = 16

	staleResults := make(chan error, concurrentDials)

	var staleDials sync.WaitGroup

	staleDials.Add(concurrentDials)

	for range concurrentDials {
		go func() {
			defer staleDials.Done()

			staleResults <- guard(t.Context(), net.ParseIP("192.0.2.10"))
		}()
	}

	staleDialsDone := make(chan struct{})

	go func() {
		staleDials.Wait()
		close(staleDialsDone)
	}()

	blocked := false

	select {
	case <-staleDialsDone:
	case <-time.After(time.Second):
		blocked = true
	}

	close(releaseRefresh)

	if blocked {
		<-staleDialsDone
	}

	close(staleResults)

	return staleResults, blocked
}

func TestBuildIrisH3DialGuardRefreshDetachesCancellationAndPreservesValues(t *testing.T) {
	start := time.Unix(1_700_000_000, 0)
	currentTime := start
	refreshStarted := make(chan struct{})
	releaseRefresh := make(chan struct{})
	refreshFinished := make(chan struct{})
	resolver := &fakeIrisH3DialResolver{responses: []fakeIrisH3DialResolveResponse{
		{ips: []net.IPAddr{{IP: net.ParseIP("192.0.2.10")}}},
		{
			started:      refreshStarted,
			release:      releaseRefresh,
			finished:     refreshFinished,
			contextKey:   irisH3DialGuardContextKey{},
			contextValue: "dial-value",
			ips:          []net.IPAddr{{IP: net.ParseIP("192.0.2.11")}},
		},
	}}

	guard := buildIrisH3DialGuardWithResolver(
		t.Context(),
		"https://iris.internal:31001",
		nil,
		resolver,
		func() time.Time { return currentTime },
		time.Minute,
	)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuardWithResolver returned nil")
	}

	currentTime = start.Add(time.Minute)

	ctx, cancel := context.WithCancel(context.WithValue(t.Context(), irisH3DialGuardContextKey{}, "dial-value"))
	cancel()

	dialResult := make(chan error, 1)

	go func() {
		dialResult <- guard(ctx, net.ParseIP("192.0.2.10"))
	}()

	select {
	case <-refreshStarted:
	case <-time.After(time.Second):
		close(releaseRefresh)
		t.Fatal("canceled dial did not start detached refresh")
	}

	select {
	case err := <-dialResult:
		if err != nil {
			t.Fatalf("canceled dial denied stale allowed IP: %v", err)
		}
	case <-time.After(time.Second):
		close(releaseRefresh)
		t.Fatal("canceled dial blocked behind detached refresh")
	}

	close(releaseRefresh)

	select {
	case <-refreshFinished:
	case <-time.After(time.Second):
		t.Fatal("detached refresh did not complete")
	}

	if got := resolver.LastContextError(); got != nil {
		t.Fatalf("resolver context error = %v, want nil", got)
	}

	if got := resolver.LastContextValue(); got != "dial-value" {
		t.Fatalf("resolver context value = %v, want dial-value", got)
	}
}

type irisH3DialGuardContextKey struct{}

func TestBuildIrisH3DialGuardKeepsStaleAllowsetAfterRefreshFailure(t *testing.T) {
	resolver := &fakeIrisH3DialResolver{responses: []fakeIrisH3DialResolveResponse{
		{ips: []net.IPAddr{{IP: net.ParseIP("192.0.2.10")}}},
		{err: errors.New("temporary dns failure")},
	}}
	currentTime := time.Unix(1_700_000_000, 0)

	var logs bytes.Buffer

	guard := buildIrisH3DialGuardWithResolver(
		t.Context(),
		"https://iris.internal:31001",
		slog.New(slog.NewTextHandler(&logs, nil)),
		resolver,
		func() time.Time { return currentTime },
		time.Minute,
	)
	if guard == nil {
		t.Fatal("buildIrisH3DialGuardWithResolver returned nil")
	}

	currentTime = currentTime.Add(time.Minute)

	if err := guard(t.Context(), net.ParseIP("192.0.2.10")); err != nil {
		t.Fatalf("guard denied stale allowed IP after refresh failure: %v", err)
	}

	if err := guard(t.Context(), net.ParseIP("192.0.2.11")); err == nil {
		t.Fatal("guard allowed unknown IP after refresh failure")
	}

	if got := resolver.CallCount(); got != 2 {
		t.Fatalf("resolver calls = %d, want 2", got)
	}

	logOutput := logs.String()
	if !strings.Contains(logOutput, "iris_h3_dial_guard_refresh_failed") || !strings.Contains(logOutput, "target=iris.internal") || !strings.Contains(logOutput, "temporary dns failure") {
		t.Fatalf("refresh failure log = %q", logOutput)
	}
}
