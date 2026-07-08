package bot

import (
	"errors"
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"
)

func TestServiceMemoryToggleEnablesOrDisables(t *testing.T) {
	t.Parallel()

	cases := []struct {
		name           string
		initialEnabled bool
		command        string
		wantSetEnabled bool
		wantMessage    string
	}{
		{
			name:           "off disables memory",
			initialEnabled: true,
			command:        "!리셋 메모리끄기",
			wantSetEnabled: false,
			wantMessage:    "memory_disabled",
		},
		{
			name:           "off disables memory with separated verb",
			initialEnabled: true,
			command:        "!리셋 메모리 끄기",
			wantSetEnabled: false,
			wantMessage:    "memory_disabled",
		},
		{
			name:           "on enables memory",
			initialEnabled: false,
			command:        "!리셋 메모리켜기",
			wantSetEnabled: true,
			wantMessage:    "memory_enabled",
		},
		{
			name:           "on enables memory with separated verb",
			initialEnabled: false,
			command:        "!리셋 메모리 켜기",
			wantSetEnabled: true,
			wantMessage:    "memory_enabled",
		},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			t.Parallel()

			memClient := &stubMemoryContextClient{memoryEnabled: tc.initialEnabled}
			replier := &stubReplier{}
			svc := newTestService(t, &stubSessionStore{}, memClient, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

			handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: tc.command, Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

			if memClient.setCalls != 1 {
				t.Fatalf("setCalls = %d, want 1", memClient.setCalls)
			}

			if memClient.setEnabled != tc.wantSetEnabled {
				t.Fatalf("setEnabled = %v, want %v", memClient.setEnabled, tc.wantSetEnabled)
			}

			if len(replier.messages) != 1 || replier.messages[0] != tc.wantMessage {
				t.Fatalf("messages = %#v, want [%s]", replier.messages, tc.wantMessage)
			}
		})
	}
}

func TestServiceMemoryOffAlreadyDisabled(t *testing.T) {
	t.Parallel()

	memClient := &stubMemoryContextClient{memoryEnabled: false}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, memClient, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋 메모리끄기", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if memClient.setCalls != 0 {
		t.Fatalf("setCalls = %d, want 0 (already disabled)", memClient.setCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "memory_already_disabled" {
		t.Fatalf("messages = %#v, want [memory_already_disabled]", replier.messages)
	}
}

func TestServiceMemoryToggleReadFailureDoesNotWrite(t *testing.T) {
	t.Parallel()

	memClient := &stubMemoryContextClient{memoryEnabledErr: errors.New("db unavailable")}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, memClient, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!리셋 메모리끄기", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if memClient.setCalls != 0 {
		t.Fatalf("setCalls = %d, want 0 when read fails", memClient.setCalls)
	}

	if len(replier.messages) != 1 || replier.messages[0] != "memory_toggle_failed" {
		t.Fatalf("messages = %#v, want [memory_toggle_failed]", replier.messages)
	}
}

func TestServiceAskSkipsMemoryWhenDisabled(t *testing.T) {
	t.Parallel()

	memClient := &stubMemoryContextClient{memoryEnabled: false}
	publisher := &stubPublisher{}
	replier := &stubReplier{}
	generator := &stubGenerator{reply: testActionAnswer}
	svc := newTestService(t, &stubSessionStore{}, memClient, publisher, generator, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	handleIrisMessage(t.Context(), svc, &webhook.Message{Msg: "!질문 안녕", Room: captureTestRoomID, JSON: &webhook.MessageJSON{UserID: captureTestUserID}})

	if memClient.loadCalls != 0 {
		t.Fatalf("loadCalls = %d, want 0 (memory disabled)", memClient.loadCalls)
	}

	if got := publisher.requestCount(); got != 0 {
		t.Fatalf("capture requests = %d, want 0 (memory disabled)", got)
	}

	if generator.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1 (should still generate answer)", generator.calls)
	}

	if len(replier.messages) != 1 {
		t.Fatalf("replier.messages = %#v, want 1 message", replier.messages)
	}
}
