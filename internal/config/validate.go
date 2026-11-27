package config

import (
	"errors"
	"fmt"
	"strings"
)

func (c *Config) ValidateBot() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateDatabase(),
		c.validateBotSpecific(),
		c.validateCommandTimeoutBudget(),
		c.validateBotMentionInbox(),
		c.validateStackWorkerProfile(),
	); err != nil {
		return fmt.Errorf("validate bot config: %w", err)
	}

	return nil
}

func (c *Config) validateStackWorkerProfile() []string {
	if c == nil || c.WorkerProfile == nil {
		return []string{"bot runtime requires STACK_WORKER_PROFILE_FILE"}
	}

	return nil
}

func (c *Config) validateDatabase() []string {
	return appendRequiredString(nil, c.StateDBPath, "STATE_DB_PATH is required")
}

func joinValidationProblems(groups ...[]string) error {
	total := 0

	for _, group := range groups {
		total += len(group)
	}

	if total == 0 {
		return nil
	}

	problems := make([]string, 0, total)

	for _, group := range groups {
		problems = append(problems, group...)
	}

	return errors.New(strings.Join(problems, "; "))
}
