package bot

import (
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/image"
	imageobserved "github.com/kapu/chat-bot-go-kakao/internal/bot/image/observed"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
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
			Route:       " " + testObserverRoute + " ",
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

	if incoming.Route != testObserverRoute {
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
	generator := &stubGenerator{reply: "ok"}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{},
	)
	testutil.CloseOnCleanup(t, "service.Close", service.Close)

	NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), &webhook.Message{
		Msg:  testAskBare,
		Room: "1",
		JSON: &webhook.MessageJSON{Route: testObserverRoute, UserID: "123"},
	})

	if len(replier.commands) != 0 {
		t.Fatalf("observer reply commands = %d, want 0", len(replier.commands))
	}

	if generator.calls != 0 {
		t.Fatalf("observer generator calls = %d, want 0", generator.calls)
	}
}

func TestIrisMessageHandlerObserverRouteStoresDirectImageWithoutPipeline(t *testing.T) {
	const (
		roomID = "610"
		rootID = "611"
	)

	observed := imageobserved.NewInMemoryStore()
	replier := &stubReplier{}
	generator := &stubGenerator{reply: testGeneratorMustNotRun}
	service := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		generator,
		replier,
		allowGuard{},
		nil,
		Options{ObservedImageStore: observed},
	)
	testutil.CloseOnCleanup(t, "service.Close", service.Close)

	message := &webhook.Message{
		Msg:  "!질문 이 이미지 보여?",
		Room: roomID,
		JSON: &webhook.MessageJSON{
			Route:     testObserverRoute,
			ChatID:    roomID,
			ChatLogID: rootID,
			UserID:    "observer-user",
		},
	}
	withDirectImageCapabilityJSON(message.JSON, "outer-observer-image")

	NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), message)

	followUpMeta := &types.MessageContext{
		RoomID:           roomID,
		ChatLogID:        "observer-question",
		ThreadID:         rootID,
		ObservedThreadID: rootID,
		ThreadScope:      2,
		UserID:           "question-user",
	}

	sources, found, err := observed.GetSources(t.Context(), followUpMeta)
	if err != nil {
		t.Fatalf("observed.GetSources() error = %v", err)
	}

	if !found || len(sources) != 1 || sources[0].MediaRef == nil || sources[0].MediaRef.Type != image.ImageMessageType ||
		sources[0].MediaRef.ChatLogID != rootID {
		t.Fatalf("observed image = (%#v, %t), want one type 2 capability for chat log %s", sources, found, rootID)
	}

	if generator.calls != 0 {
		t.Fatalf("observer generator calls = %d, want 0", generator.calls)
	}

	if len(replier.commands) != 0 {
		t.Fatalf("observer reply commands = %d, want 0", len(replier.commands))
	}
}

func TestIrisMessageHandlerObserverRouteIgnoresInvalidDirectImage(t *testing.T) {
	const (
		roomID = "observer-invalid-image-room"
		rootID = "observer-invalid-image-root"
	)

	for _, test := range []struct {
		name       string
		msgType    string
		attachment string
	}{
		{name: "non-image type", msgType: "1", attachment: `{"url":"https://dn.kakaocdn.net/not-image.jpg"}`},
		{name: "malformed attachment", msgType: image.ImageMessageType, attachment: `{not-json`},
		{name: "missing media marker", msgType: image.ImageMessageType, attachment: `{"caption":"no image url"}`},
		// Iris는 직접 이미지에 url을 싣지 않는다. marker 없는 url attachment는 관찰하지 않는다.
		{name: "url without media marker", msgType: image.ImageMessageType, attachment: `{"url":"https://dn.kakaocdn.net/no-marker.jpg"}`},
	} {
		t.Run(test.name, func(t *testing.T) {
			observed := imageobserved.NewInMemoryStore()
			service := newTestService(
				t,
				&stubSessionStore{},
				&stubUserPreferences{},
				&stubGenerator{},
				&stubReplier{},
				allowGuard{},
				nil,
				Options{ObservedImageStore: observed},
			)
			testutil.CloseOnCleanup(t, "service.Close", service.Close)

			NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), &webhook.Message{
				Room: roomID,
				JSON: &webhook.MessageJSON{
					Route:      testObserverRoute,
					ChatID:     roomID,
					ChatLogID:  rootID,
					UserID:     "observer-user",
					Type:       test.msgType,
					Attachment: test.attachment,
				},
			})

			meta := &types.MessageContext{
				RoomID:           roomID,
				ThreadID:         rootID,
				ObservedThreadID: rootID,
			}
			if _, found, err := observed.GetSources(t.Context(), meta); err != nil {
				t.Fatalf("observed.GetSources() error = %v", err)
			} else if found {
				t.Fatal("invalid observer image created observed-image state")
			}
		})
	}
}

func TestIrisMessageHandlerObserverRouteDeliversMentionDigest(t *testing.T) {
	repository := &mentionInboxRepositoryStub{claim: readyMentionInboxClaim(0)}
	replier := &markdownReplierStub{}
	service := mentionInboxTestService(repository, replier)
	message := mentionInboxCarrierWebhookMessage()

	message.JSON.Route = testObserverRoute

	NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), message)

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
		&stubUserPreferences{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		metrics,
		Options{},
	)
	testutil.CloseOnCleanup(t, "service.Close", service.Close)

	NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), &webhook.Message{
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
		&stubUserPreferences{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		nil,
		Options{},
	)
	testutil.CloseOnCleanup(t, "service.Close", service.Close)

	NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), &webhook.Message{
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
		&stubUserPreferences{},
		&stubGenerator{reply: "ok"},
		replier,
		allowGuard{},
		nil,
		Options{MentionInboxRepository: repository},
	)
	testutil.CloseOnCleanup(t, "service.Close", service.Close)

	if service.mentionInboxDelivery != nil {
		t.Fatal("mentionInboxDelivery is configured while MentionInboxEnabled=false")
	}

	NewIrisMessageHandler(service).HandleMessage(irisIdentityContext(t), &webhook.Message{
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
