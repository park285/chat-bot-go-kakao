package session

import (
	"context"
	"errors"
	"slices"
	"testing"
	"time"

	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/session/memoryv2"
)

func catalogIndexScores(t *testing.T, client valkey.Client) []valkey.ZScore {
	t.Helper()

	scores, err := client.Do(t.Context(), client.B().Zrange().
		Key(memoryv2.SessionIndexKey("room", "user")).Min("0").Max("-1").Withscores().Build()).AsZScores()
	if err != nil {
		t.Fatalf("read session index: %v", err)
	}

	return scores
}

type catalogCapCase struct {
	name       string
	count      int
	targetRank int
	tiedScores bool
}

func TestSetActiveSessionKeepsSelectedMemberWhenRepairingCap(t *testing.T) {
	tests := []catalogCapCase{
		{name: "oldest_one_over", count: 201, targetRank: 0},
		{name: "middle_one_over", count: 201, targetRank: 100},
		{name: "newest_one_over", count: 201, targetRank: 200},
		{name: "oldest_fifty_over", count: 250, targetRank: 0},
		{name: "inside_overflow_boundary", count: 250, targetRank: 49},
		{name: "outside_overflow_boundary", count: 250, targetRank: 50},
		{name: "tied_scores", count: 201, targetRank: 0, tiedScores: true},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			runCatalogCapCase(t, test)
		})
	}
}

func runCatalogCapCase(t *testing.T, test catalogCapCase) {
	t.Helper()

	catalog, server, client := newTestCatalog(t)
	base := time.Now().UTC().Add(-time.Hour).Truncate(time.Second)

	for rank := range test.count {
		score := base

		if !test.tiedScores {
			score = base.Add(time.Duration(rank) * time.Second)
		}

		seedSessionIndex(t.Context(), t, client, mustNewSessionID(t), score)
	}

	before := catalogIndexScores(t, client)
	target := before[test.targetRank].Member
	seedStringKey(t.Context(), t, client, memoryv2.ActiveSessionKey("room", "user"), before[1].Member)

	if err := catalog.SetActiveSession(t.Context(), "room", "user", target); err != nil {
		t.Fatalf("select existing member: %v", err)
	}

	assertCatalogCapPublication(t, catalog, server, client, before, target)
}

func wantCatalogCapOrder(before []valkey.ZScore, target string) []valkey.ZScore {
	overflow := len(before) - sessionIndexMaxEntries
	want := make([]valkey.ZScore, 0, sessionIndexMaxEntries)
	removed := 0

	for _, member := range before {
		if member.Member != target && removed < overflow {
			removed++

			continue
		}

		want = append(want, member)
	}

	return want
}

func assertCatalogCapPublication(t *testing.T, catalog *ValkeySessionCatalog, server interface{ TTL(string) time.Duration }, client valkey.Client, before []valkey.ZScore, target string) {
	t.Helper()

	want := wantCatalogCapOrder(before, target)
	if got := catalogIndexScores(t, client); !slices.Equal(got, want) {
		t.Fatalf("index order/scores after select = %v, want %v", got, want)
	}

	active, err := catalog.GetActiveSession(t.Context(), "room", "user")
	if err != nil || active != target {
		t.Fatalf("active pointer = %q, %v; want %q", active, err, target)
	}

	if ttl := server.TTL(memoryv2.ActiveSessionKey("room", "user")); ttl <= 0 {
		t.Fatalf("active pointer TTL = %v, want positive", ttl)
	}

	if err := catalog.SetActiveSession(t.Context(), "room", "user", target); err != nil {
		t.Fatalf("repeat selection: %v", err)
	}

	if repeated := catalogIndexScores(t, client); !slices.Equal(repeated, want) {
		t.Fatalf("repeat selection changed index: %v", repeated)
	}
}

func TestSetActiveSessionKeepsNewMemberAtCap(t *testing.T) {
	catalog, _, client := newTestCatalog(t)
	base := time.Now().UTC().Add(-time.Hour).Truncate(time.Second)

	for rank := range sessionIndexMaxEntries {
		seedSessionIndex(t.Context(), t, client, mustNewSessionID(t), base.Add(time.Duration(rank)*time.Second))
	}

	before := catalogIndexScores(t, client)
	target := mustNewSessionID(t)

	if err := catalog.SetActiveSession(t.Context(), "room", "user", target); err != nil {
		t.Fatalf("select new member: %v", err)
	}

	after := catalogIndexScores(t, client)
	if len(after) != sessionIndexMaxEntries {
		t.Fatalf("new selection index count = %d, want %d", len(after), sessionIndexMaxEntries)
	}

	if after[len(after)-1].Member != target {
		t.Fatalf("new selected member missing: newest=%q, want %q", after[len(after)-1].Member, target)
	}

	if !slices.Equal(after[:len(after)-1], before[1:]) {
		t.Fatal("new selection changed retained members' scores or order")
	}
}

func TestSetActiveSessionRejectsInvalidTTLBeforeWriting(t *testing.T) {
	for _, ttl := range []time.Duration{0, 500 * time.Microsecond} {
		t.Run(ttl.String(), func(t *testing.T) {
			_, _, client := newTestCatalog(t)
			oldID, target := mustNewSessionID(t), mustNewSessionID(t)
			seedSessionIndex(t.Context(), t, client, oldID, time.Now().UTC())
			seedStringKey(t.Context(), t, client, memoryv2.ActiveSessionKey("room", "user"), oldID)

			catalog := NewValkeySessionCatalog(client, ttl)
			if err := catalog.SetActiveSession(t.Context(), "room", "user", target); err == nil {
				t.Fatal("invalid TTL was accepted")
			}

			if got := catalogIndexScores(t, client); len(got) != 1 || got[0].Member != oldID {
				t.Fatalf("invalid TTL changed index: %v", got)
			}

			active, err := catalog.GetActiveSession(t.Context(), "room", "user")
			if err != nil || active != oldID {
				t.Fatalf("invalid TTL changed active pointer: %q, %v", active, err)
			}
		})
	}
}

func TestSetActiveSessionWrongTypeKeepsPreviousPointer(t *testing.T) {
	catalog, _, client := newTestCatalog(t)
	oldID, target := mustNewSessionID(t), mustNewSessionID(t)
	seedStringKey(t.Context(), t, client, memoryv2.SessionIndexKey("room", "user"), "wrong-type")
	seedStringKey(t.Context(), t, client, memoryv2.ActiveSessionKey("room", "user"), oldID)

	if err := catalog.SetActiveSession(t.Context(), "room", "user", target); err == nil {
		t.Fatal("WRONGTYPE index was accepted")
	}

	active, err := catalog.GetActiveSession(t.Context(), "room", "user")
	if err != nil || active != oldID {
		t.Fatalf("WRONGTYPE changed active pointer: %q, %v", active, err)
	}
}

// unknownEvalClient는 스크립트가 실제로 실행된 호출(EVALSHA 또는 NOSCRIPT 뒤의 EVAL)의 응답만
// 결과 불명으로 바꾼다. NOSCRIPT는 실행되지 않은 응답이라 그대로 돌려줘 valkey-go가 EVAL로 넘어가게 한다.
type unknownEvalClient struct {
	valkey.Client

	calls int
}

func (c *unknownEvalClient) Do(ctx context.Context, cmd valkey.Completed) valkey.ValkeyResult {
	if name := cmd.Commands()[0]; name != "EVALSHA" && name != "EVAL" {
		return c.Client.Do(ctx, cmd)
	}

	resp := c.Client.Do(ctx, cmd)
	if valkeyErr, ok := valkey.IsValkeyErr(resp.Error()); ok && valkeyErr.IsNoScript() {
		return resp
	}

	c.calls++

	return valkey.NewErrorResult(context.DeadlineExceeded)
}

// scriptCommandRecorder는 스크립트 명령 이름을 순서대로 기록한다.
type scriptCommandRecorder struct {
	valkey.Client

	commands []string
}

func (c *scriptCommandRecorder) Do(ctx context.Context, cmd valkey.Completed) valkey.ValkeyResult {
	if name := cmd.Commands()[0]; name == "EVALSHA" || name == "EVAL" {
		c.commands = append(c.commands, name)
	}

	return c.Client.Do(ctx, cmd)
}

func TestSetActiveSessionReusesServerScriptCache(t *testing.T) {
	_, _, client := newTestCatalog(t)
	recorder := &scriptCommandRecorder{Client: client}
	catalog := NewValkeySessionCatalog(recorder, time.Minute)

	for range 2 {
		if err := catalog.SetActiveSession(t.Context(), "room", "user", mustNewSessionID(t)); err != nil {
			t.Fatalf("SetActiveSession() error = %v", err)
		}
	}

	// 첫 호출은 서버에 스크립트가 없어 EVALSHA가 NOSCRIPT로 끝나고 EVAL로 등록한다. 두 번째 호출은 EVALSHA만 보낸다.
	if want := []string{"EVALSHA", "EVAL", "EVALSHA"}; !slices.Equal(recorder.commands, want) {
		t.Fatalf("script commands = %v, want %v", recorder.commands, want)
	}
}

func TestSetActiveSessionKeepsUnknownCommandOutcome(t *testing.T) {
	_, _, client := newTestCatalog(t)
	unknownClient := &unknownEvalClient{Client: client}
	catalog := NewValkeySessionCatalog(unknownClient, time.Minute)
	target := mustNewSessionID(t)

	err := catalog.SetActiveSession(t.Context(), "room", "user", target)
	if !errors.Is(err, context.DeadlineExceeded) || unknownClient.calls != 1 {
		t.Fatalf("unknown command outcome = %v, calls=%d; want deadline error and no retry", err, unknownClient.calls)
	}

	active, readErr := catalog.GetActiveSession(t.Context(), "room", "user")
	if readErr != nil || active != target {
		t.Fatalf("unknown result fixture did not execute script: active=%q err=%v", active, readErr)
	}
}
