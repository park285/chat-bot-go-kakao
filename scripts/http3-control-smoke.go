//go:build ignore

package main

import (
	"context"
	"errors"
	"fmt"
	"io"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/park285/shared-go/core/envutil"
	"github.com/park285/shared-go/transport/h3"
)

func main() {
	if err := run(); err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}
}

func run() error {
	baseURL := strings.TrimRight(envutil.String("IRIS_BASE_URL", ""), "/")
	caFile := envutil.String("IRIS_H3_CA_FILE", "")
	serverName := envutil.String("IRIS_H3_SERVER_NAME", "")

	if baseURL == "" || caFile == "" {
		return errors.New("IRIS_BASE_URL and IRIS_H3_CA_FILE are required")
	}

	client, closeClient, err := h3.NewClient(10*time.Second, h3.ClientOptions{
		CACertFile: caFile,
		ServerName: serverName,
	})
	if err != nil {
		return fmt.Errorf("create HTTP/3 client: %w", err)
	}

	defer closeClient()

	req, err := http.NewRequestWithContext(context.Background(), http.MethodGet, baseURL+"/ready", http.NoBody)
	if err != nil {
		return fmt.Errorf("create /ready request: %w", err)
	}

	resp, err := client.Do(req)
	if err != nil {
		return fmt.Errorf("GET /ready over HTTP/3: %w", err)
	}

	defer func() { _ = resp.Body.Close() }()

	body, err := io.ReadAll(io.LimitReader(resp.Body, 4096))
	if err != nil {
		return fmt.Errorf("read response body: %w", err)
	}

	if resp.StatusCode != http.StatusOK {
		return fmt.Errorf("GET /ready status=%d body=%s", resp.StatusCode, strings.TrimSpace(string(body)))
	}

	fmt.Printf("HTTP/3 /ready ok: status=%d body=%s\n", resp.StatusCode, strings.TrimSpace(string(body)))

	return nil
}
