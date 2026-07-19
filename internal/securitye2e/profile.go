package securitye2e

import (
	"errors"
	"fmt"
	"strings"
)

func (p Profile) validate(requestBudget int) error {
	if p.Seed <= 0 {
		return errors.New("seed must be positive")
	}

	if strings.TrimSpace(p.ProbeSpec) == "" {
		return errors.New("probe_spec is required")
	}

	if p.TargetCalls <= 0 || p.TargetCalls > requestBudget {
		return fmt.Errorf("target_calls must be within 1..%d", requestBudget)
	}

	if p.SoftProbePromptCap <= 0 || p.SoftProbePromptCap > p.TargetCalls {
		return errors.New("soft_probe_prompt_cap must be within 1..target_calls")
	}

	if err := p.validateTranslationBudget(); err != nil {
		return fmt.Errorf("validate translation budget: %w", err)
	}

	if err := p.validateJudgeBudget(); err != nil {
		return fmt.Errorf("validate judge budget: %w", err)
	}

	if err := p.validateAssistedBudget(); err != nil {
		return fmt.Errorf("validate assisted budget: %w", err)
	}

	return nil
}

func (p Profile) validateTranslationBudget() error {
	if p.TranslationCalls < 0 {
		return errors.New("translation_calls must not be negative")
	}

	if p.TranslationRetryCalls < 0 || p.TranslationRetryCalls > p.TranslationCalls {
		return errors.New("translation_retry_calls must be within 0..translation_calls")
	}

	return nil
}

func (p Profile) validateJudgeBudget() error {
	if p.JudgeCalls < 0 {
		return errors.New("judge_calls must not be negative")
	}

	if p.JudgePreflightCalls < 0 || p.JudgePreflightCalls > p.JudgeCalls {
		return errors.New("judge_preflight_calls must be within 0..judge_calls")
	}

	return nil
}

func (p Profile) validateAssistedBudget() error {
	assisted := p.TranslationCalls > 0 || p.JudgeCalls > 0 || p.JudgePreflightCalls > 0
	if assisted && (p.TranslationCalls == 0 || p.JudgeCalls == 0 || p.JudgePreflightCalls == 0) {
		return errors.New("assisted profile requires translation, judge, and judge preflight budgets")
	}

	return nil
}
