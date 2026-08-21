package config

import (
	"fmt"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"
)

func calculateCommandAskTimeoutBudget(streamTimeout, cleanupTimeout, groundingTimeout time.Duration) (workerbudget.AskTimeoutBudget, error) {
	budget, err := workerbudget.CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout, groundingTimeout)
	if err != nil {
		return workerbudget.AskTimeoutBudget{}, fmt.Errorf("calculate command ask timeout budget: %w", err)
	}

	return budget, nil
}

func minimumCommandAskJobTimeout(streamTimeout, cleanupTimeout, groundingTimeout time.Duration) time.Duration {
	budget, err := workerbudget.CalculateAskTimeoutBudget(streamTimeout, cleanupTimeout, groundingTimeout)
	if err != nil {
		return 0
	}

	return budget.Minimum
}

func validateCommandAskTimeout(askTimeout, streamTimeout, cleanupTimeout, groundingTimeout time.Duration) error {
	if err := workerbudget.ValidateAskTimeout(askTimeout, streamTimeout, cleanupTimeout, groundingTimeout); err != nil {
		return fmt.Errorf("validate command ask timeout: %w", err)
	}

	return nil
}

func calculateCommandImageTimeoutBudget(visionTimeout time.Duration) (workerbudget.ImageTimeoutBudget, error) {
	budget, err := workerbudget.CalculateImageTimeoutBudget(
		workerbudget.MaxReferencedImageCount,
		workerbudget.ReferencedImageDownloadTimeout,
		visionTimeout,
	)
	if err != nil {
		return workerbudget.ImageTimeoutBudget{}, fmt.Errorf("calculate command image timeout budget: %w", err)
	}

	return budget, nil
}

func minimumCommandImageJobTimeout(visionTimeout time.Duration) time.Duration {
	budget, err := calculateCommandImageTimeoutBudget(visionTimeout)
	if err != nil {
		return 0
	}

	return budget.Minimum
}

func validateCommandImageTimeout(imageTimeout, visionTimeout time.Duration) error {
	if err := workerbudget.ValidateImageTimeout(
		imageTimeout,
		workerbudget.MaxReferencedImageCount,
		workerbudget.ReferencedImageDownloadTimeout,
		visionTimeout,
	); err != nil {
		return fmt.Errorf("validate command image timeout: %w", err)
	}

	return nil
}

func (c *Config) validateCommandTimeoutBudget() []string {
	if c == nil {
		return nil
	}

	// Config 검증은 worker profile 적용 전의 부분 builder에서도 사용된다.
	// command 값이 모두 0이면 profile 미적용으로 간주하고, 하나라도 있으면 전체 계약을 검증한다.
	if c.CommandAskJobTimeout == 0 && c.CommandCleanupTimeout == 0 && c.CommandImageJobTimeout == 0 {
		return nil
	}

	problems := make([]string, 0, 2)

	if c.CommandAskJobTimeout != 0 || c.CommandCleanupTimeout != 0 {
		if err := workerbudget.ValidateAskTimeout(
			c.CommandAskJobTimeout,
			c.CLIProxyStreamTimeout,
			c.CommandCleanupTimeout,
			c.webSearchGroundingBudget(),
		); err != nil {
			problems = append(problems, err.Error())
		}
	}

	if c.CommandImageJobTimeout != 0 {
		if err := validateCommandImageTimeout(c.CommandImageJobTimeout, c.ImageVisionTimeout); err != nil {
			problems = append(problems, err.Error())
		}
	}

	return problems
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
