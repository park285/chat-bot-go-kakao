package webhookinbox

import (
	"context"
	"errors"
	"log/slog"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v5/webhook"
	"github.com/park285/iris-client-go/v5/webhooksign"
	"github.com/park285/shared-go/v2/pkg/workercontract"
)

type contractAdmissionStore struct {
	Store

	result workercontract.AdmissionResult
	err    error
	calls  int
}

func (s *contractAdmissionStore) AdmitResult(context.Context, *webhook.Message, []byte) (workercontract.AdmissionResult, error) {
	s.calls++
	return s.result, s.err
}

type contractNonceStore struct{ seen sync.Map }

func (*contractNonceStore) SetOnceNonce() {}
func (s *contractNonceStore) IsDuplicate(_ context.Context, key string, _ time.Duration) (bool, error) {
	_, loaded := s.seen.LoadOrStore(key, true)
	return loaded, nil
}

type contractAdmissionMetrics struct {
	webhook.NoopMetrics

	accepted, duplicate, failed int
}

func (m *contractAdmissionMetrics) ObserveAccepted()       { m.accepted++ }
func (m *contractAdmissionMetrics) ObserveDuplicate()      { m.duplicate++ }
func (m *contractAdmissionMetrics) ObserveEnqueueFailure() { m.failed++ }

func serveAdmissionContractRequest(t *testing.T, handler http.Handler, invalidSignature bool) *httptest.ResponseRecorder {
	t.Helper()

	const body = `{"text":"!ask","room":"room","sender":"tester","userId":"user","messageId":"same-delivery"}`

	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "https://contract.example"+webhook.PathWebhook, strings.NewReader(body))
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set(webhook.HeaderIrisMessageID, "same-delivery")

	if err := webhooksign.SignRequest(req, "contract-token", []byte(body)); err != nil {
		t.Fatal(err)
	}

	if invalidSignature {
		req.Header.Set("X-Iris-Signature", "invalid")
	}

	recorder := httptest.NewRecorder()
	handler.ServeHTTP(recorder, req)

	return recorder
}

func TestAdmissionHTTPPreservesOutcomesAndAuthenticatesBeforeStore(t *testing.T) {
	t.Parallel()

	store := &contractAdmissionStore{}
	runtime := &Runtime{store: store, wake: make(chan struct{}, 1)}
	metrics := &contractAdmissionMetrics{}

	handler, err := webhook.NewDurableHandler(
		runtime,
		webhook.WithContext(t.Context()),
		webhook.WithWebhookToken("contract-token"),
		webhook.WithWebhookLogger(slog.New(slog.DiscardHandler)),
		webhook.WithNonceStore(&contractNonceStore{}),
		webhook.WithMetrics(metrics),
	)
	if err != nil {
		t.Fatal(err)
	}

	t.Cleanup(func() {
		if err := handler.Close(); err != nil {
			t.Error(err)
		}
	})

	if response := serveAdmissionContractRequest(t, handler, true); response.Code != http.StatusUnauthorized || store.calls != 0 {
		t.Fatalf("invalid HMAC status=%d store calls=%d", response.Code, store.calls)
	}

	for _, result := range []workercontract.AdmissionResult{workercontract.AdmissionAccepted, workercontract.AdmissionDuplicate, workercontract.AdmissionRejected, workercontract.AdmissionFailed, workercontract.AdmissionOutcomeUnknown, "invalid"} {
		store.result, store.err = result, nil

		wantStatus := http.StatusOK

		if result != workercontract.AdmissionAccepted && result != workercontract.AdmissionDuplicate {
			wantStatus = http.StatusServiceUnavailable
			store.err = errors.New("store unavailable")
		}

		if response := serveAdmissionContractRequest(t, handler, false); response.Code != wantStatus {
			t.Fatalf("%s status=%d want=%d", result, response.Code, wantStatus)
		}
	}

	if metrics.accepted != 1 || metrics.duplicate != 1 || metrics.failed != 4 {
		t.Fatalf("SDK metrics=%+v", metrics)
	}

	want := workercontract.AdmissionTotals{Accepted: 1, Duplicate: 1, Rejected: 1, Failed: 1, OutcomeUnknown: 2}
	if got := runtime.workerTotals.Snapshot().Admissions; got != want {
		t.Fatalf("runtime totals=%+v want=%+v", got, want)
	}
}
