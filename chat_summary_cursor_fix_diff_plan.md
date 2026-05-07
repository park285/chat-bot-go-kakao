# `!요약` 커서 미사용 버그 수정안

작성 목적: 현재 `chat-bot-go-kakao`의 `!요약` 기능에서 `chat_summary_cursors`에 마지막 요약 메시지 ID를 저장하지만, 다음 요약 조회 시 이 값을 `afterId`로 사용하지 않는 문제를 수정하기 위한 DIFF 수준의 작업 문서입니다.

대상 저장소: `park285/chat-bot-go-kakao`

주요 대상 파일:

- `internal/bot/summary_loader.go`
- `internal/bot/summary_handler_test.go`
- 선택 사항: `internal/bot/summary_render.go`, `internal/bot/summary_handler.go`

---

## 1. 현재 문제 요약

현재 `!요약` 흐름은 다음과 같습니다.

1. `!요약` 명령을 받습니다.
2. IRIS의 `QueryRecentMessages`를 호출합니다.
3. 최신 메시지를 최대 1000건까지 가져옵니다.
4. 요약 결과를 생성합니다.
5. 최종 답장 전송이 성공하면 `chat_summary_cursors`에 `last_message_id`를 저장합니다.
6. 하지만 다음 `!요약` 실행 시 이 저장 커서를 읽어서 `afterId`로 넘기지 않습니다.

즉, 현재 구현은 “책갈피를 저장하지만 다음에 책갈피를 사용하지 않는 상태”입니다.

현재 코드상 `summary_loader.go`의 `loadChatSummaryMessages`는 `chatSummaryCursors.Load(...)`를 호출하지 않고, `pageCursor := chatSummaryPageCursor{}`에서 시작합니다. 이후 페이지네이션도 `BeforeID` 기반으로만 이루어집니다.

반면 `summary_handler.go`의 `runChatSummary`는 최종 답장 전송 성공 후 `s.chatSummaryCursors.Store(ctx, scope, maxChatSummaryMessageID(messages))`를 호출합니다. 따라서 저장은 되지만 조회에 반영되지 않습니다.

---

## 2. 목표 동작

수정 후 목표 동작은 아래와 같습니다.

### 2.1 저장 커서가 없는 첫 실행

기존 동작을 유지합니다.

- IRIS에 `afterId` 없이 요청합니다.
- 최신 메시지를 가져옵니다.
- IRIS가 요청 limit보다 적게 반환하는 환경을 고려해, 필요한 경우 `beforeId`로 더 과거 페이지를 이어서 조회합니다.
- 최대 1000건까지 요약합니다.

### 2.2 저장 커서가 있는 실행

새 동작입니다.

- `chat_summary_cursors`에서 `room_id + user_id + thread_id` 기준 커서를 읽습니다.
- 커서가 있으면 첫 IRIS 요청에 `afterId = storedCursor`를 넣습니다.
- IRIS는 `afterId`가 있을 때 `_id ASC`로 반환하므로, 오래된 새 메시지부터 순서대로 가져옵니다.
- IRIS가 내부적으로 page size를 더 작게 반환하는 경우를 대비해, 다음 요청에는 `afterId = 현재 페이지의 max SequenceID`를 넣어 앞으로 페이지네이션합니다.
- 최대 1000건까지만 요약하고, 성공 시 마지막 요약 메시지 ID를 저장합니다.
- 새 메시지가 1000건을 넘는 경우에도 앞쪽 1000건부터 요약하므로 메시지를 건너뛰지 않습니다. 다음 `!요약`에서 이어서 처리할 수 있습니다.

### 2.3 저장 커서가 최신 메시지와 같은 경우

- `afterId` 요청 결과가 비어 있습니다.
- 최신 1건을 확인했을 때 `latestID == storedCursor`이면 새 메시지가 없는 것입니다.
- `요약할 새 채팅이 없습니다.`를 반환합니다.
- 커서는 갱신하지 않습니다.

### 2.4 저장 커서가 현재 방의 최신 메시지보다 큰 경우

이 경우는 정상 상태가 아닙니다. 예를 들어 예전 버전에서 다른 ID 체계의 값이 저장되었거나, DB가 재구성되어 `_id` 범위가 달라진 경우입니다.

- `afterId = storedCursor` 요청 결과가 비어 있습니다.
- 최신 1건을 조회했을 때 `latestID < storedCursor`이면 저장 커서가 현재 IRIS 데이터보다 앞서 있는 invalid cursor로 판단합니다.
- 이때는 커서를 무시하고 기존 “최신 1000건 요약” 경로로 fallback합니다.
- 요약 성공 후 정상적인 `SequenceID` 기준 커서로 덮어씁니다.

---

## 3. 핵심 설계

현재 `chatSummaryPageCursor`는 `BeforeID`만 표현할 수 있습니다.

현재 구조:

```go
type chatSummaryPageCursor struct {
    useBeforeID bool
    beforeID    int64
}
```

수정 후에는 페이지네이션 방향을 명시해야 합니다.

```go
type chatSummaryPageMode int

const (
    chatSummaryPageModeLatest chatSummaryPageMode = iota
    chatSummaryPageModeAfter
    chatSummaryPageModeBefore
)

type chatSummaryPageCursor struct {
    mode chatSummaryPageMode
    id   int64
}
```

이렇게 바꾸는 이유는 다음과 같습니다.

- 저장 커서가 있으면 `afterId`로 앞으로 읽어야 합니다.
- 저장 커서가 없으면 기존처럼 최신 페이지에서 시작해야 합니다.
- 최신 페이지에서 시작한 뒤 추가 수집이 필요하면 `beforeId`로 과거 방향을 읽어야 합니다.
- `afterId`와 `beforeId`는 IRIS API에서 상호 배타적입니다. 따라서 한 구조체 안에서 둘 중 하나만 명확하게 설정해야 합니다.

---

## 4. Primary Patch

아래 패치는 핵심 수정안입니다.

```diff
diff --git a/internal/bot/summary_loader.go b/internal/bot/summary_loader.go
index a180d38..proposed 100644
--- a/internal/bot/summary_loader.go
+++ b/internal/bot/summary_loader.go
@@
 import (
 	"context"
 	"fmt"
+	"log/slog"
 	"sort"
 	"strconv"
 	"strings"

 	iris "github.com/park285/iris-client-go/iris"
 )

+type chatSummaryPageMode int
+
+const (
+	// chatSummaryPageModeLatest means "start from the latest page".
+	// This is the first-run behavior when no stored cursor exists.
+	chatSummaryPageModeLatest chatSummaryPageMode = iota
+
+	// chatSummaryPageModeAfter means "continue from a stored cursor".
+	// IRIS returns these pages in ascending _id order.
+	chatSummaryPageModeAfter
+
+	// chatSummaryPageModeBefore means "page backwards from an already-loaded
+	// latest page". This is used only for the no-cursor latest-window path.
+	chatSummaryPageModeBefore
+)
+
 type chatSummaryPageCursor struct {
-	useBeforeID bool
-	beforeID    int64
+	mode chatSummaryPageMode
+	id   int64
 }

 type chatSummaryMessageCollector struct {
 	messages  []iris.RecentMessage
 	seen      map[int64]struct{}
@@

 //nolint:gocritic // 메시지 목록과 한도 도달 여부를 함께 반환하는 내부 로더다.
 func (s summaryController) loadChatSummaryMessages(ctx context.Context, meta *messageContext, roomID int64, scope chatSummaryScope) ([]iris.RecentMessage, bool, error) {
-	pageCursor := chatSummaryPageCursor{}
+	pageCursor := s.initialChatSummaryPageCursor(ctx, scope)
+
+	messages, hitLimit, err := s.loadChatSummaryMessagesFromCursor(ctx, meta, roomID, scope, pageCursor)
+	if err != nil {
+		return nil, false, err
+	}
+
+	if len(messages) > 0 || pageCursor.mode != chatSummaryPageModeAfter {
+		return messages, hitLimit, nil
+	}
+
+	fallbackToLatest, err := s.shouldFallbackChatSummaryCursorToLatest(ctx, roomID, scope, pageCursor.id)
+	if err != nil {
+		return nil, false, err
+	}
+
+	if !fallbackToLatest {
+		return messages, hitLimit, nil
+	}
+
+	return s.loadChatSummaryMessagesFromCursor(ctx, meta, roomID, scope, chatSummaryPageCursor{})
+}
+
+func (s summaryController) initialChatSummaryPageCursor(ctx context.Context, scope chatSummaryScope) chatSummaryPageCursor {
+	if s.chatSummaryCursors == nil {
+		return chatSummaryPageCursor{}
+	}
+
+	storedCursor, ok, err := s.chatSummaryCursors.Load(ctx, scope)
+	if err != nil {
+		if s.logger != nil {
+			s.logger.Warn(
+				"chat_summary_cursor_load_failed",
+				slog.Any("error", err),
+				slog.String("room", scope.RoomID),
+				slog.String("user_id", scope.UserID),
+				slog.String("thread_id", scope.ThreadID),
+			)
+		}
+
+		return chatSummaryPageCursor{}
+	}
+
+	if !ok || storedCursor <= 0 {
+		return chatSummaryPageCursor{}
+	}
+
+	return chatSummaryPageCursor{mode: chatSummaryPageModeAfter, id: storedCursor}
+}
+
+func (s summaryController) loadChatSummaryMessagesFromCursor(ctx context.Context, meta *messageContext, roomID int64, scope chatSummaryScope, pageCursor chatSummaryPageCursor) ([]iris.RecentMessage, bool, error) {
 	collector := newChatSummaryMessageCollector(parseOptionalSummaryInt64(meta.chatLogID))

 	for collector.remaining() > 0 {
 		pageLimit := min(chatSummaryPageLimit, collector.remaining())
@@

 	return collector.messages, len(collector.messages) >= chatSummaryLimit, nil
 }

+func (s summaryController) shouldFallbackChatSummaryCursorToLatest(ctx context.Context, roomID int64, scope chatSummaryScope, storedCursor int64) (bool, error) {
+	if storedCursor <= 0 {
+		return false, nil
+	}
+
+	recentReq, err := buildChatSummaryRecentMessagesRequest(roomID, scope, chatSummaryPageCursor{}, 1)
+	if err != nil {
+		return false, fmt.Errorf("build latest chat summary message request: %w", err)
+	}
+
+	resp, err := s.chatAnalytics.QueryRecentMessages(ctx, recentReq)
+	if err != nil {
+		return false, fmt.Errorf("query latest chat summary message: %w", err)
+	}
+
+	if !hasChatSummaryMessages(resp) {
+		return false, nil
+	}
+
+	latestID := maxChatSummaryMessageID(resp.Messages)
+
+	return latestID > 0 && latestID < storedCursor, nil
+}
+
 func hasChatSummaryMessages(resp *iris.RecentMessagesResponse) bool {
 	return resp != nil && len(resp.Messages) > 0
 }

 func (c *chatSummaryPageCursor) advance(messages []iris.RecentMessage) bool {
-	nextBeforeID := minChatSummaryMessageID(messages)
-	if nextBeforeID <= 0 || (c.useBeforeID && nextBeforeID >= c.beforeID) {
-		return false
-	}
-
-	c.useBeforeID = true
-	c.beforeID = nextBeforeID
-
-	return true
+	switch c.mode {
+	case chatSummaryPageModeAfter:
+		nextAfterID := maxChatSummaryMessageID(messages)
+		if nextAfterID <= 0 || nextAfterID <= c.id {
+			return false
+		}
+
+		c.id = nextAfterID
+
+		return true
+	case chatSummaryPageModeLatest, chatSummaryPageModeBefore:
+		nextBeforeID := minChatSummaryMessageID(messages)
+		if nextBeforeID <= 0 || (c.mode == chatSummaryPageModeBefore && nextBeforeID >= c.id) {
+			return false
+		}
+
+		c.mode = chatSummaryPageModeBefore
+		c.id = nextBeforeID
+
+		return true
+	default:
+		return false
+	}
 }
@@
 func buildChatSummaryRecentMessagesRequest(roomID int64, scope chatSummaryScope, cursor chatSummaryPageCursor, limit int) (iris.QueryRecentMessagesRequest, error) {
 	req := iris.QueryRecentMessagesRequest{
 		ChatID: roomID,
 		Limit:  limit,
 	}

-	if cursor.useBeforeID {
-		beforeID := cursor.beforeID
+	switch cursor.mode {
+	case chatSummaryPageModeAfter:
+		afterID := cursor.id
+
+		req.AfterID = &afterID
+	case chatSummaryPageModeBefore:
+		beforeID := cursor.id

 		req.BeforeID = &beforeID
 	}

 	if scope.ThreadID == "" {
diff --git a/internal/bot/summary_handler_test.go b/internal/bot/summary_handler_test.go
index current..proposed 100644
--- a/internal/bot/summary_handler_test.go
+++ b/internal/bot/summary_handler_test.go
@@
 func TestHandleChatSummaryCommand_UsesThreadScopeAndUpdatesAfterFinalReply(t *testing.T) {
@@
 	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "user-1", threadID: "thread-alpha", observedThreadID: "thread-alpha", threadScope: 2}, ParsedCommand{})

-	assertChatSummaryLatestRequest(t, analytics.recentReqs[0], threadID)
+	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], storedCursor, threadID)
 	assertChatSummaryMembersRequest(t, analytics.membersChatID)
 	assertChatSummaryGenerationInput(t, generator)
 	assertChatSummaryReplies(t, replier.messages, "주제별 요약 본문")
 	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: "user-1", ThreadID: "thread-alpha"}, 102)
 }
@@
 func TestHandleChatSummaryCommand_UsesRoomScopeWhenThreadScopeIsOne(t *testing.T) {
@@
 	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "user-1", threadID: "9001", observedThreadID: "9001", threadScope: 1}, ParsedCommand{})

 	firstReq := analytics.recentReqs[0]
-	if firstReq.AfterID != nil || firstReq.BeforeID != nil {
-		t.Fatalf("first request = %#v, want latest page without cursor", firstReq)
+	if firstReq.AfterID == nil || *firstReq.AfterID != storedCursor || firstReq.BeforeID != nil {
+		t.Fatalf("first request = %#v, want after stored cursor %d", firstReq, storedCursor)
 	}

 	if firstReq.ThreadID != nil {
 		t.Fatalf("first request ThreadID = %#v, want nil for threadScope=1 room summary", firstReq.ThreadID)
 	}
@@
-func TestHandleChatSummaryCommand_RequestsSingleLatest1000MessagePageWithStoredCursor(t *testing.T) {
+func TestHandleChatSummaryCommand_RequestsSingleAfterCursor1000MessagePageWithStoredCursor(t *testing.T) {
@@
 	analytics := &stubChatAnalyticsClient{
 		recentResps: []*iris.RecentMessagesResponse{
-			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(101, 1100)},
+			{ChatID: 42, Messages: makeChatSummaryMessagesRange(101, 1100, false)},
 		},
 	}
@@
 	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "user-1"}, ParsedCommand{})

-	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs, []int64{0}, []int{1000})
+	assertChatSummaryPagedAfterRequests(t, analytics.recentReqs, []int64{100}, []int{1000})
 	assertChatSummaryReplies(t, replier.messages, "요약 본문")
@@
 	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: "user-1"}, 1100)
 }

-func TestHandleChatSummaryCommand_ContinuesBeforeCursorWhenStoredCursorAndIrisClampsPageLimit(t *testing.T) {
+func TestHandleChatSummaryCommand_ContinuesAfterCursorWhenStoredCursorAndIrisClampsPageLimit(t *testing.T) {
@@
 	analytics := &stubChatAnalyticsClient{
 		recentResps: []*iris.RecentMessagesResponse{
-			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(801, 1100)},
-			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(501, 800)},
-			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(201, 500)},
-			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(101, 200)},
+			{ChatID: 42, Messages: makeChatSummaryMessagesRange(101, 400, false)},
+			{ChatID: 42, Messages: makeChatSummaryMessagesRange(401, 700, false)},
+			{ChatID: 42, Messages: makeChatSummaryMessagesRange(701, 1000, false)},
+			{ChatID: 42, Messages: makeChatSummaryMessagesRange(1001, 1100, false)},
 		},
 	}
@@
 	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "user-1"}, ParsedCommand{})

-	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs, []int64{0, 801, 501, 201}, []int{1000, 700, 400, 100})
+	assertChatSummaryPagedAfterRequests(t, analytics.recentReqs, []int64{100, 400, 700, 1000}, []int{1000, 700, 400, 100})
 	assertChatSummaryReplies(t, replier.messages, "요약 본문")
@@
 	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: "user-1"}, 1100)
 }

-func TestHandleChatSummaryCommand_IgnoresLegacyChatLogCursorForLatestWindow(t *testing.T) {
+func TestHandleChatSummaryCommand_FallsBackToLatestWindowWhenStoredCursorIsAheadOfLatest(t *testing.T) {
@@
 	analytics := &stubChatAnalyticsClient{
 		recentResps: []*iris.RecentMessagesResponse{
+			{ChatID: 42, Messages: nil},
+			{ChatID: 42, Messages: []iris.RecentMessage{makeChatSummaryMessage(1100)}},
 			{ChatID: 42, Messages: makeChatSummaryMessagesDescending(101, 1100)},
 		},
 	}
@@
 	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "user-1"}, ParsedCommand{})

-	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs, []int64{0}, []int{1000})
+	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], legacyCursor, "")
+	assertChatSummaryLatestRequest(t, analytics.recentReqs[1], "")
+	assertChatSummaryPagedBeforeRequests(t, analytics.recentReqs[2:], []int64{0}, []int{1000})
 	assertChatSummaryReplies(t, replier.messages, "요약 본문")
 	assertChatSummaryCursorUpdate(t, cursorStore.updates, chatSummaryScope{RoomID: "42", UserID: "user-1"}, 1100)
 }
+
+func TestHandleChatSummaryCommand_ReturnsEmptyWhenStoredCursorAlreadyAtLatest(t *testing.T) {
+	t.Parallel()
+
+	storedCursor := int64(1100)
+	analytics := &stubChatAnalyticsClient{
+		recentResps: []*iris.RecentMessagesResponse{
+			{ChatID: 42, Messages: nil},
+			{ChatID: 42, Messages: []iris.RecentMessage{makeChatSummaryMessage(storedCursor)}},
+		},
+	}
+	cursorStore := &stubChatSummaryCursorStore{
+		values: map[chatSummaryScope]int64{
+			{RoomID: "42", UserID: "user-1"}: storedCursor,
+		},
+	}
+	generator := &stubGenerator{reply: "요약 본문"}
+	replier := &stubReplier{}
+	svc := newTestService(t, &stubSessionStore{}, &stubMemoryContextClient{}, &stubPublisher{}, generator, replier, allowGuard{}, nil, Options{
+		ChatAnalytics:          analytics,
+		ChatSummaryCursorStore: cursorStore,
+		GenerationTimeout:      time.Second,
+		CaptureTimeout:         time.Second,
+		LongTermMemoryEnabled:  false,
+	})
+
+	(summaryController{svc}).handleChatSummaryCommand(t.Context(), &messageContext{roomID: "42", userID: "user-1"}, ParsedCommand{})
+
+	assertChatSummaryAfterRequest(t, analytics.recentReqs[0], storedCursor, "")
+	assertChatSummaryLatestRequest(t, analytics.recentReqs[1], "")
+
+	if generator.calls != 0 {
+		t.Fatalf("generator calls = %d, want 0 for empty summary", generator.calls)
+	}
+
+	if len(cursorStore.updates) != 0 {
+		t.Fatalf("cursor updates = %#v, want none", cursorStore.updates)
+	}
+
+	if len(replier.messages) != 2 || replier.messages[0] != "chat_summary_progress" || replier.messages[1] != "chat_summary_empty" {
+		t.Fatalf("messages = %#v, want progress then empty", replier.messages)
+	}
+}
@@
 func assertChatSummaryPagedBeforeRequests(t *testing.T, reqs []iris.QueryRecentMessagesRequest, beforeIDs []int64, limits []int) {
@@
 }

+func assertChatSummaryPagedAfterRequests(t *testing.T, reqs []iris.QueryRecentMessagesRequest, afterIDs []int64, limits []int) {
+	t.Helper()
+
+	if len(reqs) != len(afterIDs) || len(reqs) != len(limits) {
+		t.Fatalf("recent requests = %#v, want %d requests", reqs, len(afterIDs))
+	}
+
+	for i, req := range reqs {
+		if req.ChatID != 42 || req.Limit != limits[i] {
+			t.Fatalf("request %d = %#v, want chat 42 limit %d", i, req, limits[i])
+		}
+
+		if req.AfterID == nil || *req.AfterID != afterIDs[i] {
+			t.Fatalf("request %d AfterID = %#v, want %d", i, req.AfterID, afterIDs[i])
+		}
+
+		if req.BeforeID != nil {
+			t.Fatalf("request %d BeforeID = %#v, want nil", i, req.BeforeID)
+		}
+	}
+}
+
@@
 func assertChatSummaryLatestRequest(t *testing.T, req iris.QueryRecentMessagesRequest, threadID string) {
@@
 }
+
+func assertChatSummaryAfterRequest(t *testing.T, req iris.QueryRecentMessagesRequest, afterID int64, threadID string) {
+	t.Helper()
+
+	if req.ChatID != 42 || req.Limit != 1000 {
+		t.Fatalf("recent request = %#v, want chat 42 limit 1000", req)
+	}
+
+	if req.AfterID == nil || *req.AfterID != afterID || req.BeforeID != nil {
+		t.Fatalf("recent request = %#v, want afterID %d and no beforeID", req, afterID)
+	}
+
+	if threadID == "" && req.ThreadID != nil {
+		t.Fatalf("ThreadID = %#v, want nil", req.ThreadID)
+	}
+
+	if threadID != "" && (req.ThreadID == nil || *req.ThreadID != threadID) {
+		t.Fatalf("ThreadID = %#v, want %s", req.ThreadID, threadID)
+	}
+}

```

---

## 5. 테스트 변경 의도

기존 테스트 중 일부는 현재 잘못된 동작, 즉 “저장 커서가 있어도 최신 1000건을 조회한다”를 기대하고 있습니다. 이 테스트는 코드와 함께 수정되어야 합니다.

수정해야 하는 테스트 의도는 다음과 같습니다.

### 5.1 스레드 스코프 테스트

기존 기대값:

- 저장 커서가 있어도 `AfterID == nil`
- 최신 페이지 요청

수정 후 기대값:

- 저장 커서가 있으면 `AfterID == storedCursor`
- `ThreadID == observedThreadID`
- `BeforeID == nil`

### 5.2 방 전체 스코프 테스트

기존 기대값:

- `threadScope == 1`이면 `ThreadID == nil`
- 저장 커서는 있어도 쓰지 않음

수정 후 기대값:

- `threadScope == 1`이면 `ThreadID == nil`은 그대로 유지
- 단, 저장 커서는 `AfterID`로 사용

### 5.3 저장 커서가 있고 1000건 이하 새 메시지가 있는 경우

수정 후 기대값:

- 첫 요청: `AfterID = storedCursor`
- `BeforeID = nil`
- 성공 후 커서: 마지막 새 메시지 ID

### 5.4 IRIS가 요청 limit보다 적게 반환하는 경우

기존에는 `BeforeID`로 과거 방향을 계속 조회했습니다.

수정 후 저장 커서가 있는 경우에는 `AfterID`로 앞으로 계속 조회해야 합니다.

예시:

```text
storedCursor = 100

1차 요청: afterId=100,  limit=1000 -> 101..400
2차 요청: afterId=400,  limit=700  -> 401..700
3차 요청: afterId=700,  limit=400  -> 701..1000
4차 요청: afterId=1000, limit=100  -> 1001..1100
```

### 5.5 invalid legacy cursor 테스트

기존 테스트명은 `IgnoresLegacyChatLogCursorForLatestWindow`입니다.

수정 후에는 다음 의미로 바꾸는 것이 좋습니다.

```go
TestHandleChatSummaryCommand_FallsBackToLatestWindowWhenStoredCursorIsAheadOfLatest
```

의도:

- 저장 커서가 현재 최신 `SequenceID`보다 큽니다.
- `afterId`로는 아무 메시지도 나오지 않습니다.
- 최신 1건을 조회해보니 `latestID < storedCursor`입니다.
- 저장 커서를 invalid로 보고 최신 1000건 요약으로 fallback합니다.
- 성공 후 정상 커서로 덮어씁니다.

### 5.6 새 메시지가 없는 테스트 추가

새 테스트를 추가하는 것이 좋습니다.

```go
TestHandleChatSummaryCommand_ReturnsEmptyWhenStoredCursorAlreadyAtLatest
```

의도:

- 저장 커서가 최신 메시지 ID와 같습니다.
- `afterId` 요청 결과가 비어 있습니다.
- 최신 1건 확인 결과 `latestID == storedCursor`입니다.
- 이 경우 fallback하지 않습니다.
- generator를 호출하지 않습니다.
- 최종 응답은 `chat_summary_empty`입니다.
- 커서 업데이트도 없습니다.

---

## 6. 선택 패치: 1000건 제한 안내 문구 복원

현재 `loadChatSummaryMessages`는 `hitLimit bool`을 반환하지만, `runChatSummary`에서는 이 값을 사용하지 않습니다.

```go
messages, _, err := s.loadChatSummaryMessages(ctx, meta, roomID, scope)
```

새 커서 기반 동작에서는 이 값의 의미가 커집니다. 새 메시지가 1000건을 넘는 경우, 첫 1000건만 요약하고 커서를 그 지점까지 저장합니다. 다음 `!요약`을 입력하면 이어서 처리할 수 있습니다.

따라서 UX 관점에서는 아래처럼 바꾸는 것을 권장합니다.

```diff
diff --git a/internal/bot/summary_handler.go b/internal/bot/summary_handler.go
--- a/internal/bot/summary_handler.go
+++ b/internal/bot/summary_handler.go
@@
-	messages, _, err := s.loadChatSummaryMessages(ctx, meta, roomID, scope)
+	messages, hitLimit, err := s.loadChatSummaryMessages(ctx, meta, roomID, scope)
@@
-	finalReply := renderChatSummaryReply(len(sourceMessages), summary)
+	finalReply := renderChatSummaryReply(len(sourceMessages), summary)
+	if hitLimit {
+		finalReply += "\n\n※ 최대 1000건까지만 요약했습니다. 이어서 요약하려면 `!요약`을 한 번 더 입력해 주세요."
+	}
```

다만 기존 테스트에는 “1000건 제한 안내 문구를 표시하지 않는다”는 테스트가 있습니다. 따라서 이 선택 패치를 적용하려면 해당 테스트의 의도도 같이 바꿔야 합니다.

이 선택 패치는 기능적 필수는 아닙니다. 하지만 실제 사용자 입장에서는 “왜 1000건까지만 요약되었는지”, “다음에 어떻게 이어서 처리하는지”를 알 수 있으므로 적용을 권장합니다.

---

## 7. 주의할 점

### 7.1 `afterId`와 `beforeId`를 동시에 보내면 안 됩니다

IRIS 라우트는 `afterId`와 `beforeId`가 동시에 들어오면 400 에러를 반환합니다. 따라서 `buildChatSummaryRecentMessagesRequest`에서는 반드시 mode 기반으로 하나만 넣어야 합니다.

### 7.2 저장 커서가 있다고 항상 신뢰하면 안 됩니다

커서가 현재 최신 메시지 ID보다 클 수 있습니다. 이 경우 새 메시지가 없다고 판단하면 사용자는 영원히 요약을 못 할 수 있습니다. 그래서 invalid cursor fallback이 필요합니다.

### 7.3 저장 커서가 최신 ID와 같은 경우에는 fallback하면 안 됩니다

이 경우는 정상적으로 “새 메시지가 없음”입니다. fallback하면 이미 요약한 최신 메시지를 다시 요약하게 됩니다.

### 7.4 `collector.add`는 useful message만 저장합니다

`!요약`, `채팅 요약 중...`, 이전 요약 결과는 제외됩니다. 하지만 페이지 커서 전진은 raw response 기준으로 해야 합니다. 그래야 제외 메시지만 있는 페이지에서도 다음 페이지로 넘어갈 수 있습니다.

현재 제안 코드의 `advance(resp.Messages)`는 이 원칙을 유지합니다.

---

## 8. 검증 체크리스트

수정 후 아래를 확인하면 됩니다.

```bash
go test ./internal/bot -run 'ChatSummary'
go test ./internal/bot/...
go test ./...
```

주요 확인 항목:

- 저장 커서가 없으면 기존처럼 최신 페이지를 조회하는가
- 저장 커서가 있으면 첫 요청에 `AfterID`가 들어가는가
- 스레드 요약에서는 `ThreadID`도 같이 들어가는가
- 방 전체 요약에서는 `ThreadID`가 빠지는가
- 새 메시지가 없으면 generator가 호출되지 않는가
- invalid legacy cursor는 최신-window fallback으로 복구되는가
- 요약 성공 후에만 커서가 갱신되는가
- generation 실패 시 커서가 갱신되지 않는 기존 보장이 유지되는가
- `AfterID`와 `BeforeID`가 동시에 세팅되지 않는가

---

## 9. 예상 사용자 체감 변화

수정 전:

```text
!요약
-> 최신 1000건 요약

잠시 후 다시 !요약
-> 같은 최신 대화가 다시 요약될 수 있음
```

수정 후:

```text
!요약
-> 아직 요약하지 않은 새 메시지만 요약

새 메시지가 없을 때 !요약
-> 요약할 새 채팅이 없습니다.
```

새 메시지가 1000건을 초과한 경우:

```text
!요약
-> 커서 이후 오래된 새 메시지부터 1000건 요약
-> 커서가 1000번째 새 메시지까지 이동

다시 !요약
-> 1001번째 새 메시지부터 이어서 요약
```

---

## 10. PR 작성 시 권장 설명

PR 본문에는 아래처럼 쓰면 됩니다.

```md
## 변경 사항

- `!요약` 로더가 저장된 `chat_summary_cursors.last_message_id`를 읽어 `afterId`로 IRIS에 전달하도록 수정
- 저장 커서가 있는 경우 `afterId` 기반 forward pagination 적용
- 저장 커서가 없는 경우 기존 latest-window + `beforeId` pagination 유지
- 저장 커서가 현재 최신 메시지보다 큰 invalid cursor인 경우 latest-window fallback으로 복구
- 커서 기반 동작에 맞춰 summary handler 테스트 수정 및 새 메시지 없음 테스트 추가

## 배경

기존 구현은 요약 성공 후 커서를 저장했지만, 다음 요약 조회 시 저장 커서를 사용하지 않았습니다.
그 결과 `!요약`을 반복 실행하면 이미 요약한 최신 대화가 다시 요약될 수 있었습니다.

## 검증

- `go test ./internal/bot -run 'ChatSummary'`
- `go test ./...`
```

---

## 11. 결론

핵심 수정은 `summary_loader.go`에 있습니다.

단순히 `AfterID` 필드를 추가하는 것이 아니라, 페이지네이션 방향을 명확히 분리해야 합니다.

- 커서 없음: latest → before
- 커서 있음: after → after
- 커서 invalid: latest fallback → before

이렇게 정리하면 기존 첫 실행 동작은 유지하면서, 저장 커서가 있는 이후 실행부터는 “새 채팅만 이어서 요약”하는 동작으로 바뀝니다.
