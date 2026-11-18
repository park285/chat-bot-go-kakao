package runtimekit

import (
	"fmt"
	"io"
	"log/slog"
	"strings"

	"github.com/park285/shared-go/v2/pkg/logging"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
)

type LogRotation struct {
	MaxSizeMB  int
	MaxBackups int
	MaxAgeDays int
	Compress   bool
}

// privacyLogKeys는 shared-go logging이 값을 가리는 ChatBotGo 업무 식별자 키다. 방·스레드 원문은 가리고,
// user_id는 호출부가 privacylog.Ref 해시로 남겨 상관관계를 유지하므로 여기에 넣지 않는다.
var privacyLogKeys = []string{"room", "thread_id", "session_thread_id"}

func NewLogger(level slog.Level, format, dir, fileName string, rotation LogRotation) (*slog.Logger, io.Closer, error) {
	if strings.TrimSpace(dir) == "" {
		dir = config.DefaultLogDir
	}

	if strings.TrimSpace(fileName) == "" {
		fileName = config.DefaultLogFile
	}

	logger, closer, err := logging.EnableFileLoggingWithOptions(logging.Config{
		Level:      logLevelName(level),
		Format:     format,
		Dir:        dir,
		MaxSizeMB:  rotation.MaxSizeMB,
		MaxBackups: rotation.MaxBackups,
		MaxAgeDays: rotation.MaxAgeDays,
		Compress:   rotation.Compress,
	}, fileName, logging.Options{AsyncStdout: true, PrivacyKeys: privacyLogKeys})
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
