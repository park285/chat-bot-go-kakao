package tossinvest

import (
	"compress/gzip"
	"context"
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"sync"
	"sync/atomic"
	"testing"
	"time"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

const (
	testOAuthPath     = "/oauth2/token"
	testPricesPath    = "/api/v1/prices"
	testSamsungSymbol = "005930"
)

func TestClientReadFlowReusesToken(t *testing.T) {
	t.Parallel()

	var tokenCalls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case testOAuthPath:
			tokenCalls.Add(1)

			if err := r.ParseForm(); err != nil {
				t.Errorf("ParseForm() error = %v", err)

				return
			}

			assert.Equal(t, "client_credentials", r.Form.Get("grant_type"))
			assert.Equal(t, "client-id", r.Form.Get("client_id"))
			assert.Equal(t, "client-secret", r.Form.Get("client_secret"))
			writeJSON(t, w, `{"access_token":"token-1","token_type":"Bearer","expires_in":86400}`)
		case "/api/v1/stocks":
			assertBearer(t, r, "token-1")
			assert.Equal(t, testSamsungSymbol, r.URL.Query().Get("symbols"))
			writeJSON(t, w, stockResponseJSON)
		case testPricesPath:
			assertBearer(t, r, "token-1")
			writeJSON(t, w, priceResponseJSON)
		default:
			http.NotFound(w, r)
		}
	}))

	defer server.Close()

	client := newTestClient(t, server.URL)
	stocks, err := client.GetStocks(t.Context(), []string{testSamsungSymbol})
	require.NoError(t, err)
	require.Len(t, stocks, 1)
	assert.Equal(t, "삼성전자", stocks[0].Name)

	prices, err := client.GetPrices(t.Context(), []string{testSamsungSymbol})
	require.NoError(t, err)
	require.Len(t, prices, 1)
	assert.Equal(t, "72000", prices[0].LastPrice)
	assert.EqualValues(t, 1, tokenCalls.Load())
}

func TestClientConcurrentTokenAcquisitionIsCoalesced(t *testing.T) {
	t.Parallel()

	var tokenCalls atomic.Int32

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case testOAuthPath:
			tokenCalls.Add(1)
			writeJSON(t, w, `{"access_token":"shared-token","token_type":"Bearer","expires_in":86400}`)
		case testPricesPath:
			assertBearer(t, r, "shared-token")
			writeJSON(t, w, priceResponseJSON)
		default:
			http.NotFound(w, r)
		}
	}))

	defer server.Close()

	client := newTestClient(t, server.URL)

	var (
		failures atomic.Int32
		wg       sync.WaitGroup
	)

	for range 20 {
		wg.Go(func() {
			if _, err := client.GetPrices(t.Context(), []string{testSamsungSymbol}); err != nil {
				failures.Add(1)
			}
		})
	}

	wg.Wait()

	assert.Zero(t, failures.Load())
	assert.EqualValues(t, 1, tokenCalls.Load())
}

func TestClientRefreshesTokenOnceAfterUnauthorizedGET(t *testing.T) {
	t.Parallel()

	var (
		tokenCalls atomic.Int32
		priceCalls atomic.Int32
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case testOAuthPath:
			call := tokenCalls.Add(1)
			writeJSON(t, w, fmt.Sprintf(`{"access_token":"token-%d","token_type":"Bearer","expires_in":86400}`, call))
		case testPricesPath:
			priceCalls.Add(1)

			if r.Header.Get("Authorization") == "Bearer token-1" {
				writeAPIError(t, w, http.StatusUnauthorized, "invalid-token")

				return
			}

			assertBearer(t, r, "token-2")
			writeJSON(t, w, priceResponseJSON)
		default:
			http.NotFound(w, r)
		}
	}))

	defer server.Close()

	client := newTestClient(t, server.URL)
	_, err := client.GetPrices(t.Context(), []string{testSamsungSymbol})
	require.NoError(t, err)
	assert.EqualValues(t, 2, tokenCalls.Load())
	assert.EqualValues(t, 2, priceCalls.Load())
}

func TestClientStopsAfterSecondUnauthorized(t *testing.T) {
	t.Parallel()

	var (
		tokenCalls atomic.Int32
		priceCalls atomic.Int32
	)

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case testOAuthPath:
			call := tokenCalls.Add(1)
			writeJSON(t, w, fmt.Sprintf(`{"access_token":"token-%d","token_type":"Bearer","expires_in":86400}`, call))
		case testPricesPath:
			priceCalls.Add(1)
			writeAPIError(t, w, http.StatusUnauthorized, "invalid-token")
		default:
			http.NotFound(w, r)
		}
	}))

	defer server.Close()

	client := newTestClient(t, server.URL)
	_, err := client.GetPrices(t.Context(), []string{testSamsungSymbol})
	require.Error(t, err)

	apiErr, ok := errors.AsType[*APIError](err)
	require.True(t, ok)
	assert.Equal(t, ErrorUnauthorized, apiErr.Kind)
	assert.EqualValues(t, 2, tokenCalls.Load())
	assert.EqualValues(t, 2, priceCalls.Load())
}

func TestClientDoesNotRetryTerminalStatuses(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name       string
		status     int
		wantKind   ErrorKind
		retryAfter string
	}{
		{name: "forbidden", status: http.StatusForbidden, wantKind: ErrorForbidden},
		{name: "not found", status: http.StatusNotFound, wantKind: ErrorNotFound},
		{name: "rate limited", status: http.StatusTooManyRequests, wantKind: ErrorRateLimited, retryAfter: "7"},
		{name: "provider", status: http.StatusInternalServerError, wantKind: ErrorProvider},
	}
	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			var calls atomic.Int32

			server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
				switch r.URL.Path {
				case testOAuthPath:
					writeJSON(t, w, `{"access_token":"token","token_type":"Bearer","expires_in":86400}`)
				case testPricesPath:
					calls.Add(1)

					if test.retryAfter != "" {
						w.Header().Set("Retry-After", test.retryAfter)
					}

					writeAPIError(t, w, test.status, "upstream-code")
				default:
					http.NotFound(w, r)
				}
			}))

			defer server.Close()

			client := newTestClient(t, server.URL)
			_, err := client.GetPrices(t.Context(), []string{testSamsungSymbol})
			require.Error(t, err)

			apiErr, ok := errors.AsType[*APIError](err)
			require.True(t, ok)
			assert.Equal(t, test.status, apiErr.StatusCode)
			assert.Equal(t, test.wantKind, apiErr.Kind)
			assert.Equal(t, "upstream-code", apiErr.Code)
			assert.EqualValues(t, 1, calls.Load())

			if test.retryAfter != "" {
				assert.Equal(t, 7*time.Second, apiErr.RetryAfter)
			}
		})
	}
}

func TestClientDecodesGzipAPIError(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case testOAuthPath:
			writeJSON(t, w, `{"access_token":"token","token_type":"Bearer","expires_in":86400}`)
		case "/api/v1/candles":
			w.Header().Set("Content-Type", "application/json;charset=UTF-8")
			w.Header().Set("Content-Encoding", "gzip")
			w.Header().Set("X-Request-Id", "request-id")
			w.WriteHeader(http.StatusBadRequest)

			writer := gzip.NewWriter(w)

			_, err := writer.Write([]byte(`{"error":{"requestId":"request-id","code":"invalid-request","message":"","data":{"field":"interval"}}}`))
			if err != nil {
				t.Errorf("gzip Write() error = %v", err)

				return
			}

			if err := writer.Close(); err != nil {
				t.Errorf("gzip Close() error = %v", err)
			}
		default:
			http.NotFound(w, r)
		}
	}))
	defer server.Close()

	client := newTestClient(t, server.URL)
	_, err := client.GetCandles(t.Context(), CandleRequest{Symbol: testSamsungSymbol, Interval: "1d", Count: 1, Adjusted: true})
	require.Error(t, err)

	apiErr, ok := errors.AsType[*APIError](err)
	require.True(t, ok)
	assert.Equal(t, ErrorBadRequest, apiErr.Kind)
	assert.Equal(t, "invalid-request", apiErr.Code)
	assert.Equal(t, "request-id", apiErr.RequestID)
}

func TestClientPreservesHTTPClassForNonJSONError(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case testOAuthPath:
			writeJSON(t, w, `{"access_token":"token","token_type":"Bearer","expires_in":86400}`)
		case testPricesPath:
			w.WriteHeader(http.StatusTooManyRequests)
			writeBody(t, w, "not json")
		default:
			http.NotFound(w, r)
		}
	}))
	defer server.Close()

	client := newTestClient(t, server.URL)
	_, err := client.GetPrices(t.Context(), []string{testSamsungSymbol})
	require.Error(t, err)

	apiErr, ok := errors.AsType[*APIError](err)
	require.True(t, ok)
	assert.Equal(t, ErrorRateLimited, apiErr.Kind)
	assert.Empty(t, apiErr.Code)
}

func TestClientSendsInclusiveCandleCursor(t *testing.T) {
	t.Parallel()

	before := time.Date(2026, time.March, 25, 9, 0, 0, 0, time.FixedZone("KST", 9*60*60))
	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		switch r.URL.Path {
		case testOAuthPath:
			writeJSON(t, w, `{"access_token":"token","token_type":"Bearer","expires_in":86400}`)
		case "/api/v1/candles":
			assert.Equal(t, testSamsungSymbol, r.URL.Query().Get("symbol"))
			assert.Equal(t, "1d", r.URL.Query().Get("interval"))
			assert.Equal(t, "200", r.URL.Query().Get("count"))
			assert.Equal(t, "true", r.URL.Query().Get("adjusted"))
			assert.Equal(t, before.Format(time.RFC3339Nano), r.URL.Query().Get("before"))
			writeJSON(t, w, candleResponseJSON)
		default:
			http.NotFound(w, r)
		}
	}))

	defer server.Close()

	client := newTestClient(t, server.URL)
	page, err := client.GetCandles(t.Context(), CandleRequest{
		Symbol: testSamsungSymbol, Interval: "1d", Count: 200, Before: &before, Adjusted: true,
	})
	require.NoError(t, err)
	require.Len(t, page.Candles, 1)
}

func TestClientRejectsMissingRequiredField(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, r *http.Request) {
		if r.URL.Path == testOAuthPath {
			writeJSON(t, w, `{"access_token":"token","token_type":"Bearer","expires_in":86400}`)

			return
		}

		writeJSON(t, w, `{"result":[{"symbol":"005930","currency":"KRW"}]}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL)
	_, err := client.GetPrices(t.Context(), []string{testSamsungSymbol})
	require.ErrorContains(t, err, "required field is empty")
}

func TestClientOAuthErrorDoesNotExposeCredentials(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.WriteHeader(http.StatusUnauthorized)
		writeBody(t, w, `{"error":"invalid_client","error_description":"rejected"}`)
	}))
	defer server.Close()

	client := newTestClient(t, server.URL)
	_, err := client.GetPrices(t.Context(), []string{testSamsungSymbol})
	require.Error(t, err)
	assert.NotContains(t, err.Error(), "client-id")
	assert.NotContains(t, err.Error(), "client-secret")

	apiErr, ok := errors.AsType[*APIError](err)
	require.True(t, ok)
	assert.Equal(t, "invalid_client", apiErr.Code)
}

func TestClientHonorsCanceledContext(t *testing.T) {
	t.Parallel()

	server := httptest.NewServer(http.HandlerFunc(func(_ http.ResponseWriter, _ *http.Request) {
		t.Fatal("server should not be called")
	}))
	defer server.Close()

	client := newTestClient(t, server.URL)
	ctx, cancel := context.WithCancel(t.Context())
	cancel()

	_, err := client.GetPrices(ctx, []string{testSamsungSymbol})
	require.Error(t, err)
	assert.ErrorIs(t, err, context.Canceled)
}

func newTestClient(t *testing.T, baseURL string) *Client {
	t.Helper()

	client, err := NewClient("client-id", "client-secret", &ClientOptions{BaseURL: baseURL, Timeout: time.Second})
	require.NoError(t, err)

	return client
}

func assertBearer(t *testing.T, r *http.Request, token string) {
	t.Helper()
	assert.Equal(t, "Bearer "+token, r.Header.Get("Authorization"))
}

func writeJSON(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()
	w.Header().Set("Content-Type", "application/json")
	writeBody(t, w, body)
}

func writeAPIError(t *testing.T, w http.ResponseWriter, status int, code string) {
	t.Helper()
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(status)
	writeBody(t, w, fmt.Sprintf(`{"error":{"requestId":"request-id","code":%q,"message":"failed"}}`, code))
}

func writeBody(t *testing.T, w http.ResponseWriter, body string) {
	t.Helper()

	_, err := w.Write([]byte(body))
	require.NoError(t, err)
}

const stockResponseJSON = `{"result":[{"symbol":"005930","name":"삼성전자","englishName":"SamsungElec","isinCode":"KR7005930003","market":"KOSPI","securityType":"STOCK","isCommonShare":true,"status":"ACTIVE","currency":"KRW","listDate":"1975-06-11","delistDate":null,"sharesOutstanding":"5919637922","leverageFactor":null,"koreanMarketDetail":{"liquidationTrading":false,"nxtSupported":true,"krxTradingSuspended":false,"nxtTradingSuspended":false}}]}`

const priceResponseJSON = `{"result":[{"symbol":"005930","timestamp":"2026-08-28T15:30:00+09:00","lastPrice":"72000","currency":"KRW"}]}`

const candleResponseJSON = `{"result":{"candles":[{"timestamp":"2026-03-25T00:00:00+09:00","openPrice":"71600","highPrice":"72300","lowPrice":"71500","closePrice":"72000","volume":"3521000","currency":"KRW"}],"nextBefore":"2026-03-24T00:00:00+09:00"}}`
