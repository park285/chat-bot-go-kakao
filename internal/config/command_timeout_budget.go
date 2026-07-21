package config

import (
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/workerbudget"
)

type commandAskTimeoutBudget = workerbudget.AskTimeoutBudget

func calculateCommandAskTimeoutBudget(streamTimeout, cleanupTimeout time.Duration) (commandAskTimeoutBudget, error) {
	budget, err := workerbudget.CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout)
	if err != nil {
		return commandAskTimeoutBudget{}, fmt.Errorf("calculate command ask timeout budget: %w", err)
	}

	return budget, nil
}

func minimumCommandAskJobTimeout(streamTimeout, cleanupTimeout time.Duration) time.Duration {
	budget, err := workerbudget.CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout)
	if err != nil {
		return 0
	}

	return budget.Minimum
}

func validateCommandAskTimeout(askTimeout, streamTimeout, cleanupTimeout time.Duration) error {
	if err := workerbudget.ValidateAskTimeout(askTimeout, streamTimeout, cleanupTimeout); err != nil {
		return fmt.Errorf("validate command ask timeout: %w", err)
	}

	return nil
}

func (c *Config) validateCommandTimeoutBudget() []string {
	if c == nil {
		return nil
	}

	// Config 검증은 worker profile 적용 전의 부분 builder에서도 사용된다.
	// command 값이 모두 0이면 profile 미적용으로 간주하고, 하나라도 있으면 전체 계약을 검증한다.
	if c.CommandAskJobTimeout == 0 && c.CommandCleanupTimeout == 0 {
		return nil
	}

	if err := workerbudget.ValidateAskTimeout(
		c.CommandAskJobTimeout,
		c.CLIProxyStreamTimeout,
		c.CommandCleanupTimeout,
	); err != nil {
		return []string{err.Error()}
	}

	return nil
}

func durationFromMillisecondsChecked(name string, value int) (time.Duration, error) {
	duration, err := workerbudget.DurationFromMilliseconds(name, value)
	if err != nil {
		return 0, fmt.Errorf("convert milliseconds to duration: %w", err)
	}

	return duration, nil
}

func durationMillisecondsCeil(value time.Duration) int {
	milliseconds, err := workerbudget.MillisecondsCeil("duration", value)
	if err != nil {
		return 0
	}

	return milliseconds
}
