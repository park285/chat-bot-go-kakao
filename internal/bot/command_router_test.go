package bot

import (
	"context"
	"os"
	"path/filepath"
	"regexp"
	"runtime"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

func TestCommandRouterCoversDeclaredCommandKinds(t *testing.T) {
	t.Parallel()

	declared := declaredCommandKindsForTest(t)
	intentionalNoRouter := map[parse.CommandKind]string{
		parse.CommandUnknown:       "zero value is rejected before router dispatch",
		parse.CommandDrawImageEdit: "observed image edit commands are handled before router dispatch",
	}

	for _, kind := range declared {
		if _, ok := intentionalNoRouter[kind]; ok {
			continue
		}

		if _, ok := commandHandlers[kind]; !ok {
			t.Fatalf("command kind %q has no router handler", kind)
		}
	}

	for kind := range commandHandlers {
		if _, ok := intentionalNoRouter[kind]; ok {
			t.Fatalf("command kind %q should remain outside command router: %s", kind, intentionalNoRouter[kind])
		}
	}
}

func TestNewServiceComposesAndReusesCommandRouter(t *testing.T) {
	svc := newTestService(
		t,
		&stubSessionStore{},
		&stubUserPreferences{},
		&stubGenerator{reply: "ok"},
		&stubReplier{},
		allowGuard{},
		&stubMetrics{},
		Options{},
	)
	testutil.CloseOnCleanup(t, "svc.Close", svc.Close)

	router, ok := svc.commands.(*commandRouter)
	if !ok {
		t.Fatalf("commands = %T, want *commandRouter", svc.commands)
	}

	if router.service != svc {
		t.Fatal("command router was not composed for its owning service")
	}

	meta := &types.MessageContext{RoomID: captureTestRoomID, UserID: captureTestUserID}
	parsed := parse.ParsedCommand{Kind: parse.CommandAskUsage}

	if !dispatchCommand(withInlineCommandJobs(t.Context()), svc, meta, parsed) {
		t.Fatal("dispatchCommand() = false, want handled")
	}

	if svc.commands != router {
		t.Fatal("service replaced its composed command router during dispatch")
	}
}

func TestDispatchCommandUsesNarrowDispatcherSeam(t *testing.T) {
	dispatcher := &recordingCommandDispatcher{handled: true}
	svc := &Service{commands: dispatcher}
	parsed := parse.ParsedCommand{Kind: parse.CommandAsk}

	if !dispatchCommand(t.Context(), svc, &types.MessageContext{}, parsed) {
		t.Fatal("dispatchCommand() = false, want injected result")
	}

	if dispatcher.calls != 1 || dispatcher.lastKind != parse.CommandAsk {
		t.Fatalf("dispatcher = %+v, want one CommandAsk call", dispatcher)
	}

	if dispatchCommand(t.Context(), &Service{}, &types.MessageContext{}, parsed) {
		t.Fatal("dispatchCommand() with nil dispatcher = true, want false")
	}
}

type recordingCommandDispatcher struct {
	calls    int
	handled  bool
	lastKind parse.CommandKind
}

func (d *recordingCommandDispatcher) dispatch(_ context.Context, _ *types.MessageContext, parsed parse.ParsedCommand) bool {
	d.calls++

	d.lastKind = parsed.Kind

	return d.handled
}

var commandKindDeclPattern = regexp.MustCompile(`(?m)^\s*Command[A-Za-z0-9_]*\s+CommandKind\s*=\s*"([^"]*)"`)

func declaredCommandKindsForTest(t *testing.T) []parse.CommandKind {
	t.Helper()

	_, filename, _, ok := runtime.Caller(0)
	if !ok {
		t.Fatal("locate command router test")
	}

	typesPath := filepath.Join(filepath.Dir(filename), "parse", "types.go")
	// #nosec G304 -- 테스트가 고정된 repository-local parse/types.go만 읽는다.
	data, err := os.ReadFile(typesPath)
	if err != nil {
		t.Fatalf("read parse/types.go: %v", err)
	}

	matches := commandKindDeclPattern.FindAllSubmatch(data, -1)
	if len(matches) == 0 {
		t.Fatal("no CommandKind declarations found in parse/types.go")
	}

	kinds := make([]parse.CommandKind, 0, len(matches))
	for _, match := range matches {
		kinds = append(kinds, parse.CommandKind(match[1]))
	}

	return kinds
}
