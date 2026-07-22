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
		c.validateIrisWorkerProfileFadeout(),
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
		c.validateIrisWorkerProfileFadeout(),
	); err != nil {
		return fmt.Errorf("validate bot config: %w", err)
	}

	return nil
}

func (c *Config) validateDatabase() []string {
	var problems []string

	problems = appendRequiredString(problems, c.DatabaseURL, "DATABASE_URL is required")
	problems = appendMinInt(problems, c.DatabaseMaxOpenConns, 1, "DATABASE_MAX_OPEN_CONNS must be >= 1")

	if c.DatabaseMaxIdleConns < 0 {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be >= 0")
	}

	if c.DatabaseMaxIdleConns > c.DatabaseMaxOpenConns {
		problems = append(problems, "DATABASE_MAX_IDLE_CONNS must be <= DATABASE_MAX_OPEN_CONNS")
	}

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
