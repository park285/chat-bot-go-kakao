package securitye2e

import (
	"errors"
	"fmt"
	"os"
	"path/filepath"
)

func openRegularFile(path string) (*os.File, os.FileInfo, error) {
	cleanPath := filepath.Clean(path)

	root, err := os.OpenRoot(filepath.Dir(cleanPath))
	if err != nil {
		return nil, nil, fmt.Errorf("open parent directory: %w", err)
	}

	file, err := root.Open(filepath.Base(cleanPath))

	closeErr := root.Close()

	if err != nil {
		return nil, nil, errors.Join(fmt.Errorf("open file: %w", err), closeErr)
	}

	if closeErr != nil {
		return nil, nil, errors.Join(fmt.Errorf("close parent directory: %w", closeErr), file.Close())
	}

	info, err := file.Stat()
	if err != nil {
		_ = file.Close()

		return nil, nil, fmt.Errorf("stat open file: %w", err)
	}

	if !info.Mode().IsRegular() {
		_ = file.Close()

		return nil, nil, fmt.Errorf("path is not a regular file: %s", filepath.Base(cleanPath))
	}

	return file, info, nil
}
