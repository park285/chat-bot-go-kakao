package runtimekit

import (
	"context"
	"io"
)

func CollectRuntimeTailCloseErrors(ctx context.Context, traceShutdown func(context.Context) error, logCloser io.Closer, closeValkey func()) []string {
	var errs []string

	if traceShutdown != nil {
		if err := traceShutdown(ctx); err != nil {
			errs = append(errs, err.Error())
		}
	}

	if logCloser != nil {
		if err := logCloser.Close(); err != nil {
			errs = append(errs, err.Error())
		}
	}

	if closeValkey != nil {
		closeValkey()
	}

	return errs
}
