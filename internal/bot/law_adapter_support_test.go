package bot

import (
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/lawbot"
)

type lawTestService struct {
	service   *Service
	replier   *stubReplier
	generator *stubGenerator
	lawClient *stubLawClient
	metrics   *stubMetrics
	sessions  *stubSessionStore
}

func newLawTestService(t *testing.T, opts ...func(*lawTestService)) *lawTestService {
	t.Helper()

	h := &lawTestService{
		replier:   &stubReplier{},
		generator: &stubGenerator{reply: testLawAnswer},
		lawClient: &stubLawClient{context: testLawArticleFull},
		metrics:   &stubMetrics{},
		sessions:  &stubSessionStore{},
	}

	for _, opt := range opts {
		opt(h)
	}

	options := Options{
		AsyncOptions:         AsyncOptions{CaptureTimeout: time.Second},
		GenerationTimeout:    time.Second,
		SessionAppendTimeout: time.Second,
		SessionManagementOptions: SessionManagementOptions{
			DefaultChatModel: "gpt-5.4",
		},
		LawOptions: LawOptions{
			LawProvider:                lawbot.NewProvider(h.lawClient, 10, 0, nil),
			LawSystemPrompt:            testLawSystemPrompt,
			LawDeveloperPrompt:         "law developer",
			LawFollowUpDeveloperPrompt: "law followup developer",
			LawNoResultsMsg:            testNoResults,
		},
	}

	h.service = newTestService(
		t,
		h.sessions,
		&stubMemoryContextClient{},
		&stubPublisher{},
		h.generator,
		h.replier,
		allowGuard{},
		h.metrics,
		options,
	)

	return h
}
