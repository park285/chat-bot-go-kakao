package cliproxy

import (
	"fmt"
	"io"
)

const maxProviderErrorDrainBytes = 4096

func contentFreeProviderStatusError(body io.Reader, operation string, statusCode int) error {
	if _, err := io.Copy(io.Discard, io.LimitReader(body, maxProviderErrorDrainBytes)); err != nil {
		return fmt.Errorf("discard %s error body: %w", operation, err)
	}

	return fmt.Errorf("%s status %d", operation, statusCode)
}
