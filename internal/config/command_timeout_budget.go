package config

import (
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/workerbudget"
)

type commandAskTimeoutBudget = workerbudget.AskTimeoutBudget

func calculateCommandAskTimeoutBudget(streamTimeout, cleanupTimeout time.Duration) (commandAskTimeoutBudget, error) {
	return workerbudget.CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout)
}

func minimumCommandAskJobTimeout(streamTimeout, cleanupTimeout time.Duration) time.Duration {
	budget, err := workerbudget.CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout)
	if err != nil {
		return 0
	}

	return budget.Minimum
}

func validateCommandAskTimeout(askTimeout, streamTimeout, cleanupTimeout time.Duration) error {
	return workerbudget.ValidateAskTimeout(askTimeout, streamTimeout, cleanupTimeout)
}

func (c *Config) validateCommandTimeoutBudget() []string {
	if c == nil {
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
	return workerbudget.DurationFromMilliseconds(name, value)
}

func durationMillisecondsCeil(value time.Duration) int {
	milliseconds, err := workerbudget.MillisecondsCeil("duration", value)
	if err != nil {
		return 0
	}

	return milliseconds
}
