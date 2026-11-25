package webhookinbox

import (
	"context"
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"path/filepath"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/iris"
	"github.com/park285/iris-client-go/v6/webhook"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
	"github.com/park285/shared-go/v2/pkg/irisdurable/contracttest"
	"github.com/park285/shared-go/v2/pkg/workercontract"

	"github.com/kapu/chat-bot-go-kakao/internal/config"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestIrisDurableContract(t *testing.T) {
	preHandoff := newClientRequestIDConflict(t, iris.HTTPErrorCodeClientRequestIDFailed)
	terminal := newClientRequestIDConflict(t, iris.HTTPErrorCodeClientRequestIDOutcomeUnknown)
	contracttest.Run(t, contracttest.Suite{
		Admitter: func(t *testing.T) irisdurable.Admitter {
			t.Helper()

			repository, _ := newTestRepository(t)

			return inboxAdmitter{repository: repository, tb: t}
		},
		Reissue: &contracttest.ReissueFixture{
			Ladder: irisdurable.ReissueLadder{
				MaxGenerations: iris.ReplyReissueMaxGenerations,
				Derive:         iris.ReissuedClientRequestID,
			},
			PreHandoffConflict:    iris.IsPreHandoffClientRequestIDConflict,
			NewPreHandoffConflict: func() error { return preHandoff },
			NewTerminalConflict:   func() error { return terminal },
		},
		Retention: &contracttest.RetentionFixture{
			IrisAdmissionRetention: iris.ReplyAdmissionRetention,
			InboxTerminalRetention: loadInboxTerminalRetention(t),
		},
	})
}

type inboxAdmitter struct {
	repository *Repository
	tb         testing.TB
}

func (a inboxAdmitter) Admit(ctx context.Context, input irisdurable.AdmissionInput) (workercontract.AdmissionResult, error) {
	message := &webhook.Message{
		Room: input.OrderingKey,
		JSON: &webhook.MessageJSON{MessageID: input.MessageID},
	}

	return a.repository.AdmitResult(ctx, message, testIrisBody(a.tb, message))
}

func newClientRequestIDConflict(t *testing.T, code string) error {
	t.Helper()

	server := httptest.NewServer(testutil.WithIrisAuthEpoch(t, http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusConflict)

		if err := jsonv2.MarshalWrite(w, map[string]string{"code": code}); err != nil {
			t.Errorf("encode conflict response: %v", err)
		}
	})))

	defer server.Close()

	client := testutil.NewIrisClient(t, server, "test-token")

	defer func() {
		if err := client.Close(); err != nil {
			t.Errorf("close SDK conflict fixture: %v", err)
		}
	}()

	_, err := client.SendMessageAccepted(t.Context(), "test-room", "test-message", iris.WithClientRequestID("contract-fixture"))
	if err == nil {
		t.Fatal("expected genuine SDK conflict error")
	}

	return err
}

func loadInboxTerminalRetention(t *testing.T) time.Duration {
	t.Helper()

	path := filepath.Join("..", "..", "config", "testdata", "stack-worker-profile.json")

	loaded, err := workercontract.LoadProfileFile(path, config.BotWorkerIdentity())
	if err != nil {
		t.Fatalf("workercontract.LoadProfileFile(%s) error = %v", path, err)
	}

	worker, ok := loaded.Profile.Workers["webhook_inbox"]
	if !ok {
		t.Fatal("worker profile has no webhook_inbox worker")
	}

	var settings struct {
		TerminalRetentionMS int64 `json:"terminal_retention_ms"`
	}

	if err := jsonv2.Unmarshal(worker.Settings, &settings); err != nil {
		t.Fatalf("decode iris_webhook_inbox settings: %v", err)
	}

	if settings.TerminalRetentionMS <= 0 {
		t.Fatalf("terminal_retention_ms = %d, want positive", settings.TerminalRetentionMS)
	}

	return time.Duration(settings.TerminalRetentionMS) * time.Millisecond
}
