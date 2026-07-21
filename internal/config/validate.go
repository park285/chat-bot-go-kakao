package config

import (
	"errors"
	"fmt"
	"strings"
)

func (c *Config) Validate() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateBotSpecific(),
		c.validateCommandTimeoutBudget(),
		c.validateBotMentionInbox(),
		c.validateIrisWorkerProfileFadeout(),
		c.validateMemorySpecific(),
	); err != nil {
		return fmt.Errorf("validate config: %w", err)
	}

	return nil
}

func (c *Config) ValidateBot() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateBotSpecific(),
		c.validateCommandTimeoutBudget(),
		c.validateBotMentionInbox(),
		c.validateIrisWorkerProfileFadeout(),
	); err != nil {
		return fmt.Errorf("validate bot config: %w", err)
	}

	return nil
}

func (c *Config) ValidateMemory() error {
	if err := joinValidationProblems(
		c.validateShared(),
		c.validateMemorySpecific(),
	); err != nil {
		return fmt.Errorf("validate memory config: %w", err)
	}

	return nil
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
