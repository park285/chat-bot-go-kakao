//go:build ignore

package main

import (
	"context"
	"crypto/tls"
	"crypto/x509"
	"flag"
	"fmt"
	"io"
	"net"
	"net/http"
	"os"
	"sort"
	"sync"
	"sync/atomic"
	"time"

	"github.com/quic-go/quic-go"
	"github.com/quic-go/quic-go/http3"
	"golang.org/x/net/http2"
)

func main() {
	var targetURL string
	var caFile string
	var serverName string
	var transportName string
	var duration time.Duration
	var concurrency int
	var timeout time.Duration

	flag.StringVar(&targetURL, "url", "", "HTTP/3 URL to GET")
	flag.StringVar(&caFile, "ca", "", "PEM CA file")
	flag.StringVar(&serverName, "server-name", "", "TLS server name override")
	flag.StringVar(&transportName, "transport", "h3", "transport: h3, h2c, or http1")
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

	stopCtx, stopCancel := context.WithTimeout(context.Background(), duration)
	defer stopCancel()

	var okCount atomic.Int64
	var failCount atomic.Int64
	var statusFailures atomic.Int64
	var bytesRead atomic.Int64
	var firstErr atomic.Value
	var latMu sync.Mutex
	latencies := make([]time.Duration, 0, concurrency*128)

	var wg sync.WaitGroup
	for i := 0; i < concurrency; i++ {
		wg.Add(1)
		go func() {
			defer wg.Done()
			for {
				select {
				case <-stopCtx.Done():
					return
				default:
				}

				start := time.Now()
				reqCtx, cancel := context.WithTimeout(context.Background(), timeout)
				req, err := http.NewRequestWithContext(reqCtx, http.MethodGet, targetURL, nil)
				if err != nil {
					cancel()
					failCount.Add(1)
					storeFirstErr(&firstErr, err)
					continue
				}

				resp, err := client.Do(req)
				elapsed := time.Since(start)
				if err != nil {
					cancel()
					failCount.Add(1)
					storeFirstErr(&firstErr, err)
					continue
				}

				n, readErr := io.Copy(io.Discard, io.LimitReader(resp.Body, 1<<20))
				_ = resp.Body.Close()
				cancel()
				if readErr != nil {
					failCount.Add(1)
					storeFirstErr(&firstErr, readErr)
					continue
				}
				if resp.StatusCode < 200 || resp.StatusCode >= 300 {
					statusFailures.Add(1)
					failCount.Add(1)
					storeFirstErr(&firstErr, fmt.Errorf("status %d", resp.StatusCode))
					continue
				}

				bytesRead.Add(n)
				okCount.Add(1)
				latMu.Lock()
				latencies = append(latencies, elapsed)
				latMu.Unlock()
			}
		}()
	}

	wg.Wait()

	latMu.Lock()
	sort.Slice(latencies, func(i, j int) bool { return latencies[i] < latencies[j] })
	summary := latencySummary(latencies)
	latMu.Unlock()

	totalOK := okCount.Load()
	totalFail := failCount.Load()
	total := totalOK + totalFail
	rps := float64(totalOK) / duration.Seconds()

	fmt.Printf("transport=%s url=%s duration=%s concurrency=%d total=%d ok=%d fail=%d status_fail=%d rps=%.2f bytes=%d\n",
		transportName, targetURL, duration, concurrency, total, totalOK, totalFail, statusFailures.Load(), rps, bytesRead.Load())
	fmt.Printf("latency min=%s p50=%s p95=%s p99=%s max=%s\n",
		summary.min, summary.p50, summary.p95, summary.p99, summary.max)
	if v := firstErr.Load(); v != nil {
		fmt.Printf("first_error=%v\n", v)
	}
	if totalOK == 0 || totalFail > 0 {
		os.Exit(1)
	}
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
			Dial: dialHTTP3UDP4,
		}
		return transport, transport
	case "h2c", "http2":
		return &http2.Transport{
			AllowHTTP: true,
			DialTLSContext: func(ctx context.Context, network, addr string, _ *tls.Config) (net.Conn, error) {
				var dialer net.Dialer
				return dialer.DialContext(ctx, network, addr)
			},
		}, nil
	case "http1", "http":
		return http.DefaultTransport, nil
	default:
		fatalf("unsupported transport: %s", name)
		return nil, nil
	}
}

func loadCertPool(caFile string) *x509.CertPool {
	roots := x509.NewCertPool()
	pemBytes, err := os.ReadFile(caFile)
	if err != nil {
		fatalf("read ca: %v", err)
	}
	if !roots.AppendCertsFromPEM(pemBytes) {
		fatalf("ca file has no PEM certificates")
	}
	return roots
}

func dialHTTP3UDP4(ctx context.Context, addr string, tlsCfg *tls.Config, cfg *quic.Config) (*quic.Conn, error) {
	udpAddr, err := net.ResolveUDPAddr("udp4", addr)
	if err != nil {
		return nil, err
	}

	packetConn, err := net.ListenUDP("udp4", nil)
	if err != nil {
		return nil, err
	}

	conn, err := quic.Dial(ctx, packetConnNoOOB{PacketConn: packetConn}, udpAddr, tlsCfg, cfg)
	if err != nil {
		_ = packetConn.Close()
		return nil, err
	}

	return conn, nil
}

type packetConnNoOOB struct {
	net.PacketConn
}

func (c packetConnNoOOB) SetReadBuffer(bytes int) error {
	if conn, ok := c.PacketConn.(interface{ SetReadBuffer(int) error }); ok {
		return conn.SetReadBuffer(bytes)
	}
	return nil
}

func (c packetConnNoOOB) SetWriteBuffer(bytes int) error {
	if conn, ok := c.PacketConn.(interface{ SetWriteBuffer(int) error }); ok {
		return conn.SetWriteBuffer(bytes)
	}
	return nil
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

func storeFirstErr(target *atomic.Value, err error) {
	if err == nil || target.Load() != nil {
		return
	}
	target.Store(err)
}

func fatalf(format string, args ...any) {
	fmt.Fprintf(os.Stderr, format+"\n", args...)
	os.Exit(1)
}
