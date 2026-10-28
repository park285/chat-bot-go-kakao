package bot

import (
	"context"
	"errors"
	"fmt"
	"net/http"
	"net/http/httptest"
	"strings"
	"sync"
	"testing"
	"testing/synctest"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/admin"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/draw/generation"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/parse"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/quota"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/userlock"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
)

type ownerTargetMetadata struct{ stubMetadataRepoForResolve }

func (r *ownerTargetMetadata) ResolveThread(_ context.Context, room, user, thread string) (session.ThreadResolution, error) {
	for i := range r.metas {
		md := &r.metas[i]
		if md.RoomID == room && md.UserID == user && md.ThreadID == thread {
			return session.ThreadResolution{Metadata: *md, Source: session.ThreadResolutionExactMetadata}, nil
		}
	}

	return session.ThreadResolution{}, session.ErrMetadataNotFound
}

func mustSessionTargets(t *testing.T, service *Service) admin.SessionManager {
	t.Helper()

	targets := service.SessionTargets()
	if targets == nil {
		t.Fatal("session target fixture requires a service")
	}

	return targets
}

func TestSessionTargetsKeepOwnersAndDoNotCreateOnReadsOrReset(t *testing.T) {
	store := &stubSessionStore{session: session.Session{Turns: []session.Turn{{Role: testRoleUser, Content: "private", CreatedAt: time.Now()}}}}
	repo := &ownerTargetMetadata{metas: []session.SessionMetadata{
		{SessionID: "alice-session", RoomID: testRoomID, UserID: "alice", ThreadID: "same-thread"},
		{SessionID: "bob-session", RoomID: testRoomID, UserID: "bob", ThreadID: "same-thread"},
	}}
	catalog := &stubCatalogForResolve{activeSessionID: "unrelated"}
	svc := newTestService(t, store, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, Options{Catalog: catalog, MetadataRepo: repo})
	targets := mustSessionTargets(t, svc)

	assertTargetOwnersIsolated(t, targets, store)

	before := store.resetCalls

	for _, thread := range []string{"missing", ""} {
		sess, err := targets.Load(t.Context(), testRoomID, thread, "missing-user")
		if thread == "" {
			if err == nil {
				t.Fatal("foreign active pointer metadata must fail closed")
			}
		} else if err != nil || len(sess.Turns) != 0 {
			t.Fatalf("missing read=%+v err=%v", sess, err)
		}
	}

	if err := targets.Reset(t.Context(), testRoomID, "missing", "alice"); err != nil {
		t.Fatal(err)
	}

	if store.resetCalls != before || repo.upsertCalled || catalog.setActiveID != "" {
		t.Fatal("read/reset created or activated a session")
	}

	if _, err := targets.Load(t.Context(), testRoomID, "same-thread", ""); err == nil {
		t.Fatal("missing owner accepted")
	}
}

func assertTargetOwnersIsolated(t *testing.T, targets admin.SessionManager, store *stubSessionStore) {
	t.Helper()

	for _, user := range []string{"alice", "bob"} {
		if _, err := targets.Load(t.Context(), testRoomID, "same-thread", user); err != nil {
			t.Fatal(err)
		}

		if store.loadRoom != user+"-session" || store.loadThread != "" || store.loadUser != "" {
			t.Fatalf("raw scope reached store: %+v", store)
		}

		if err := targets.Reset(t.Context(), testRoomID, "same-thread", user); err != nil {
			t.Fatal(err)
		}

		if store.resetRoom != user+"-session" || store.resetThread != "" || store.resetUser != "" {
			t.Fatalf("reset scope=%+v", store)
		}
	}
}

func TestSessionTargetResetCannotRaceAppendOrPointerMutation(t *testing.T) {
	locker := userlock.NewInMemoryLocker()
	store := &stubSessionStore{}
	replies := &stubReplier{}
	opts := managedResetOptions(testRoomID, "alice", "thread")

	opts.UserLocker = locker

	svc := newTestService(t, store, &stubUserPreferences{}, &stubGenerator{}, replies, allowGuard{}, nil, opts)
	meta := &types.MessageContext{RoomID: testRoomID, UserID: "alice", ThreadID: "thread", ActiveSessionID: testManagedResetSessionID}

	for _, scope := range []types.LockScope{types.LockScopeAsk, types.LockScopeSession, types.LockScopeDraw, types.LockScopeImage} {
		key, err := resolveUserLockKey(meta, scope)
		if err != nil {
			t.Fatal(err)
		}

		handle, ok, err := locker.Acquire(t.Context(), key, 0)
		if err != nil || !ok || handle == nil {
			t.Fatalf("lock=%v err=%v", ok, err)
		}

		if err := mustSessionTargets(t, svc).Reset(t.Context(), testRoomID, "thread", "alice"); !errors.Is(err, admin.ErrSessionTargetBusy) {
			t.Fatalf("Reset() error = %v, want ErrSessionTargetBusy while %s lock is held", err, scope)
		}

		if err := handle.Release(t.Context()); err != nil {
			t.Fatal(err)
		}
	}

	if store.resetCalls != 0 || len(replies.messages) != 0 {
		t.Fatal("admin contention mutated session or sent target-user reply")
	}

	if err := mustSessionTargets(t, svc).Reset(t.Context(), testRoomID, "thread", "alice"); err != nil {
		t.Fatal(err)
	}

	if store.resetCalls != 1 {
		t.Fatalf("reset calls=%d", store.resetCalls)
	}
}

func TestHTTPSessionTargetsRequireOwnerAndPreserveRoles(t *testing.T) {
	store := &stubSessionStore{session: session.Session{Turns: []session.Turn{{Role: testRoleUser, Content: "owner-text"}}}}
	svc := newTestService(t, store, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, managedResetOptions(testRoomID, "alice", "thread"))
	auth := admin.NewAuthorizer("token", []string{testOperatorID, testViewerID}, map[string]string{testOperatorID: admin.RoleOperator.String(), testViewerID: admin.RoleViewer.String()}, nil)
	handler := admin.NewHandlerWithAuthorizer(auth, time.Now(), nil, mustSessionTargets(t, svc), &stubAdminAudit{}, nil)

	for _, tc := range []struct {
		method, path, body, actor string
		status                    int
	}{
		{http.MethodGet, "/admin/sessions?roomId=room", "", testViewerID, http.StatusBadRequest},
		{http.MethodPost, "/admin/sessions/reset", `{"roomId":"room"}`, testOperatorID, http.StatusBadRequest},
		{http.MethodPost, "/admin/sessions/reset", `{"roomId":"room","threadId":"thread","userId":"alice"}`, testViewerID, http.StatusForbidden},
		{http.MethodGet, "/admin/sessions?roomId=room&threadId=thread&userId=alice", "", testViewerID, http.StatusOK},
		{http.MethodPost, "/admin/sessions/reset", `{"roomId":"room","threadId":"thread","userId":"alice"}`, testOperatorID, http.StatusOK},
	} {
		req := httptest.NewRequestWithContext(t.Context(), tc.method, tc.path, strings.NewReader(tc.body))
		req.Header.Set(admin.HeaderAdminToken, "token")
		req.Header.Set(admin.HeaderAdminUserID, tc.actor)
		req.Header.Set("Content-Type", "application/json")

		rec := httptest.NewRecorder()
		handler.ServeHTTP(rec, req)

		if rec.Code != tc.status {
			t.Fatalf("%s %s: status=%d body=%s", tc.method, tc.path, rec.Code, rec.Body.String())
		}
	}

	if store.loadRoom != testManagedResetSessionID || store.resetRoom != testManagedResetSessionID || store.resetCalls != 1 {
		t.Fatalf("managed HTTP target=%+v", store)
	}
}

func TestHTTPSessionTargetsReadWithoutLocksAndRejectBusyResetWithConflict(t *testing.T) {
	locker := userlock.NewInMemoryLocker()
	store := &stubSessionStore{session: session.Session{Turns: []session.Turn{{Role: testRoleUser, Content: "owner-text"}}}}
	opts := managedResetOptions(testRoomID, "alice", "thread")

	opts.UserLocker = locker

	svc := newTestService(t, store, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
	auth := admin.NewAuthorizer("token", []string{testOperatorID}, map[string]string{testOperatorID: admin.RoleOperator.String()}, nil)
	handler := admin.NewHandlerWithAuthorizer(auth, time.Now(), nil, mustSessionTargets(t, svc), &stubAdminAudit{}, nil)

	// 대상 사용자의 질문이 처리 중인 상태를 흉내 낸다.
	key, err := resolveUserLockKey(&types.MessageContext{RoomID: testRoomID, UserID: "alice", ThreadID: "thread", ActiveSessionID: testManagedResetSessionID}, types.LockScopeAsk)
	if err != nil {
		t.Fatal(err)
	}

	handle, ok, err := locker.Acquire(t.Context(), key, 0)
	if err != nil || !ok || handle == nil {
		t.Fatalf("acquire ask lock: ok=%v err=%v", ok, err)
	}

	serve := func(method, path, body string) *httptest.ResponseRecorder {
		return serveOperatorAdminRequest(t, handler, method, path, body)
	}

	if rec := serve(http.MethodGet, "/admin/sessions?roomId=room&threadId=thread&userId=alice", ""); rec.Code != http.StatusOK {
		t.Fatalf("GET while ask lock held: status=%d body=%s", rec.Code, rec.Body.String())
	}

	rec := serve(http.MethodPost, "/admin/sessions/reset", `{"roomId":"room","threadId":"thread","userId":"alice"}`)
	if rec.Code != http.StatusConflict || !strings.Contains(rec.Body.String(), `"session target busy"`) {
		t.Fatalf("reset while ask lock held: status=%d body=%s, want 409 session target busy", rec.Code, rec.Body.String())
	}

	if store.resetCalls != 0 {
		t.Fatalf("busy reset mutated session: resetCalls=%d", store.resetCalls)
	}

	// 관리 조회가 잠금을 잡지 않으므로 조회 직후에도 같은 사용자의 ask 잠금을 다시 얻을 수 있다.
	if err = handle.Release(t.Context()); err != nil {
		t.Fatal(err)
	}

	if rec := serve(http.MethodGet, "/admin/sessions?roomId=room&threadId=thread&userId=alice", ""); rec.Code != http.StatusOK {
		t.Fatalf("GET status=%d", rec.Code)
	}

	again, ok, err := locker.Acquire(t.Context(), key, 0)
	if err != nil || !ok || again == nil {
		t.Fatalf("ask lock after admin read: ok=%v err=%v", ok, err)
	}

	if err = again.Release(t.Context()); err != nil {
		t.Fatal(err)
	}
}

func serveOperatorAdminRequest(t *testing.T, handler http.Handler, method, path, body string) *httptest.ResponseRecorder {
	t.Helper()

	req := httptest.NewRequestWithContext(t.Context(), method, path, strings.NewReader(body))
	req.Header.Set(admin.HeaderAdminToken, "token")
	req.Header.Set(admin.HeaderAdminUserID, testOperatorID)
	req.Header.Set("Content-Type", "application/json")

	rec := httptest.NewRecorder()
	handler.ServeHTTP(rec, req)

	return rec
}

type sessionTargetDrawOperations struct {
	quota.DrawOperations

	reserveDelay   time.Duration
	reserveErr     error
	reservedExempt bool
	reservedLease  time.Duration
	finalizing     chan context.Context
	finish         <-chan struct{}
}

func (o *sessionTargetDrawOperations) ReserveDraw(ctx context.Context, meta *types.MessageContext, exempt bool, lease time.Duration) (quota.DrawOperation, error) {
	o.reservedExempt = exempt
	o.reservedLease = lease

	if o.reserveDelay > 0 {
		time.Sleep(o.reserveDelay)
	}

	if o.reserveErr != nil {
		return quota.DrawOperation{}, o.reserveErr
	}

	op, err := o.DrawOperations.ReserveDraw(ctx, meta, exempt, lease)
	if err != nil {
		return op, fmt.Errorf("reserve session-target draw: %w", err)
	}

	return op, nil
}

func (o *sessionTargetDrawOperations) FinishDraw(ctx context.Context, op quota.DrawOperation, state quota.DrawState) error {
	if o.finalizing != nil {
		o.finalizing <- ctx

		<-o.finish
	}

	if err := o.DrawOperations.FinishDraw(ctx, op, state); err != nil {
		return fmt.Errorf("finish session-target draw: %w", err)
	}

	return nil
}

type sessionTargetDrawCreator struct {
	started chan context.Context
	finish  <-chan struct{}
}

func (c sessionTargetDrawCreator) GenerateImage(ctx context.Context, _, _ string) (*draw.DrawImageResult, error) {
	c.started <- ctx

	select {
	case <-c.finish:
		return &draw.DrawImageResult{ImageData: []byte("generated"), MIMEType: testMIMEImagePNG}, nil
	case <-ctx.Done():
		return nil, ctx.Err()
	}
}

func (c sessionTargetDrawCreator) GenerateImageEdit(ctx context.Context, _ *draw.DrawImageEditRequest) (*draw.DrawImageResult, error) {
	return c.GenerateImage(ctx, "", "")
}

const (
	sessionTargetDrawOwner     = "draw-lifetime-owner"
	sessionTargetDrawThread    = "draw-lifetime-thread"
	sessionTargetDrawCommand   = "command"
	sessionTargetDrawUpload    = "upload"
	sessionTargetDrawReference = "thread-reference"
)

type sessionTargetDrawFixture struct {
	service    *Service
	store      *stubSessionStore
	locker     *userlock.InMemoryLocker
	controller draw.Controller
	operations *sessionTargetDrawOperations
	receipts   *routingDrawOperations
	replier    *sessionTargetImageReplies
	meta       *types.MessageContext
}

func newSessionTargetDrawFixture(t *testing.T, messageID string, exempt bool) *sessionTargetDrawFixture {
	t.Helper()

	store := &stubSessionStore{}
	locker := userlock.NewInMemoryLocker()
	opts := managedResetOptions(testRoomID, sessionTargetDrawOwner, sessionTargetDrawThread)

	opts.UserLocker = locker

	if exempt {
		opts.ImageQuotaExemptUserIDs = []string{sessionTargetDrawOwner}
	}

	applyBubbleStateStores(&opts)

	svc := newTestService(t, store, &stubUserPreferences{}, &stubGenerator{}, &stubReplier{}, allowGuard{}, nil, opts)
	t.Cleanup(func() {
		if err := svc.Close(); err != nil {
			t.Error(err)
		}
	})

	receipts := &routingDrawOperations{states: make(map[string]quota.DrawState)}
	operations := &sessionTargetDrawOperations{DrawOperations: receipts}
	replier := &sessionTargetImageReplies{}
	controller := newDrawPackageController(svc)

	controller.Deps.Operations = operations
	controller.Deps.ImageReplier = replier

	return &sessionTargetDrawFixture{
		service: svc, store: store, locker: locker, controller: controller,
		operations: operations, receipts: receipts, replier: replier,
		meta: &types.MessageContext{
			RoomID: testRoomID, UserID: sessionTargetDrawOwner, ThreadID: sessionTargetDrawThread,
			CanonicalMessageID: messageID,
		},
	}
}

func TestSessionTargetResetWaitsForDrawPreparationAndFinalizer(t *testing.T) {
	for _, entry := range []string{sessionTargetDrawCommand, sessionTargetDrawUpload, sessionTargetDrawReference} {
		t.Run(entry, func(t *testing.T) {
			synctest.Test(t, func(t *testing.T) {
				runSessionTargetDrawLifetime(t, entry)
			})
		})
	}
}

func runSessionTargetDrawLifetime(t *testing.T, entry string) {
	t.Helper()

	fixture := newSessionTargetDrawFixture(t, "draw-lock-lifetime", true)
	providerFinish := make(chan struct{})
	finishProvider := sync.OnceFunc(func() { close(providerFinish) })
	finalizerFinish := make(chan struct{})
	finishFinalizer := sync.OnceFunc(func() { close(finalizerFinish) })

	defer finishFinalizer()
	defer finishProvider()

	creator := sessionTargetDrawCreator{started: make(chan context.Context, 1), finish: providerFinish}

	fixture.controller.Deps.ImageCreator = generation.NewChainedImageCreatorWithReserves(creator, 600*time.Second, 15*time.Second)
	fixture.operations.finalizing = make(chan context.Context, 1)
	fixture.operations.finish = finalizerFinish

	if entry == sessionTargetDrawCommand {
		fixture.operations.reserveDelay = 90 * time.Second
	}

	jobCtx := fixture.prepareDraw(t, entry, creator.started)
	assertSessionTargetDrawBudgets(jobCtx, t, fixture.operations)

	// 준비 90초는 기존 660초 TTL에 포함되지만 provider의 약 585초 예산에는 포함되지 않는다.
	synctest.Sleep(571 * time.Second)

	if err := jobCtx.Err(); err != nil {
		t.Fatalf("valid detached child canceled before its deadline: %v", err)
	}

	fixture.assertResetRejected(t, "reset crossed still-live draw after pre-enqueue time exhausted the old lock TTL")

	if fixture.store.resetCalls != 0 || fixture.store.appendCalls != 0 || fixture.replier.calls != 0 {
		t.Errorf("before provider join: resets=%d appends=%d images=%d", fixture.store.resetCalls, fixture.store.appendCalls, fixture.replier.calls)
	}

	finishProvider()

	finalizerCtx := <-fixture.operations.finalizing

	fixture.assertResetRejected(t, "reset crossed draw finalizer before actual join")

	if fixture.store.appendCalls != 1 || fixture.replier.calls != 1 {
		t.Errorf("draw did not reach append/send: appends=%d images=%d", fixture.store.appendCalls, fixture.replier.calls)
	}

	synctest.Sleep(16 * time.Second)

	if finalizerCtx.Err() == nil {
		t.Fatal("finalizer cleanup deadline did not expire")
	}

	fixture.assertResetRejected(t, "cleanup cancellation released draw lock before finalizer joined")
	finishFinalizer()
	synctest.Wait()
	fixture.assertResetSucceeds(t, "reset after joined finalizer")
}

func (f *sessionTargetDrawFixture) prepareDraw(t *testing.T, entry string, started <-chan context.Context) context.Context {
	t.Helper()

	ctx, cancel := context.WithTimeout(t.Context(), 120*time.Second)
	defer cancel()

	prepared := make(chan struct{})

	go func() {
		defer close(prepared)

		invokeSessionTargetDraw(ctx, f.controller, f.meta, entry, func(context.Context) (types.ImageDownloadResult, error) {
			time.Sleep(90 * time.Second)

			return types.ImageDownloadResult{Data: []byte("base"), MIMEType: testMIMEImagePNG}, nil
		})
	}()

	jobCtx := <-started

	<-prepared

	return jobCtx
}

func assertSessionTargetDrawBudgets(jobCtx context.Context, t *testing.T, operations *sessionTargetDrawOperations) {
	t.Helper()

	if !operations.reservedExempt || operations.reservedLease != 660*time.Second {
		t.Fatalf("exempt durable reservation lost its independent lease: exempt=%v lease=%v", operations.reservedExempt, operations.reservedLease)
	}

	deadline, ok := jobCtx.Deadline()
	if !ok || time.Until(deadline) >= 585*time.Second || time.Until(deadline) < 584*time.Second {
		t.Fatalf("provider deadline does not reserve cleanup: remaining=%v", time.Until(deadline))
	}
}

func (f *sessionTargetDrawFixture) assertResetRejected(t *testing.T, message string) {
	t.Helper()

	if err := mustSessionTargets(t, f.service).Reset(t.Context(), testRoomID, sessionTargetDrawThread, sessionTargetDrawOwner); err == nil {
		t.Error(message)
	}
}

func (f *sessionTargetDrawFixture) assertResetSucceeds(t *testing.T, message string) {
	t.Helper()

	if err := mustSessionTargets(t, f.service).Reset(t.Context(), testRoomID, sessionTargetDrawThread, sessionTargetDrawOwner); err != nil {
		t.Fatalf("%s: %v", message, err)
	}
}

type sessionTargetImageReplies struct{ calls int }

func (r *sessionTargetImageReplies) SendImageReply(context.Context, types.ImageReplyCommand) error {
	r.calls++
	return nil
}

func invokeSessionTargetDraw(ctx context.Context, controller draw.Controller, meta *types.MessageContext, entry string, loader draw.DrawImageLoader) {
	switch entry {
	case sessionTargetDrawCommand:
		controller.HandleDrawImageCommand(ctx, meta, parse.ParsedCommand{Accepted: true, Kind: parse.CommandDrawImage, Prompt: "cat"})
	case sessionTargetDrawUpload:
		controller.HandleIncomingDrawImageEditBlob(ctx, meta, "cat", true, loader)
	case sessionTargetDrawReference:
		draw.NewThreadReferenceHandler(controller).HandleIncomingDrawImageBlob(ctx, meta, "cat", loader)
	}
}

func TestSessionTargetDrawEarlyExitReleasesLock(t *testing.T) {
	for _, failure := range []string{"reserve-failure", "pool-rejection", "paid-admission-rejection", "upload-canceled", "thread-reference-canceled"} {
		t.Run(failure, func(t *testing.T) {
			synctest.Test(t, func(t *testing.T) {
				runSessionTargetDrawEarlyExit(t, failure)
			})
		})
	}
}

func runSessionTargetDrawEarlyExit(t *testing.T, failure string) {
	t.Helper()

	fixture := newSessionTargetDrawFixture(t, "draw-early-exit", false)
	creator := &uncalledDrawCreator{}

	fixture.controller.Deps.ImageCreator = creator

	entry := fixture.configureEarlyExit(t, failure)
	ctx, cancel := context.WithCancel(t.Context())

	defer cancel()

	invokeSessionTargetDraw(ctx, fixture.controller, fixture.meta, entry, func(loadCtx context.Context) (types.ImageDownloadResult, error) {
		cancel()

		return types.ImageDownloadResult{}, loadCtx.Err()
	})
	synctest.Wait()

	if creator.calls.Load() != 0 || fixture.store.appendCalls != 0 {
		t.Fatal("rejected or canceled draw reached provider/session append")
	}

	assertDrawSettlementLockReleased(t, fixture.locker, fixture.meta)
	fixture.assertResetSucceeds(t, "early exit leaked a mutation lock")

	if fixture.store.resetCalls != 1 {
		t.Fatalf("reset calls=%d, want 1", fixture.store.resetCalls)
	}

	fixture.assertEarlyExitReceipt(t, failure)
}

func (f *sessionTargetDrawFixture) configureEarlyExit(t *testing.T, failure string) string {
	t.Helper()

	switch failure {
	case "reserve-failure":
		f.operations.reserveErr = errors.New("reservation unavailable")
	case "pool-rejection":
		if err := f.service.drawPool.CloseContext(t.Context()); err != nil {
			t.Fatal(err)
		}
	case "paid-admission-rejection":
		f.controller.Deps.AcquirePaidWork = func(context.Context, *types.MessageContext) (func(), bool) {
			return nil, false
		}
	case "upload-canceled":
		return sessionTargetDrawUpload
	case "thread-reference-canceled":
		return sessionTargetDrawReference
	}

	return sessionTargetDrawCommand
}

func (f *sessionTargetDrawFixture) assertEarlyExitReceipt(t *testing.T, failure string) {
	t.Helper()

	f.receipts.mu.Lock()

	state := f.receipts.states[f.meta.CanonicalMessageID]
	f.receipts.mu.Unlock()

	if failure == "pool-rejection" || failure == "paid-admission-rejection" {
		if state != quota.DrawReleased {
			t.Fatalf("rejected operation state=%q, want released", state)
		}
	} else if state != "" {
		t.Fatalf("failed preparation/reservation created operation: %q", state)
	}
}

// failingTargetLocker는 잠금 backend 장애를 흉내 낸다. 점유(정상 경쟁)와 달리 원인을 돌려준다.
type failingTargetLocker struct{ err error }

func (l failingTargetLocker) Acquire(context.Context, string, time.Duration) (userlock.Handle, bool, error) {
	return nil, false, l.err
}

func TestHTTPSessionTargetResetReportsLockBackendFailureAsServerError(t *testing.T) {
	backendErr := fmt.Errorf("valkey acquire: %w", userlock.ErrBackendUnavailable)
	store := &stubSessionStore{}
	replies := &stubReplier{}
	opts := managedResetOptions(testRoomID, "alice", "thread")

	opts.UserLocker = failingTargetLocker{err: backendErr}

	svc := newTestService(t, store, &stubUserPreferences{}, &stubGenerator{}, replies, allowGuard{}, nil, opts)

	err := mustSessionTargets(t, svc).Reset(t.Context(), testRoomID, "thread", "alice")
	if errors.Is(err, admin.ErrSessionTargetBusy) || !errors.Is(err, userlock.ErrBackendUnavailable) {
		t.Fatalf("Reset() error = %v, want backend cause without ErrSessionTargetBusy", err)
	}

	auth := admin.NewAuthorizer("token", []string{testOperatorID}, map[string]string{testOperatorID: admin.RoleOperator.String()}, nil)
	handler := admin.NewHandlerWithAuthorizer(auth, time.Now(), nil, mustSessionTargets(t, svc), &stubAdminAudit{}, nil)

	rec := serveOperatorAdminRequest(t, handler, http.MethodPost, "/admin/sessions/reset", `{"roomId":"room","threadId":"thread","userId":"alice"}`)
	if rec.Code != http.StatusInternalServerError {
		t.Fatalf("reset with lock backend failure: status=%d body=%s, want 500", rec.Code, rec.Body.String())
	}

	if store.resetCalls != 0 || len(replies.messages) != 0 {
		t.Fatal("lock backend failure mutated session or sent target-user reply")
	}
}
