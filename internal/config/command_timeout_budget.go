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

	// Config validation is also used by tests and partial builders before a
	// worker profile has been applied. Treat the all-zero command pair as
	// "profile absent"; once either field is present, require the complete
	// provider + cleanup contract and fail closed on partial configuration.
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
	return workerbudget.DurationFromMilliseconds(name, value)
}

func durationMillisecondsCeil(value time.Duration) int {
	milliseconds, err := workerbudget.MillisecondsCeil("duration", value)
	if err != nil {
		return 0
	}

	return milliseconds
}
