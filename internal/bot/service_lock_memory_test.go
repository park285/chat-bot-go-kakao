package bot

import (
	"testing"
	"time"

	"github.com/park285/iris-client-go/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
)

func TestWithDefaultOptions(t *testing.T) {
	t.Parallel()

	got := withDefaultOptions(&Options{})

	if got.CaptureTimeout != 20*time.Second {
		t.Fatalf("CaptureTimeout = %v, want %v", got.CaptureTimeout, 20*time.Second)
	}

	if got.GenerationTimeout != 45*time.Second {
		t.Fatalf("GenerationTimeout = %v, want %v", got.GenerationTimeout, 45*time.Second)
	}

	if got.ImageVisionTimeout != 90*time.Second {
		t.Fatalf("ImageVisionTimeout = %v, want %v", got.ImageVisionTimeout, 90*time.Second)
	}

	if got.ImageVisionMinBudget != 30*time.Second {
		t.Fatalf("ImageVisionMinBudget = %v, want %v", got.ImageVisionMinBudget, 30*time.Second)
	}

	if got.LawKeywordExtractionTimeout != 45*time.Second {
		t.Fatalf("LawKeywordExtractionTimeout = %v, want %v", got.LawKeywordExtractionTimeout, 45*time.Second)
	}

	if got.SessionAppendTimeout != 3*time.Second {
		t.Fatalf("SessionAppendTimeout = %v, want %v", got.SessionAppendTimeout, 3*time.Second)
	}

	if got.CaptureWorkers != 4 {
		t.Fatalf("CaptureWorkers = %d, want %d", got.CaptureWorkers, 4)
	}

	if got.CaptureQueueSize != 256 {
		t.Fatalf("CaptureQueueSize = %d, want %d", got.CaptureQueueSize, 256)
	}

	if got.CommandWorkers != 4 {
		t.Fatalf("CommandWorkers = %d, want %d", got.CommandWorkers, 4)
	}

	if got.CommandQueueSize != 128 {
		t.Fatalf("CommandQueueSize = %d, want %d", got.CommandQueueSize, 128)
	}

	if got.ChatSummaryWorkers != 4 {
		t.Fatalf("ChatSummaryWorkers = %d, want %d", got.ChatSummaryWorkers, 4)
	}

	if got.ChatSummaryQueueSize != 64 {
		t.Fatalf("ChatSummaryQueueSize = %d, want %d", got.ChatSummaryQueueSize, 64)
	}

	if got.DrawWorkers != 2 {
		t.Fatalf("DrawWorkers = %d, want %d", got.DrawWorkers, 2)
	}

	if got.DrawQueueSize != 32 {
		t.Fatalf("DrawQueueSize = %d, want %d", got.DrawQueueSize, 32)
	}

	if got.CaptureRateBurst != 1 {
		t.Fatalf("CaptureRateBurst = %d, want %d", got.CaptureRateBurst, 1)
	}
}

func TestServiceRejectsAskWhenUserAlreadyProcessing(t *testing.T) {
	t.Parallel()

	// blockingGenerator는 started 채널에 신호를 보낸 뒤 unblock 채널이 닫힐 때까지 대기
	started := make(chan struct{})
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: testActionAnswer, started: started, unblock: unblock}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, gen, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	// goroutine에서 첫 번째 질문 처리 시작 (blocking)
	done := make(chan struct{})

	go func() {
		defer close(done)

		handleIrisMessage(t.Context(), svc, &webhook.Message{
			Msg:  "!질문 first",
			Room: captureTestRoomID,
			JSON: &webhook.MessageJSON{UserID: captureTestUserID},
		})
	}()

	// 첫 번째 질문이 generator에 도달할 때까지 대기
	<-started

	// 같은 유저의 두 번째 질문 → "처리 중" 응답
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문 second",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: captureTestUserID},
	})

	if metrics.alreadyProcessing != 1 {
		t.Fatalf("alreadyProcessing = %d, want 1", metrics.alreadyProcessing)
	}

	if len(replier.messages) != 1 || replier.messages[0] != testActionAlreadyProcessing {
		t.Fatalf("messages = %#v, want [already_processing]", replier.messages)
	}

	// 첫 번째 질문 완료
	close(unblock)
	<-done

	if metrics.askAccepted != 1 {
		t.Fatalf("askAccepted = %d, want 1", metrics.askAccepted)
	}

	// 락 해제 후 같은 유저의 새 질문 정상 처리 확인
	if gen.calls != 1 {
		t.Fatalf("generator.calls = %d, want 1", gen.calls)
	}
}

func TestServiceAllowsDifferentUserWhileProcessing(t *testing.T) {
	t.Parallel()

	started := make(chan struct{})
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: testActionAnswer, started: started, unblock: unblock}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, gen, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	done := make(chan struct{})

	go func() {
		defer close(done)

		handleIrisMessage(t.Context(), svc, &webhook.Message{
			Msg:  "!질문 first",
			Room: captureTestRoomID,
			JSON: &webhook.MessageJSON{UserID: captureTestUserID},
		})
	}()

	<-started

	// 다른 유저의 질문 → 락 없이 정상 처리
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문 concurrent",
		Room: captureTestRoomID,
		JSON: &webhook.MessageJSON{UserID: "user-2"},
	})

	if metrics.alreadyProcessing != 0 {
		t.Fatalf("alreadyProcessing = %d, want 0", metrics.alreadyProcessing)
	}

	// user-2는 blockingGenerator가 아닌 새 호출이므로 started/unblock 채널 재사용 안됨
	// blockingGenerator의 calls는 2 (user-1 + user-2 각 1회)
	if gen.calls != 2 {
		t.Fatalf("generator.calls = %d, want 2", gen.calls)
	}

	close(unblock)
	<-done
}

func TestServiceAskLock_IsScopedByRoomAndThread(t *testing.T) {
	t.Parallel()

	started := make(chan struct{})
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: testActionAnswer, started: started, unblock: unblock}
	replier := &stubReplier{}
	metrics := &stubMetrics{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, gen, replier, allowGuard{}, metrics, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	thread1 := captureTestThreadID
	done := make(chan struct{})

	go func() {
		defer close(done)

		handleIrisMessage(t.Context(), svc, &webhook.Message{
			Msg:  "!질문 first",
			Room: captureTestRoomID,
			JSON: &webhook.MessageJSON{UserID: captureTestUserID, ThreadID: &thread1},
		})
	}()

	<-started

	// 같은 유저라도 room+thread가 다르면 ask lock에 걸리지 않아야 한다.
	thread2 := "thread-2"
	handleIrisMessage(t.Context(), svc, &webhook.Message{
		Msg:  "!질문 second",
		Room: "room-2",
		JSON: &webhook.MessageJSON{UserID: captureTestUserID, ThreadID: &thread2},
	})

	if metrics.alreadyProcessing != 0 {
		t.Fatalf("alreadyProcessing = %d, want 0", metrics.alreadyProcessing)
	}

	if gen.calls != 2 {
		t.Fatalf("generator.calls = %d, want 2", gen.calls)
	}

	close(unblock)
	<-done
}

func TestHandleAskCommandReturnsWhileAnswerJobRuns(t *testing.T) {
	t.Parallel()

	started := make(chan struct{}, 1)
	unblock := make(chan struct{})
	gen := &blockingGenerator{reply: testActionAnswer, started: started, unblock: unblock}
	replier := &stubReplier{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, gen, replier, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	svc.inlineCommandJobs = false

	defer func() {
		close(unblock)

		if err := svc.Close(); err != nil {
			t.Fatalf("Close() error = %v", err)
		}
	}()

	done := make(chan struct{})

	go func() {
		defer close(done)

		svc.handleAskCommand(t.Context(), &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, parse.ParsedCommand{Prompt: testHello})
	}()

	select {
	case <-done:
	case <-time.After(200 * time.Millisecond):
		t.Fatal("handleAskCommand did not return while answer job was still running")
	}

	select {
	case <-started:
	case <-time.After(time.Second):
		t.Fatal("answer job did not start")
	}
}

func TestCommandLockTimeoutIncludesQueueWait(t *testing.T) {
	t.Parallel()

	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{
		AsyncOptions: AsyncOptions{
			CaptureTimeout: time.Second,

			CommandWorkers:   2,
			CommandQueueSize: 4,
		}, GenerationTimeout: 10 * time.Millisecond,
		ImageVisionTimeout: 90 * time.Millisecond,
	})

	want := 4*100*time.Millisecond + userLockSlack
	if got := commandLockTimeout(svc, 10*time.Millisecond); got != want {
		t.Fatalf("commandLockTimeout = %v, want %v", got, want)
	}
}

func TestCloseDrainsCommandJobsBeforeMemoryCapturePool(t *testing.T) {
	t.Parallel()

	publisher := &stubPublisher{}
	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{memoryEnabled: true}, publisher, &stubGenerator{reply: testActionAnswer}, &stubReplier{}, allowGuard{}, nil, Options{AsyncOptions: AsyncOptions{CaptureTimeout: time.Second}})

	svc.inlineCommandJobs = false

	svc.handleAskCommand(t.Context(), &messageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}, parse.ParsedCommand{Prompt: testHello})

	if err := svc.Close(); err != nil {
		t.Fatalf("Close() error = %v", err)
	}

	if got := publisher.requestCount(); got != 1 {
		t.Fatalf("memory capture requests = %d, want 1", got)
	}
}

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
