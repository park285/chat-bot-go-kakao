package config

import "github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"

func (c *Config) validateCommandTimeoutBudget() []string {
	if c == nil {
		return nil
	}

	problems := make([]string, 0, 2)

	if err := workerbudget.ValidateAskTimeout(
		c.CommandAskJobTimeout,
		c.AIStreamTimeout,
		c.CommandCleanupTimeout,
		c.webSearchGroundingBudget(),
	); err != nil {
		problems = append(problems, err.Error())
	}

	if err := workerbudget.ValidateImageTimeout(c.CommandImageJobTimeout, workerbudget.MaxReferencedImageCount, workerbudget.ReferencedImageDownloadTimeout, c.ImageVisionTimeout); err != nil {
		problems = append(problems, err.Error())
	}

	return problems
}
