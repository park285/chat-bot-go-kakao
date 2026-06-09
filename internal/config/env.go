package config

import (
	"bufio"
	"errors"
	"fmt"
	"log/slog"
	"os"
	"path/filepath"
	"strings"
)

func parseLogLevel(raw string) (slog.Level, error) {
	switch strings.ToLower(strings.TrimSpace(raw)) {
	case "debug":
		return slog.LevelDebug, nil
	case "info", "":
		return slog.LevelInfo, nil
	case "warn", "warning":
		return slog.LevelWarn, nil
	case "error":
		return slog.LevelError, nil
	default:
		return slog.LevelInfo, fmt.Errorf("invalid LOG_LEVEL %q", raw)
	}
}

func validAdminRole(value string) bool {
	switch strings.ToLower(strings.TrimSpace(value)) {
	case "viewer", "operator", "admin":
		return true
	default:
		return false
	}
}

func loadDotEnvFile(path string) error {
	openedPath, err := validateDotEnvReadablePath(path)
	if err != nil {
		if errors.Is(err, os.ErrNotExist) {
			return nil
		}

		return fmt.Errorf("open dotenv file %s: %w", path, err)
	}

	//nolint:gosec // Path is normalized and validated as a regular file by validateDotEnvReadablePath.
	file, err := os.Open(openedPath)
	if err != nil {
		return fmt.Errorf("open dotenv file %s: %w", path, err)
	}

	scanner := bufio.NewScanner(file)

	var scanErr error

	for scanner.Scan() {
		if err := applyLoadedDotEnvLine(strings.TrimSpace(scanner.Text()), path); err != nil {
			scanErr = fmt.Errorf("apply dotenv line from %s: %w", path, err)
			break
		}
	}

	if scanErr == nil {
		if err := scanner.Err(); err != nil {
			scanErr = fmt.Errorf("scan dotenv file %s: %w", path, err)
		}
	}

	if err := file.Close(); err != nil && scanErr == nil {
		return fmt.Errorf("close dotenv file %s: %w", path, err)
	}

	return scanErr
}

func applyLoadedDotEnvLine(line, path string) error {
	if line == "" || strings.HasPrefix(line, "#") {
		return nil
	}

	if after, ok := strings.CutPrefix(line, "export "); ok {
		line = strings.TrimSpace(after)
	}

	key, value, ok := strings.Cut(line, "=")
	if !ok {
		return nil
	}

	key = strings.TrimSpace(key)
	if key == "" {
		return nil
	}

	if _, exists := os.LookupEnv(key); exists {
		return nil
	}

	if err := os.Setenv(key, trimLoadedDotEnvValue(strings.TrimSpace(value))); err != nil {
		return fmt.Errorf("set env %s from %s: %w", key, path, err)
	}

	return nil
}

func validateDotEnvReadablePath(path string) (string, error) {
	cleaned := filepath.Clean(strings.TrimSpace(path))
	if cleaned == "" || cleaned == "." {
		return "", errors.New("dotenv path is required")
	}

	info, err := os.Stat(cleaned)
	if err != nil {
		return "", fmt.Errorf("stat dotenv path %s: %w", cleaned, err)
	}

	if !info.Mode().IsRegular() {
		return "", fmt.Errorf("path %s is not a regular file", cleaned)
	}

	return cleaned, nil
}

func trimLoadedDotEnvValue(value string) string {
	if len(value) >= 2 {
		if (value[0] == '"' && value[len(value)-1] == '"') || (value[0] == '\'' && value[len(value)-1] == '\'') {
			return value[1 : len(value)-1]
		}
	}

	return value
}
