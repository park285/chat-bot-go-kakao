package bot

import (
	"testing"

	"github.com/park285/iris-client-go/webhook"
)

func TestIncomingMessageFromIrisPreservesMentionInboxMetadata(t *testing.T) {
	isMine := true
	threadID := "300"
	threadScope := 2
	sender := " sender "
	message := &webhook.Message{
		Msg:    "hello",
		Room:   "1",
		Sender: &sender,
		JSON: &webhook.MessageJSON{
			Route:       " chatbotgo-observer ",
			ChatID:      "2",
			ChatLogID:   "200",
			UserID:      mentionInboxTestTargetUserID,
			ThreadID:    &threadID,
			ThreadScope: &threadScope,
			IsMine:      &isMine,
			Mentions: []webhook.WebhookMention{{
				UserID:   "mentioned",
				Nickname: "닉네임",
			}},
		},
	}

	incoming := incomingMessageFromIris(message)
	if !incoming.IsMine {
		t.Fatal("incoming IsMine = false, want true")
	}

	if incoming.Route != "chatbotgo-observer" {
		t.Fatalf("incoming route = %q, want chatbotgo-observer", incoming.Route)
	}

	if incoming.RoomID != "2" || incoming.ChatLogID != "200" || incoming.UserID != mentionInboxTestTargetUserID {
		t.Fatalf("incoming identity = room %q message %q user %q", incoming.RoomID, incoming.ChatLogID, incoming.UserID)
	}

	if incoming.ThreadID != "300" || incoming.ThreadScope != 2 {
		t.Fatalf("incoming thread = %q/%d, want 300/2", incoming.ThreadID, incoming.ThreadScope)
	}

	if incoming.SenderName != "sender" || len(incoming.Mentions) != 1 || incoming.Mentions[0].UserID != "mentioned" {
		t.Fatalf("incoming sender/mentions = %q/%#v", incoming.SenderName, incoming.Mentions)
	}
}

func TestIrisMessageHandlerObserverRouteSkipsCommandPipeline(t *testing.T) {
	replier := &stubReplier{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		nil,
		Options{},
	)
	t.Cleanup(func() { _ = service.Close() })

	NewIrisMessageHandler(service).HandleMessage(t.Context(), &webhook.Message{
		Msg:  testAskBare,
		Room: "1",
		JSON: &webhook.MessageJSON{Route: "chatbotgo-observer", UserID: "123"},
	})

	if len(replier.commands) != 0 {
		t.Fatalf("observer reply commands = %d, want 0", len(replier.commands))
	}
}

func TestIrisMessageHandlerObserverRouteDeliversMentionDigest(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := mentionInboxCarrierWebhookMessage()

	message.JSON.Route = "chatbotgo-observer"

	NewIrisMessageHandler(service).HandleMessage(t.Context(), message)

	if len(replier.commands) != 1 {
		t.Fatalf("observer digest commands = %d, want 1", len(replier.commands))
	}

	if repository.completeCalls != 1 {
		t.Fatalf("observer completed claims = %d, want 1", repository.completeCalls)
	}
}

func TestIrisMessageHandlerRejectsUnknownRoute(t *testing.T) {
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)
	t.Cleanup(func() { _ = service.Close() })

	NewIrisMessageHandler(service).HandleMessage(t.Context(), &webhook.Message{
		Msg:  testAskBare,
		Room: "1",
		JSON: &webhook.MessageJSON{Route: "hololive", UserID: "123"},
	})

	if len(replier.commands) != 0 {
		t.Fatalf("unknown route reply commands = %d, want 0", len(replier.commands))
	}

	if metrics.irisWebhookRouteRejected != 1 {
		t.Fatalf("rejected route metrics = %d, want 1", metrics.irisWebhookRouteRejected)
	}
}

func TestIrisMessageHandlerContinuesWhenMentionInboxIsDisabled(t *testing.T) {
	replier := &stubReplier{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		nil,
		Options{},
	)
	t.Cleanup(func() { _ = service.Close() })

	NewIrisMessageHandler(service).HandleMessage(t.Context(), &webhook.Message{
		Msg:  testAskBare,
		Room: "1",
		JSON: &webhook.MessageJSON{UserID: "123"},
	})

	if len(replier.commands) != 1 {
		t.Fatalf("reply commands = %d, want 1 after disabled mention inbox bypass", len(replier.commands))
	}
}

func TestIrisMessageHandlerIgnoresInjectedRepositoryWhenMentionInboxIsDisabled(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &stubReplier{}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubMemoryContextClient{},
		&stubPublisher{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		nil,
		Options{MentionInboxRepository: repository},
	)
	t.Cleanup(func() { _ = service.Close() })

	if service.mentionInboxDelivery != nil {
		t.Fatal("mentionInboxDelivery is configured while MentionInboxEnabled=false")
	}

	NewIrisMessageHandler(service).HandleMessage(t.Context(), &webhook.Message{
		Msg:  testAskBare,
		Room: "1",
		JSON: &webhook.MessageJSON{UserID: "123"},
	})

	if got := repository.loadCount(); got != 0 {
		t.Fatalf("mention inbox repository loads = %d, want 0 while disabled", got)
	}

	if len(replier.commands) != 1 {
		t.Fatalf("reply commands = %d, want 1 after disabled mention inbox bypass", len(replier.commands))
	}
}
