package config

import "github.com/kapu/chat-bot-go-kakao/internal/platform/workerbudget"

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
		if err := workerbudget.ValidateImageTimeout(c.CommandImageJobTimeout, workerbudget.MaxReferencedImageCount, workerbudget.ReferencedImageDownloadTimeout, c.ImageVisionTimeout); err != nil {
			problems = append(problems, err.Error())
		}
	}

	return problems
}
