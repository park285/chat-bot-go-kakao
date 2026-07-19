package securitye2e

import (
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

	defer func() { _ = root.Close() }()

	file, err := root.Open(filepath.Base(cleanPath))
	if err != nil {
		return nil, nil, fmt.Errorf("open file: %w", err)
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
