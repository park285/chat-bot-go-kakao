package runtimekit

import (
	"fmt"
	"io"
	"log/slog"
	"strings"

	"github.com/park285/shared-go/v2/pkg/logging"
)

type LogRotation struct {
	MaxSizeMB  int
	MaxBackups int
	MaxAgeDays int
	Compress   bool
}

func NewLogger(level slog.Level, format, dir, fileName string, rotation LogRotation) (*slog.Logger, io.Closer, error) {
	if strings.TrimSpace(dir) == "" {
		dir = "logs"
	}

	if strings.TrimSpace(fileName) == "" {
		fileName = "bot.log"
	}

	logger, closer, err := logging.EnableFileLoggingWithOptions(logging.Config{
		Level:      logLevelName(level),
		Format:     format,
		Dir:        dir,
		MaxSizeMB:  rotation.MaxSizeMB,
		MaxBackups: rotation.MaxBackups,
		MaxAgeDays: rotation.MaxAgeDays,
		Compress:   rotation.Compress,
	}, fileName, logging.Options{OTel: true, AsyncStdout: true})
	if err != nil {
		return nil, nil, fmt.Errorf("create logger: %w", err)
	}

	slog.SetDefault(logger)

	return logger, closer, nil
}

func logLevelName(level slog.Level) string {
	switch {
	case level <= slog.LevelDebug:
		return "debug"
	case level <= slog.LevelInfo:
		return "info"
	case level <= slog.LevelWarn:
		return "warn"
	default:
		return "error"
	}
}
