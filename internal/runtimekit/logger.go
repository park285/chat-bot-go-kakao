package runtimekit

import (
	"fmt"
	"io"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
	"time"

	"github.com/lmittmann/tint"
	"gopkg.in/natefinch/lumberjack.v2"

	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

func NewLogger(level slog.Level, _, dir, fileName string) (*slog.Logger, io.Closer, error) {
	logger, closer, err := newLoggerWithStdout(os.Stdout, level, dir, fileName)
	if err != nil {
		return nil, nil, fmt.Errorf("create logger: %w", err)
	}

	return logger, closer, nil
}

func newLoggerWithStdout(stdout io.Writer, level slog.Level, dir, fileName string) (*slog.Logger, io.Closer, error) {
	if strings.TrimSpace(dir) == "" {
		dir = "logs"
	}

	if strings.TrimSpace(fileName) == "" {
		fileName = "bot.log"
	}

	if err := os.MkdirAll(dir, 0o750); err != nil {
		return nil, nil, fmt.Errorf("create log dir: %w", err)
	}

	logFile := &lumberjack.Logger{
		Filename:   filepath.Join(dir, fileName),
		MaxSize:    50,
		MaxBackups: 3,
		MaxAge:     14,
		Compress:   true,
	}

	asyncStdout := newAsyncDropWriter(stdout, asyncStdoutQueueDepth)
	writer := io.MultiWriter(asyncStdout, logFile)
	handler := tint.NewHandler(writer, &tint.Options{
		Level:      level,
		TimeFormat: time.RFC3339,
		AddSource:  true,
		NoColor:    true,
		ReplaceAttr: func(_ []string, attr slog.Attr) slog.Attr {
			if attr.Key != slog.TimeKey || attr.Value.Kind() != slog.KindTime {
				return attr
			}

			return slog.Attr{
				Key:   attr.Key,
				Value: slog.TimeValue(attr.Value.Time().In(bottypes.KSTZone)),
			}
		},
	})
	logger := slog.New(handler)
	slog.SetDefault(logger)
	logger.Info("file_logging_enabled", slog.String("path", logFile.Filename))

	return logger, multiCloser{asyncStdout, logFile}, nil
}
