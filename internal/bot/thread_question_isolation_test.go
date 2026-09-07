package bot

import (
	"context"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/sessioncmd"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

const (
	questionSessionA   = "session-a"
	questionRootA      = "root-a"
	questionDBSessionA = "session-a-1"
	questionDBRoomID   = "room-shared"
)

// 독립 root A/B는 분리하고 A의 재처리와 연결된 후속 질문은 A로 돌아가야 한다.
func TestQuestionRootsIsolateAndReplayRestoresOrigin(t *testing.T) {
	repo := &questionMetadataRepo{metadata: make(map[string]session.SessionMetadata)}
	catalog := &continuityCatalog{createdSessionIDs: []string{questionSessionA, "session-b"}}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{Catalog: catalog, MetadataRepo: repo})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	roots := []string{questionRootA, "root-b", questionRootA}
	want := []string{questionSessionA, "session-b", questionSessionA}

	for i, root := range roots {
		meta := messageContextFromIncoming(&types.IncomingMessage{RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: root})
		release, ok := resolveSessionAndAcquireAsk(t.Context(), svc, meta)

		if !ok {
			t.Fatalf("resolve root %s failed", root)
		}

		release()

		if meta.ActiveSessionID != want[i] {
			t.Fatalf("root %s resolved session=%q origin=%q, want %s/%s", root, meta.ActiveSessionID, meta.SessionOriginThreadID, want[i], root)
		}
	}

	if catalog.createIndex != 2 {
		t.Fatalf("created %d sessions, want 2", catalog.createIndex)
	}
}

type questionMetadataRepo struct {
	sessionMetadataRepo

	metadata map[string]session.SessionMetadata
	bindings []session.ThreadBinding
}

func (r *questionMetadataRepo) ResolveThread(_ context.Context, roomID, userID, threadID string) (session.ThreadResolution, error) {
	for id := range r.metadata {
		md := r.metadata[id]
		if md.RoomID == roomID && md.UserID == userID && md.ThreadID == threadID {
			return session.ThreadResolution{Metadata: md, Source: session.ThreadResolutionExactMetadata}, nil
		}
	}

	for _, binding := range r.bindings {
		if binding.RoomID == roomID && binding.UserID == userID && binding.ThreadID == threadID {
			return session.ThreadResolution{Metadata: r.metadata[binding.SessionID], Source: session.ThreadResolutionDurableBinding}, nil
		}
	}

	return session.ThreadResolution{}, session.ErrMetadataNotFound
}

func (r *questionMetadataRepo) Upsert(_ context.Context, md *session.SessionMetadata) error {
	r.metadata[md.SessionID] = *md
	return nil
}

func (r *questionMetadataRepo) NextSeq(context.Context, string, string) (int, error) {
	return len(r.metadata) + 1, nil
}

func (r *questionMetadataRepo) GetBySessionIDs(_ context.Context, ids []string) ([]session.SessionMetadata, error) {
	var result []session.SessionMetadata

	for _, id := range ids {
		if md, ok := r.metadata[id]; ok {
			result = append(result, md)
		}
	}

	return result, nil
}

// 실제 생성 입력으로 A의 질문·답변·요약이 B에 없고 A 후속에는 남는지 검증한다.
func TestQuestionPromptSeparatesRootsAndKeepsThreadContinuation(t *testing.T) {
	repo := &questionMetadataRepo{metadata: make(map[string]session.SessionMetadata)}
	catalog := &continuityCatalog{createdSessionIDs: []string{questionSessionA, "session-b", "session-after-load"}}
	store := &questionContextStore{sessions: make(map[string]session.Session)}
	generator := &stubGenerator{reply: "answer-a-marker"}
	svc := newTestService(t, store, &stubUserPreferences{}, generator, &stubReplier{}, allowGuard{}, nil, Options{Catalog: catalog, MetadataRepo: repo})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	ask := func(root, thread, prompt string) {
		meta := messageContextFromIncoming(&types.IncomingMessage{RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: root, ThreadID: thread, CanonicalMessageID: "message:" + root})
		svc.handleAskCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandAsk, Prompt: prompt})
	}
	ask(questionRootA, "", "question-a-marker")

	if generator.calls != 1 {
		t.Fatalf("A generation calls = %d", generator.calls)
	}

	a := store.sessions[questionSessionA]

	a.Summary = "summary-a-marker"
	store.sessions[questionSessionA] = a

	ask("root-b", "", "question-b-marker")

	if generator.calls != 2 {
		t.Fatalf("B generation calls = %d", generator.calls)
	}

	assertQuestionInputMarkers(t, generator.inputs[1], false)
	ask("follow-a", questionRootA, "continue-a")

	if generator.calls != 3 {
		t.Fatalf("follow-up generation calls = %d", generator.calls)
	}

	assertQuestionInputMarkers(t, generator.inputs[2], true)

	loadMeta := messageContextFromIncoming(&types.IncomingMessage{RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "load-command"})
	(sessioncmd.Controller{Deps: sessionCmdDeps(svc)}).HandleSessionLoadCommand(t.Context(), loadMeta, parse.ParsedCommand{Kind: parse.CommandSessionLoad, Prompt: "1"})

	if loadMeta.ActiveSessionID != questionSessionA {
		t.Fatalf("loaded session = %q, want session-a", loadMeta.ActiveSessionID)
	}

	ask("follow-load", "load-command", "continue-loaded")

	if generator.calls != 4 {
		t.Fatalf("loaded thread generation calls = %d", generator.calls)
	}

	assertQuestionInputMarkers(t, generator.inputs[3], true)
	ask("root-after-load", "", "new-independent-question")

	if generator.calls != 5 {
		t.Fatalf("root after load generation calls = %d", generator.calls)
	}

	assertQuestionInputMarkers(t, generator.inputs[4], false)
}

func assertQuestionInputMarkers(t *testing.T, input cliproxy.CompletionRequest, present bool) {
	t.Helper()

	for _, marker := range []string{"question-a-marker", "answer-a-marker", "summary-a-marker"} {
		found := false

		for _, msg := range input.Messages {
			if strings.Contains(msg.Content, marker) {
				found = true
			}
		}

		if found != present {
			t.Errorf("prompt marker %q present=%v, want %v", marker, found, present)
		}
	}
}

type questionContextStore struct {
	stubSessionStore

	sessions map[string]session.Session
}

func (s *questionContextStore) Load(_ context.Context, id, _, _ string) (session.Session, error) {
	return s.sessions[id], nil
}

func (s *questionContextStore) AppendTurnPairManagedIdempotent(_ context.Context, id, _, _, prompt, answer string, _ cliproxy.TokenUsage, _, _ string) error {
	state := s.sessions[id]

	state.Turns = append(state.Turns, session.Turn{Role: testRoleUser, Content: prompt}, session.Turn{Role: "assistant", Content: answer})
	s.sessions[id] = state

	return nil
}

func (r *questionMetadataRepo) IncrementTurnCountOnce(context.Context, string, string, string) (session.TurnCountApplyResult, error) {
	return session.TurnCountApplyResult{SessionFound: true, Applied: true}, nil
}

func (r *questionMetadataRepo) GetBySeq(_ context.Context, roomID, userID string, seq int) (*session.SessionMetadata, error) {
	for id := range r.metadata {
		md := r.metadata[id]
		if md.RoomID == roomID && md.UserID == userID && md.Seq == seq {
			return &md, nil
		}
	}

	return nil, session.ErrMetadataNotFound
}

func (r *questionMetadataRepo) BindThread(_ context.Context, binding session.ThreadBinding) (bool, error) {
	r.bindings = append(r.bindings, binding)
	return true, nil
}

// 활성 포인터가 B로 이동한 뒤 A를 다시 처리해도 생성·전송·turn을 늘리지 않는다.
func TestQuestionCanonicalRootReplayReusesOutboxAndTurn(t *testing.T) {
	repo := &questionMetadataRepo{metadata: make(map[string]session.SessionMetadata)}
	catalog := &continuityCatalog{createdSessionIDs: []string{questionSessionA, "session-b"}}
	store := &questionContextStore{sessions: make(map[string]session.Session)}
	generator := &stubGenerator{reply: "durable answer"}
	replier := &stubReplier{}
	svc := newTestService(t, store, &stubUserPreferences{}, generator, replier, allowGuard{}, nil, Options{Catalog: catalog, MetadataRepo: repo})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	outbox := &questionReplayOutbox{replies: make(map[string]usage.StagedReply)}

	svc.questionStatus.usage = outbox

	for _, root := range []string{questionRootA, "root-b", questionRootA} {
		meta := messageContextFromIncoming(&types.IncomingMessage{RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: root, CanonicalMessageID: "message:" + root})
		svc.handleAskCommand(t.Context(), meta, parse.ParsedCommand{Kind: parse.CommandAsk, Prompt: "question-" + root})
	}

	if catalog.createIndex != 2 || generator.calls != 2 || len(replier.commands) != 2 || len(store.sessions[questionSessionA].Turns) != 2 {
		t.Fatalf("replay counts: sessions=%d generations=%d sends=%d A turns=%d", catalog.createIndex, generator.calls, len(replier.commands), len(store.sessions[questionSessionA].Turns))
	}

	if outbox.replies["message:root-a"].ActiveSessionID != questionSessionA || catalog.activeSessionID != questionSessionA {
		t.Fatal("replay selected another session")
	}
}

type questionReplayOutbox struct {
	blockFailOutbox

	replies map[string]usage.StagedReply
}

func (o *questionReplayOutbox) LoadReply(_ context.Context, id string) (usage.StagedReply, bool, error) {
	reply, ok := o.replies[id]
	return reply, ok, nil
}

func (o *questionReplayOutbox) StageReply(_ context.Context, reply usage.StagedReply) (usage.StagedReply, error) {
	reply.Persisted = true
	o.replies[reply.CanonicalMessageID] = reply

	return reply, nil
}

func (o *questionReplayOutbox) MarkReplyDelivered(_ context.Context, id string) error {
	reply := o.replies[id]

	reply.Delivered = true
	o.replies[id] = reply

	return nil
}

func (o *questionReplayOutbox) ClearReply(_ context.Context, id string) error {
	reply := o.replies[id]

	reply.Finalized = true
	reply.ReplyText, reply.StorageText = "", ""
	o.replies[id] = reply

	return nil
}

func TestImageQuestionAdapterUsesIndependentRootScope(t *testing.T) {
	repo := &questionMetadataRepo{metadata: make(map[string]session.SessionMetadata)}
	catalog := &continuityCatalog{createdSessionIDs: []string{"image-a", "image-b"}}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{Catalog: catalog, MetadataRepo: repo})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	for i, root := range []string{"image-root-a", "image-root-b"} {
		meta := messageContextFromIncoming(&types.IncomingMessage{RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: root})
		if !(serviceImageRuntime{Service: svc}).ResolveActiveSessionUnderLock(t.Context(), meta) {
			t.Fatalf("image root %s failed", root)
		}

		if meta.ActiveSessionID != catalog.createdSessionIDs[i] || meta.SessionOriginThreadID != root {
			t.Fatalf("image session=%q origin=%q", meta.ActiveSessionID, meta.SessionOriginThreadID)
		}
	}
}

func TestSessionNewRootCommandOpensQuestionThread(t *testing.T) {
	repo := &questionMetadataRepo{metadata: make(map[string]session.SessionMetadata)}
	catalog := &continuityCatalog{createdSessionIDs: []string{"session-new"}}
	svc := newTestService(t, &stubSessionStore{}, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{Catalog: catalog, MetadataRepo: repo})
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	controller := sessioncmd.Controller{Deps: sessionCmdDeps(svc)}
	command := messageContextFromIncoming(&types.IncomingMessage{RoomID: captureTestRoomID, UserID: captureTestUserID, ChatLogID: "new-command"})
	controller.HandleSessionNewCommand(t.Context(), command, parse.ParsedCommand{Kind: parse.CommandSessionNew})

	follow := messageContextFromIncoming(&types.IncomingMessage{RoomID: captureTestRoomID, UserID: captureTestUserID, ThreadID: "new-command", ChatLogID: "follow-new"})
	if err := controller.ResolveQuestionSession(t.Context(), follow); err != nil {
		t.Fatal(err)
	}

	if follow.ActiveSessionID != command.ActiveSessionID || follow.ActiveSessionID != "session-new" || catalog.createIndex != 1 {
		t.Fatalf("new command=%q follow=%q creates=%d", command.ActiveSessionID, follow.ActiveSessionID, catalog.createIndex)
	}
}
