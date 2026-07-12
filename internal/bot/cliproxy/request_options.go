package cliproxy

import "github.com/openai/openai-go/v3/option"

func completionRequestOptions(req *CompletionRequest) []option.RequestOption {
	if req == nil || !req.DisableRetries {
		return nil
	}

	return []option.RequestOption{option.WithMaxRetries(0)}
}
