package privacylog

import (
	"log/slog"
	"maps"
	"slices"
	"testing"
)

const bannedKeyGateFixture = `package fixture

import (
	"context"
	"log/slog"
	"net/http"
)

const nicknameKey = "nickname"

type wrapped struct{ logger *slog.Logger }

type deps struct{ Logger *slog.Logger }

type controller struct{ Deps deps }

func emit(ctx context.Context, logger *slog.Logger, c controller, w *wrapped, userID, sid, v string) {
	logger.Warn("event",
		slog.String("target_user_id", userID),
		slog.String("room", userID),
		slog.String("sid", sid),
	)

	slog.With("nickname", userID).Warn("query")

	w.logger.With("session_id", sid)

	c.Deps.Logger.Warn("evt", "nickname", v, "query", v)

	slog.Warn("evt", "message_text", v)

	slog.String(nicknameKey, v)

	_ = slog.Attr{Key: "target_user_id", Value: slog.StringValue(v)}

	logger.InfoContext(ctx, "evt", "display_name", v)

	logger.ErrorContext(ctx, "answer", slog.String("room", userID))

	http.Error(nil, "nickname", 500)
}
`

func bannedKeyCounts(t *testing.T, rel, source string) map[string]int {
	t.Helper()

	counts := make(map[string]int)

	for _, violation := range scanSourceForBannedLogAttrKeys(t, rel, source) {
		counts[violation.key]++
	}

	return counts
}

func requireBannedKeyCounts(t *testing.T, rel, source string, want map[string]int) {
	t.Helper()

	got := bannedKeyCounts(t, rel, source)
	if !maps.Equal(got, want) {
		t.Fatalf("scan(%s) banned key counts = %#v, want %#v", rel, got, want)
	}
}

func TestBannedLogAttrKeyGateDetectsCompilingBypassForms(t *testing.T) {
	t.Parallel()

	requireBannedKeyCounts(t, "internal/bot/fixture.go", bannedKeyGateFixture, map[string]int{
		"target_user_id":     2,
		bannedKeyNickname:    3,
		"query":              1,
		bannedKeyMessageText: 1,
		"display_name":       1,
	})
}

func TestBannedLogAttrKeyGateAddsPathScopedKeysInsideSession(t *testing.T) {
	t.Parallel()

	requireBannedKeyCounts(t, "internal/session/fixture.go", bannedKeyGateFixture, map[string]int{
		"target_user_id":     2,
		bannedKeyNickname:    3,
		"query":              1,
		bannedKeyMessageText: 1,
		"display_name":       1,
		"sid":                1,
		"session_id":         1,
	})
}

func TestBannedLogAttrKeyGateScopesPathPrefixOnDirectoryBoundary(t *testing.T) {
	t.Parallel()

	for _, rel := range []string{"internal/sessionstore/fixture.go", "internal/sessions/fixture.go"} {
		counts := bannedKeyCounts(t, rel, bannedKeyGateFixture)

		if counts["sid"] != 0 || counts["session_id"] != 0 {
			t.Fatalf("scan(%s) applied the internal/session scope to a sibling directory: %#v", rel, counts)
		}
	}
}

const refValueGateFixture = `package fixture

import (
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func emit(logger *slog.Logger, sid, key string) {
	logger.Warn("hashed", slog.String("sid_ref", privacylog.Ref(sid)))

	keyRef := privacylog.Ref(key)
	logger.Warn("hashed_via_local", slog.String("key_ref", keyRef))

	logger.Warn("raw", slog.String("sid_ref", sid))

	logger.Warn("raw_loose", "session_id_ref", sid)
}
`

func TestRefValueGateDetectsUnhashedRefAttrs(t *testing.T) {
	t.Parallel()

	violations := scanSourceForUnhashedRefAttrs(t, "internal/session/fixture.go", refValueGateFixture)
	if len(violations) != 2 {
		t.Fatalf("unhashed *_ref findings = %#v, want the two raw sid attrs", violations)
	}

	if violations[0].key != "sid_ref" || violations[1].key != "session_id_ref" {
		t.Fatalf("unhashed keys = %q/%q, want sid_ref/session_id_ref", violations[0].key, violations[1].key)
	}
}

const localRefShadowFixture = `package fixture

import "log/slog"

func Ref(v string) string { return v }

func emit(logger *slog.Logger, sid string) {
	logger.Warn("shadowed", slog.String("sid_ref", Ref(sid)))
}
`

func TestRefValueGateRejectsLocallyDefinedRef(t *testing.T) {
	t.Parallel()

	violations := scanSourceForUnhashedRefAttrs(t, "internal/session/fixture.go", localRefShadowFixture)
	if len(violations) != 1 || violations[0].key != "sid_ref" {
		t.Fatalf("local Ref shadow findings = %#v, want the sid_ref attr flagged", violations)
	}

	if inside := scanSourceForUnhashedRefAttrs(t, privacylogPathPrefix+"/fixture.go", localRefShadowFixture); len(inside) != 0 {
		t.Fatalf("bare Ref inside privacylog findings = %#v, want none", inside)
	}
}

const refReboundFixture = `package fixture

import (
	"log/slog"

	"github.com/kapu/chat-bot-go-kakao/internal/platform/privacylog"
)

func emit(logger *slog.Logger, sid, raw string) {
	hashed := privacylog.Ref(sid)
	hashed = raw

	logger.Warn("rebound", slog.String("sid_ref", hashed))
}
`

func TestRefValueGateRejectsReboundRefIdent(t *testing.T) {
	t.Parallel()

	violations := scanSourceForUnhashedRefAttrs(t, "internal/session/fixture.go", refReboundFixture)
	if len(violations) != 1 || violations[0].key != "sid_ref" {
		t.Fatalf("rebound Ref ident findings = %#v, want the sid_ref attr flagged", violations)
	}
}

const variadicSpreadFixture = `package fixture

import "log/slog"

func emitResolved(logger *slog.Logger, v string) {
	args := []any{"nickname", v}

	args = append(args, "message_text", v)

	logger.Warn("evt", args...)
}

func emitOpaque(logger *slog.Logger, v string) {
	args := []any{"room", v}

	args = decorate(args)

	logger.Warn("evt", args...)
}

func decorate(args []any) []any { return args }
`

func TestBannedKeyGateResolvesVariadicSpreadSlices(t *testing.T) {
	t.Parallel()

	requireBannedKeyCounts(t, "internal/bot/spread.go", variadicSpreadFixture, map[string]int{
		bannedKeyNickname:    1,
		bannedKeyMessageText: 1,
	})
}

func TestStaticKeyGateFlagsUnresolvableVariadicSpread(t *testing.T) {
	t.Parallel()

	scanned := scanSource(t, "internal/bot/spread.go", variadicSpreadFixture)

	spreads := make([]unresolvedKeySite, 0)

	for _, site := range scanned.unresolved {
		if site.spread {
			spreads = append(spreads, site)
		}
	}

	if len(spreads) != 1 || spreads[0].ident != "args" {
		t.Fatalf("unresolved spread sites = %#v, want the opaque args slice only", scanned.unresolved)
	}
}

const slogAliasFixture = `package fixture

import slg "log/slog"

func emit(logger *slg.Logger, v string) {
	slg.Warn("evt", "nickname", v)

	logger.Warn("evt", slg.String("query", v))

	_ = slg.Attr{Key: "message_text", Value: slg.StringValue(v)}
}
`

const slogDotImportFixture = `package fixture

import . "log/slog"

func emit(v string) {
	Warn("evt", "nickname", v)

	Warn("evt", String("query", v))

	_ = Attr{Key: "message_text", Value: StringValue(v)}
}
`

func TestBannedKeyGateFollowsSlogImportPathNotName(t *testing.T) {
	t.Parallel()

	want := map[string]int{bannedKeyNickname: 1, "query": 1, bannedKeyMessageText: 1}

	for name, fixture := range map[string]string{"alias": slogAliasFixture, "dot": slogDotImportFixture} {
		t.Run(name, func(t *testing.T) {
			t.Parallel()

			requireBannedKeyCounts(t, "internal/bot/fixture.go", fixture, want)
		})
	}
}

const attrKindFixture = `package fixture

import "log/slog"

func emit(logger *slog.Logger, id int64, name string) {
	logger.Warn("a", slog.Int64("user_id", id))

	logger.Warn("b", slog.String("user_id", name))

	logger.Warn("c", slog.Any("user_id", id))

	logger.Warn("d", slog.String("room", name))
}
`

func TestAttrKeyKindScanSeparatesTypedAndUntypedConstructors(t *testing.T) {
	t.Parallel()

	kinds := make(map[string][]string)

	for _, site := range scanSource(t, "internal/bot/fixture.go", attrKindFixture).kinds {
		kinds[site.key] = append(kinds[site.key], site.kind)
	}

	if want := []string{slog.KindInt64.String(), slog.KindString.String(), slog.KindAny.String()}; !slices.Equal(kinds["user_id"], want) {
		t.Fatalf("user_id kinds = %#v, want %#v", kinds["user_id"], want)
	}

	if want := []string{slog.KindString.String()}; !slices.Equal(kinds["room"], want) {
		t.Fatalf("room kinds = %#v, want %#v", kinds["room"], want)
	}
}
