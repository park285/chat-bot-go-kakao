package app

import (
	"fmt"
	"io"
	"log/slog"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/runtimekit"
)

const defaultLogFileName = "bot.log"

func newLogger(level slog.Level, format, dir, fileName string, rotation runtimekit.LogRotation) (*slog.Logger, io.Closer, error) {
	if strings.TrimSpace(fileName) == "" {
		fileName = defaultLogFileName
	}

	logger, closer, err := runtimekit.NewLogger(level, format, dir, fileName, rotation)
	if err != nil {
		return nil, nil, fmt.Errorf("create app logger: %w", err)
	}

	return logger, closer, nil
}

func NewLoggerForReuse(level slog.Level, format, dir, fileName string, rotation runtimekit.LogRotation) (*slog.Logger, io.Closer, error) {
	logger, closer, err := newLogger(level, format, dir, fileName, rotation)
	if err != nil {
		return nil, nil, fmt.Errorf("create reusable logger: %w", err)
	}

	return logger, closer, nil
}
