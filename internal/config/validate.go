package config

import (
	"errors"
	"fmt"
	"strings"
)

func (c *Config) Validate() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateDatabase(),
		c.validateBotSpecific(),
		c.validateCommandTimeoutBudget(),
		c.validateBotMentionInbox(),
		c.validateStackWorkerProfile(),
	); err != nil {
		return fmt.Errorf("validate config: %w", err)
	}

	return nil
}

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
	var problems []string

	problems = appendRequiredString(problems, c.DatabaseURL, "DATABASE_URL is required")
	problems = appendMinInt(problems, c.DatabaseMaxOpenConns, 2, "DATABASE_MAX_OPEN_CONNS must be >= 2 for one reserved control connection")

	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxLifetime), "DATABASE_CONN_MAX_LIFETIME must be > 0")
	problems = appendPositiveDuration(problems, int64(c.DatabaseConnMaxIdleTime), "DATABASE_CONN_MAX_IDLE_TIME must be > 0")

	return problems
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
