package webhookinbox

import (
	"context"
	jsonv2 "encoding/json/v2"
	"net/http"
	"net/http/httptest"
	"path/filepath"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v3/iris"
	"github.com/park285/iris-client-go/v3/webhook"
	"github.com/park285/shared-go/v2/pkg/irisdurable"
	"github.com/park285/shared-go/v2/pkg/irisdurable/contracttest"
	"github.com/park285/shared-go/v2/pkg/workercontract"
)

// TestIrisDurableContract는 PostgreSQL webhook inbox가 irisdurable 계약을 지키는지 스택 공통
// 스위트로 검증한다. NonceStore는 iris-client-go의 Valkey nonce store(app_iris_webhook.go)이고
// auth nonce는 Valkey가 소유한다. Question reply/usage는 회계·세션 tombstone을 함께 저장하는
// 도메인 transaction이므로 generic ReplyOutbox 절 대신 usage 회귀 스위트로 검증한다.
func TestIrisDurableContract(t *testing.T) {
	preHandoff := newClientRequestIDConflict(t, iris.HTTPErrorCodeClientRequestIDFailed)
	terminal := newClientRequestIDConflict(t, iris.HTTPErrorCodeClientRequestIDOutcomeUnknown)
	contracttest.Run(t, contracttest.Suite{
		Admitter: func(t *testing.T) irisdurable.Admitter {
			t.Helper()

			repository, _ := newTestRepository(t)

			return inboxAdmitter{repository: repository}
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
			InboxTerminalRetention: loadInboxTerminalRetention(t),
		},
	})
}

type inboxAdmitter struct {
	repository *Repository
}

// Admit은 AdmissionInput을 webhook.Message로 옮긴다. MessageID는 StableMessageID가 우선하는
// JSON.MessageID로, OrderingKey는 StableOrderingKey의 입력인 Room으로 매핑한다. 저장소가
// 메시지를 직접 직렬화하므로 input.Payload는 쓰지 않는다.
func (a inboxAdmitter) Admit(ctx context.Context, input irisdurable.AdmissionInput) (workercontract.AdmissionResult, error) {
	message := &webhook.Message{
		Room: input.OrderingKey,
		JSON: &webhook.MessageJSON{MessageID: input.MessageID},
	}

	return a.repository.AdmitResult(ctx, message)
}

func newClientRequestIDConflict(t *testing.T, code string) error {
	t.Helper()

	server := httptest.NewServer(http.HandlerFunc(func(w http.ResponseWriter, _ *http.Request) {
		w.Header().Set("Content-Type", "application/json")
		w.WriteHeader(http.StatusConflict)

		if err := jsonv2.MarshalWrite(w, map[string]string{"code": code}); err != nil {
			t.Errorf("encode conflict response: %v", err)
		}
	}))

	defer server.Close()

	client := iris.NewAPIClient(server.URL, "test-token", iris.WithHTTPClient(server.Client()), iris.WithTransport("http1"))

	defer func() {
		if err := client.Close(); err != nil {
			t.Errorf("close SDK conflict fixture: %v", err)
		}
	}()

	err := client.SendMessage(t.Context(), "test-room", "test-message", iris.WithClientRequestID("contract-fixture"))
	if err == nil {
		t.Fatal("expected genuine SDK conflict error")
	}

	return err
}

func loadInboxTerminalRetention(t *testing.T) time.Duration {
	t.Helper()

	identity, err := workercontract.KnownIdentity("chatbotgo", "bot")
	if err != nil {
		t.Fatalf("workercontract.KnownIdentity() error = %v", err)
	}

	path := filepath.Join("..", "..", "config", "testdata", "stack-worker-profile.json")

	loaded, err := workercontract.LoadProfileFile(path, identity)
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
