package queue

import (
	"errors"
	"fmt"
	"strconv"
	"strings"
	"time"
)

const (
	fieldPrompt = "prompt"
	fieldAnswer = "answer"
)

func parseTask(fields map[string]string) (CaptureTask, error) {
	var task CaptureTask

	when, err := parseOptionalTimestamp(fields["when"], "when")
	if err != nil {
		return task, fmt.Errorf("parse capture task timestamp: %w", err)
	}

	task.When = when
	task.CaptureID = strings.TrimSpace(fields["captureId"])
	task.RoomID = strings.TrimSpace(fields["roomId"])
	task.UserID = strings.TrimSpace(fields["userId"])
	task.ThreadID = strings.TrimSpace(fields["threadId"])
	task.Prompt = fields[fieldPrompt]
	task.Answer = fields[fieldAnswer]
	task.ModelAnswer = fields["modelAnswer"]
	task.Model = strings.TrimSpace(fields["model"])
	task.LastError = fields["lastError"]

	failedAt, err := parseOptionalTimestamp(fields["failedAt"], "failedAt")
	if err != nil {
		return task, fmt.Errorf("parse capture task failedAt: %w", err)
	}

	task.FailedAt = failedAt

	attempts, err := parseOptionalInt(fields["attempts"], "attempts")
	if err != nil {
		return task, fmt.Errorf("parse capture task attempts: %w", err)
	}

	task.Attempts = attempts
	if task.RoomID == "" || strings.TrimSpace(task.Prompt) == "" {
		return task, errors.New("capture task missing roomId or prompt")
	}

	if task.When.IsZero() {
		task.When = time.Now().UTC()
	}

	return task, nil
}

func parseOptionalTimestamp(raw, field string) (time.Time, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return time.Time{}, nil
	}

	parsed, err := time.Parse(time.RFC3339Nano, trimmed)
	if err != nil {
		return time.Time{}, fmt.Errorf("parse %s: %w", field, err)
	}

	return parsed.UTC(), nil
}

func parseOptionalInt(raw, field string) (int, error) {
	trimmed := strings.TrimSpace(raw)
	if trimmed == "" {
		return 0, nil
	}

	parsed, err := strconv.Atoi(trimmed)
	if err != nil {
		return 0, fmt.Errorf("parse %s: %w", field, err)
	}

	return parsed, nil
}

func taskFields(task *CaptureTask) map[string]string {
	if task == nil {
		return map[string]string{}
	}

	fields := map[string]string{
		"captureId":   strings.TrimSpace(task.CaptureID),
		"roomId":      strings.TrimSpace(task.RoomID),
		"userId":      strings.TrimSpace(task.UserID),
		"threadId":    strings.TrimSpace(task.ThreadID),
		fieldPrompt:   task.Prompt,
		fieldAnswer:   task.Answer,
		"modelAnswer": task.ModelAnswer,
		"model":       strings.TrimSpace(task.Model),
		"when":        task.When.UTC().Format(time.RFC3339Nano),
		"attempts":    strconv.Itoa(task.Attempts),
	}
	if trimmed := strings.TrimSpace(task.LastError); trimmed != "" {
		fields["lastError"] = trimmed
	}

	if !task.FailedAt.IsZero() {
		fields["failedAt"] = task.FailedAt.UTC().Format(time.RFC3339Nano)
	}

	return fields
}
