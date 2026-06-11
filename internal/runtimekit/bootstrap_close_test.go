package runtimekit

import (
	"context"
	"errors"
	"reflect"
	"strings"
	"testing"
)

type runtimekitCloser struct {
	err    error
	closed bool
}

func (c *runtimekitCloser) Close() error {
	c.closed = true
	return c.err
}

func TestCollectRuntimeTailCloseErrors(t *testing.T) {
	t.Parallel()

	traceErr := errors.New("trace close failed")
	logErr := errors.New("log close failed")
	logCloser := &runtimekitCloser{err: logErr}
	valkeyClosed := false

	errs := CollectRuntimeTailCloseErrors(t.Context(), func(context.Context) error {
		return traceErr
	}, logCloser, func() {
		valkeyClosed = true
	})

	if !reflect.DeepEqual(errs, []string{traceErr.Error(), logErr.Error()}) {
		t.Fatalf("CollectRuntimeTailCloseErrors() = %#v, want trace and log errors", errs)
	}

	if !logCloser.closed || !valkeyClosed {
		t.Fatalf("close calls = log:%v valkey:%v, want both true", logCloser.closed, valkeyClosed)
	}
}

func TestRuntimeBootstrapCloseAggregatesErrorsAndClearsClosers(t *testing.T) {
	t.Parallel()

	if err := (*RuntimeBootstrap)(nil).Close(t.Context()); err != nil {
		t.Fatalf("nil RuntimeBootstrap.Close() error = %v, want nil", err)
	}

	traceErr := errors.New("trace failed")
	logErr := errors.New("log failed")
	logCloser := &runtimekitCloser{err: logErr}
	canceledCtx, cancel := context.WithCancel(t.Context())
	cancel()

	runtime := &RuntimeBootstrap{
		TraceShutdown: func(ctx context.Context) error {
			if ctx.Err() != nil {
				t.Fatalf("TraceShutdown ctx.Err() = %v, want nil", ctx.Err())
			}

			return traceErr
		},
		LogCloser: logCloser,
	}
	err := runtime.Close(canceledCtx)

	if err == nil || !strings.Contains(err.Error(), traceErr.Error()) || !strings.Contains(err.Error(), logErr.Error()) {
		t.Fatalf("RuntimeBootstrap.Close() error = %v, want aggregated trace and log errors", err)
	}

	if runtime.TraceShutdown != nil || runtime.LogCloser != nil || !logCloser.closed {
		t.Fatalf("RuntimeBootstrap after Close = %#v, log closed %v; want cleared fields", runtime, logCloser.closed)
	}
}
