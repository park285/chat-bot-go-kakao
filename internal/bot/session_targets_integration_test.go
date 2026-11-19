package bot

import (
	"context"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/ai"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/usage"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/testutil"
)

const testAliasOwner = "alice"

func TestHTTPResetManagedAliasesAndActivePointerIntegration(t *testing.T) {
	for _, activeOther := range []bool{false, true} {
		name := "active points to selected conversation"

		if activeOther {
			name = "active points to distinct conversation"
		}

		t.Run(name, func(t *testing.T) {
			pool := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
			if err := dbmigrate.Apply(t.Context(), pool, pool.Config().ConnConfig.User); err != nil {
				t.Fatal(err)
			}

			client := testutil.NewValkeyClient(t)
			store := session.NewStore(client, time.Hour)

			t.Cleanup(func() {
				testutil.CloseNow(t, "session store", func() error { return store.CloseContext(context.WithoutCancel(t.Context())) })
			})

			catalog := session.NewValkeySessionCatalog(client, time.Hour)
			metadata := session.NewPGMetadataRepo(pool)
			selected := seedManagedTarget(t, metadata, catalog, store, testAliasOwner, "origin", 1, "selected")
			distinct := seedManagedTarget(t, metadata, catalog, store, testAliasOwner, "distinct", 2, "distinct")
			seedManagedTarget(t, metadata, catalog, store, "bob", "alias", 1, "other owner")

			if _, err := metadata.BindThread(t.Context(), session.ThreadBinding{
				RoomID: "room-alias", UserID: testAliasOwner, ThreadID: "alias", SessionID: selected,
			}); err != nil {
				t.Fatal(err)
			}

			active := selected

			if activeOther {
				active = distinct
			}

			if _, err := catalog.CreateSession(t.Context(), "room-alias", testAliasOwner, active); err != nil {
				t.Fatal(err)
			}

			svc := newTestService(t, store, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{
				UserLocker: userlock.NewInMemoryLocker(), Catalog: catalog, MetadataRepo: metadata, UsageRepository: usage.NewRepository(pool),
			})
			t.Cleanup(func() { testutil.CloseNow(t, "service", svc.Close) })

			targets := svc.SessionTargets()

			resetManagedAliasThroughHTTP(t, targets)

			assertManagedTargetTurns(t, targets, testAliasOwner, "origin", "")
			assertManagedTargetTurns(t, targets, testAliasOwner, "alias", "")
			assertManagedTargetTurns(t, targets, testAliasOwner, "distinct", "distinct")
			assertManagedTargetTurns(t, targets, "bob", "alias", "other owner")

			wantActive := ""

			if activeOther {
				wantActive = "distinct"
			}

			assertManagedTargetTurns(t, targets, testAliasOwner, "", wantActive)
		})
	}
}

func resetManagedAliasThroughHTTP(t *testing.T, targets admin.SessionManager) {
	t.Helper()

	auth := admin.NewAuthorizer("test-token", []string{testOperatorID}, map[string]string{testOperatorID: admin.RoleOperator.String()}, nil)
	handler := admin.NewHandlerWithAuthorizer(auth, time.Now(), nil, targets, &stubAdminAudit{}, nil)
	req := httptest.NewRequestWithContext(t.Context(), http.MethodPost, "/admin/sessions/reset",
		strings.NewReader(`{"roomId":"room-alias","threadId":"alias","userId":"alice"}`))
	req.Header.Set(admin.HeaderAdminToken, "test-token")
	req.Header.Set(admin.HeaderAdminUserID, testOperatorID)
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	if rec.Code != http.StatusOK {
		t.Fatalf("reset status=%d body=%s", rec.Code, rec.Body.String())
	}
}

func seedManagedTarget(t *testing.T, metadata *session.PGMetadataRepo, catalog *session.ValkeySessionCatalog, store *session.Store, user, thread string, seq int, content string) string {
	t.Helper()

	id, err := session.NewSessionID()
	if err != nil {
		t.Fatal(err)
	}

	if err := metadata.Upsert(t.Context(), &session.SessionMetadata{SessionID: id, RoomID: "room-alias", UserID: user, ThreadID: thread, Seq: seq}); err != nil {
		t.Fatal(err)
	}

	if _, err := catalog.CreateSession(t.Context(), "room-alias", user, id); err != nil {
		t.Fatal(err)
	}

	if err := store.AppendTurnPairIdempotent(t.Context(), id, "room-alias", user, content, "answer", ai.TokenUsage{}, "fixture", "seed:"+id); err != nil {
		t.Fatal(err)
	}

	return id
}

func assertManagedTargetTurns(t *testing.T, targets admin.SessionManager, user, thread, want string) {
	t.Helper()

	got, err := targets.Load(t.Context(), "room-alias", thread, user)
	if err != nil {
		t.Fatal(err)
	}

	if want == "" {
		if len(got.Turns) != 0 {
			t.Fatalf("%s/%s retained cleared conversation: %+v", user, thread, got.Turns)
		}

		return
	}

	if len(got.Turns) != 2 || got.Turns[0].Content != want || got.Turns[1].Content != "answer" {
		t.Fatalf("%s/%s changed unrelated conversation: %+v", user, thread, got.Turns)
	}
}
