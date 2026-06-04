package runtimekit

import (
	"fmt"
	"log/slog"
	"runtime/debug"
)

func RecoverLogged(logger *slog.Logger, name string, fn func()) {
	defer func() {
		r := recover()
		if r == nil {
			return
		}

		if logger == nil {
			logger = slog.Default()
		}

		logger.Error("goroutine_panic_recovered",
			slog.String("goroutine", name),
			slog.String("panic", fmt.Sprint(r)),
			slog.String("stack", string(debug.Stack())),
		)
	}()

	fn()
}
