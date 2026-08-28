package bot

import (
	"context"
	"errors"
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/chatstats"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/profile"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

type canonicalLookupStub struct {
	members []profile.NicknameMember
	err     error
}

func (c canonicalLookupStub) LookupProfileImages(context.Context, string, string) ([]string, error) {
	return nil, nil
}

func (c canonicalLookupStub) ListMembers(context.Context, string) ([]profile.NicknameMember, error) {
	return nil, nil
}

func (c canonicalLookupStub) ListMembersByUserID(context.Context, string, []string) ([]profile.NicknameMember, error) {
	return c.members, c.err
}

func (c canonicalLookupStub) ListNicknameHistory(context.Context, string, string, int) ([]chatstats.NicknameHistoryEntry, error) {
	return nil, nil
}

func (c canonicalLookupStub) SearchNicknameByExact(context.Context, string, string) ([]profile.NicknameLookupResult, error) {
	return nil, nil
}

func TestCB07MentionNicknameDerivedFromCanonicalIdentity_2694e952(t *testing.T) {
	t.Parallel()

	got := canonicalSenderNicknameOverride("canonical-nick", "spoofed-nick")
	if got != "canonical-nick" {
		t.Fatalf("nickname = %q, want canonical-nick", got)
	}
}

func TestCB07SpoofedSenderNameNotRenderedInReply_2694e952(t *testing.T) {
	t.Parallel()

	meta := &types.MessageContext{UserID: "12345", RoomID: captureTestRoomID, SenderName: "spoofed @everyone admin"}

	target, ok := mentionTargetFromContext(meta, "RealNickname")
	if !ok {
		t.Fatal("mentionTargetFromContext returned ok=false")
	}

	if target.Nickname != "RealNickname" {
		t.Fatalf("nickname = %q, want RealNickname (canonical), not spoofed sender name", target.Nickname)
	}

	if target.UserID != 12345 {
		t.Fatalf("userID = %d, want 12345", target.UserID)
	}
}

func TestCB07CanonicalSenderNicknameResolvesByUserID_2694e952(t *testing.T) {
	t.Parallel()

	svc := &Service{
		profileLookup: canonicalLookupStub{
			members: []profile.NicknameMember{{UserID: "12345", Nickname: testCanonicalMentionNickname}},
		},
	}

	meta := &types.MessageContext{UserID: "12345", RoomID: captureTestRoomID, SenderName: "spoofed"}

	if got := canonicalSenderNickname(t.Context(), svc.profileLookup, meta); got != testCanonicalMentionNickname {
		t.Fatalf("canonicalSenderNickname = %q, want CanonNick", got)
	}
}

func TestCB07CanonicalLookupFailureFallsBackToSenderName_2694e952(t *testing.T) {
	t.Parallel()

	svc := &Service{
		profileLookup: canonicalLookupStub{err: errors.New("iris unavailable")},
	}

	meta := &types.MessageContext{UserID: "12345", RoomID: captureTestRoomID, SenderName: "FallbackNick"}

	canonical := canonicalSenderNickname(t.Context(), svc.profileLookup, meta)
	if canonical != "" {
		t.Fatalf("canonicalSenderNickname on error = %q, want empty", canonical)
	}

	target, ok := mentionTargetFromContext(meta, canonical)
	if !ok || target.Nickname != "FallbackNick" {
		t.Fatalf("fallback target = %#v ok=%v, want sender-name fallback", target, ok)
	}
}

func TestPrepareMentionedAnswerPersistsCanonicalPrefixAndTarget(t *testing.T) {
	t.Parallel()

	svc := &Service{profileLookup: canonicalLookupStub{
		members: []profile.NicknameMember{{UserID: "12345", Nickname: testCanonicalMentionNickname}},
	}}
	meta := &types.MessageContext{UserID: "12345", RoomID: captureTestRoomID, SenderName: "stale"}

	prepared := prepareMentionedAnswer(t.Context(), svc, meta, testActionAnswer)
	if prepared != "@"+testCanonicalMentionNickname+"\n\nanswer" {
		t.Fatalf("prepared answer = %q, want canonical mentioned answer", prepared)
	}

	target, ok := mentionedAnswerTarget(meta, prepared)
	if !ok || target.UserID != 12345 || target.Nickname != testCanonicalMentionNickname {
		t.Fatalf("mentioned target = %#v ok=%v, want canonical target", target, ok)
	}
}

func TestPrepareMentionedAnswerRejectsMultilineNickname(t *testing.T) {
	t.Parallel()

	svc := &Service{profileLookup: canonicalLookupStub{
		members: []profile.NicknameMember{{UserID: "12345", Nickname: "bad\nname"}},
	}}
	meta := &types.MessageContext{UserID: "12345", RoomID: captureTestRoomID, SenderName: "fallback"}

	if got := prepareMentionedAnswer(t.Context(), svc, meta, testActionAnswer); got != testActionAnswer {
		t.Fatalf("prepared answer = %q, want unmentioned fallback", got)
	}
}

func TestPrepareMentionedAnswerEscapesMarkdownNickname(t *testing.T) {
	t.Parallel()

	const nickname = `**관리자** [링크](https://example.com)`

	svc := &Service{profileLookup: canonicalLookupStub{
		members: []profile.NicknameMember{{UserID: "12345", Nickname: nickname}},
	}}
	meta := &types.MessageContext{UserID: "12345", RoomID: captureTestRoomID}

	prepared := prepareMentionedAnswer(t.Context(), svc, meta, testActionAnswer)
	if strings.Contains(prepared, nickname) {
		t.Fatalf("prepared answer contains unescaped nickname: %q", prepared)
	}

	target, ok := mentionedAnswerTarget(meta, prepared)
	if !ok || target.Nickname != nickname {
		t.Fatalf("mentioned target = %#v ok=%v, want original nickname", target, ok)
	}
}

func canonicalSenderNicknameOverride(canonical, sender string) string {
	meta := &types.MessageContext{UserID: "1", SenderName: sender}

	target, ok := mentionTargetFromContext(meta, canonical)
	if !ok {
		return ""
	}

	return target.Nickname
}
