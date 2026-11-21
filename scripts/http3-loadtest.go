//go:build ignore

package main

import (
	"context"
	"crypto/tls"
	"crypto/x509"
	"flag"
	"fmt"
	"io"
	"net/http"
	"os"
	"slices"
	"sync"
	"time"

	"github.com/quic-go/quic-go"
	"github.com/quic-go/quic-go/http3"
)

func main() {
	os.Exit(run())
}

func run() int {
	var (
		targetURL     string
		caFile        string
		serverName    string
		transportName string
		duration      time.Duration
		concurrency   int
		timeout       time.Duration
	)

	flag.StringVar(&targetURL, "url", "", "HTTP/3 URL to GET")
	flag.StringVar(&caFile, "ca", "", "PEM CA file")
	flag.StringVar(&serverName, "server-name", "", "TLS server name override")
	flag.StringVar(&transportName, "transport", "h3", "transport: h3 or http1")
	flag.DurationVar(&duration, "duration", 30*time.Second, "test duration")
	flag.IntVar(&concurrency, "concurrency", 8, "concurrent workers")
	flag.DurationVar(&timeout, "timeout", 10*time.Second, "per-request timeout")
	flag.Parse()

	if targetURL == "" {
		fatalf("-url is required")
	}

	if concurrency <= 0 {
		fatalf("-concurrency must be positive")
	}

	if duration <= 0 {
		fatalf("-duration must be positive")
	}

	roundTripper, closer := buildTransport(transportName, caFile, serverName)
	if closer != nil {
		defer func() { _ = closer.Close() }()
	}

	client := &http.Client{
		Transport: roundTripper,
		Timeout:   timeout,
	}

	ctx := context.Background()
	stopCtx, stopCancel := context.WithTimeout(ctx, duration)

	defer stopCancel()

	results := loadResults{latencies: make([]time.Duration, 0, concurrency*128)}

	var wg sync.WaitGroup

	for range concurrency {
		wg.Go(func() {
			for stopCtx.Err() == nil {
				results.record(measureRequest(ctx, client, targetURL, timeout))
			}
		})
	}

	wg.Wait()

	results.printSummary(transportName, targetURL, duration, concurrency)

	if len(results.latencies) == 0 || results.failCount > 0 {
		return 1
	}

	return 0
}

type loadResults struct {
	mu             sync.Mutex
	latencies      []time.Duration
	bytesRead      int64
	failCount      int
	statusFailures int
	firstErr       error
}

type measurement struct {
	latency   time.Duration
	bytesRead int64
	status    int
}

func (r *loadResults) printSummary(transportName, targetURL string, duration time.Duration, concurrency int) {
	slices.Sort(r.latencies)

	summary := latencySummary(r.latencies)
	totalOK := len(r.latencies)
	rps := float64(totalOK) / duration.Seconds()

	fmt.Printf("transport=%s url=%s duration=%s concurrency=%d total=%d ok=%d fail=%d status_fail=%d rps=%.2f bytes=%d\n",
		transportName, targetURL, duration, concurrency, totalOK+r.failCount, totalOK, r.failCount, r.statusFailures, rps, r.bytesRead)
	fmt.Printf("latency min=%s p50=%s p95=%s p99=%s max=%s\n",
		summary.min, summary.p50, summary.p95, summary.p99, summary.max)

	if r.firstErr != nil {
		fmt.Printf("first_error=%v\n", r.firstErr)
	}
}

func (r *loadResults) record(m measurement, err error) {
	r.mu.Lock()
	defer r.mu.Unlock()

	if err == nil && (m.status < http.StatusOK || m.status >= http.StatusMultipleChoices) {
		r.statusFailures++

		err = fmt.Errorf("status %d", m.status)
	}

	if err != nil {
		r.failCount++
		if r.firstErr == nil {
			r.firstErr = err
		}

		return
	}

	r.bytesRead += m.bytesRead

	r.latencies = append(r.latencies, m.latency)
}

func measureRequest(ctx context.Context, client *http.Client, url string, timeout time.Duration) (measurement, error) {
	start := time.Now()
	reqCtx, cancel := context.WithTimeout(ctx, timeout)

	defer cancel()

	req, err := http.NewRequestWithContext(reqCtx, http.MethodGet, url, nil) //nolint:gocritic // quic-go는 본문이 nil일 때만 측정 경로에서 송신 고루틴과 8 KiB 버퍼를 생략한다.
	if err != nil {
		return measurement{}, fmt.Errorf("create request: %w", err)
	}

	resp, err := client.Do(req)
	if err != nil {
		return measurement{}, err
	}

	elapsed := time.Since(start)

	defer resp.Body.Close()

	n, err := io.Copy(io.Discard, io.LimitReader(resp.Body, 1<<20))
	if err != nil {
		return measurement{}, fmt.Errorf("read response: %w", err)
	}

	return measurement{latency: elapsed, bytesRead: n, status: resp.StatusCode}, nil
}

func buildTransport(name, caFile, serverName string) (http.RoundTripper, io.Closer) {
	switch name {
	case "h3", "http3":
		if caFile == "" {
			fatalf("-ca is required for h3")
		}

		roots := loadCertPool(caFile)
		transport := &http3.Transport{
			TLSClientConfig: &tls.Config{
				MinVersion: tls.VersionTLS13,
				RootCAs:    roots,
				ServerName: serverName,
			},
			QUICConfig: &quic.Config{
				InitialPacketSize: 1200,
			},
		}

		return transport, transport
	case "http1", "http":
		base, ok := http.DefaultTransport.(*http.Transport)
		if !ok {
			fatalf("unexpected default HTTP transport: %T", http.DefaultTransport)
		}

		transport := base.Clone()
		protocols := new(http.Protocols)
		protocols.SetHTTP1(true)

		transport.Protocols = protocols

		return transport, nil
	default:
		fatalf("unsupported transport: %s", name)

		return nil, nil
	}
}

func loadCertPool(caFile string) *x509.CertPool {
	roots := x509.NewCertPool()

	pemBytes, err := os.ReadFile(caFile) // #nosec G304 -- CA 파일 경로는 호출자가 -ca 인자로 직접 지정한다.
	if err != nil {
		fatalf("read ca: %v", err)
	}

	if !roots.AppendCertsFromPEM(pemBytes) {
		fatalf("ca file has no PEM certificates")
	}

	return roots
}

type latencyStats struct {
	min time.Duration
	p50 time.Duration
	p95 time.Duration
	p99 time.Duration
	max time.Duration
}

func latencySummary(latencies []time.Duration) latencyStats {
	if len(latencies) == 0 {
		return latencyStats{}
	}

	return latencyStats{
		min: latencies[0],
		p50: percentile(latencies, 0.50),
		p95: percentile(latencies, 0.95),
		p99: percentile(latencies, 0.99),
		max: latencies[len(latencies)-1],
	}
}

func percentile(sorted []time.Duration, p float64) time.Duration {
	if len(sorted) == 0 {
		return 0
	}

	index := int(float64(len(sorted)-1) * p)

	return sorted[index]
}

func fatalf(format string, args ...any) {
	fmt.Fprintf(os.Stderr, format+"\n", args...)
	os.Exit(1)
}
