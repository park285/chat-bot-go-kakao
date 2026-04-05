package session

import (
	"context"
	"errors"
	"fmt"
	"strings"
	"time"
	"unicode/utf8"

	"github.com/google/uuid"
	"github.com/valkey-io/valkey-go"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

var errCompressorUnavailable = errors.New("session compressor unavailable")

type CompletionRequest = cliproxy.CompletionRequest

// CompressionGenerator는 압축용 LLM 호출 인터페이스이다.
type CompressionGenerator interface {
	Complete(ctx context.Context, req cliproxy.CompletionRequest) (string, error)
}

// Compressor는 세션 턴을 요약으로 압축한다.
type Compressor struct {
	valkeyClient      valkey.Client
	generator         CompressionGenerator
	compressThreshold int // pair(Q/A 쌍) 단위
	recentTurns       int // pair(Q/A 쌍) 단위 — 유지할 최근 쌍 수
	compressTimeout   time.Duration
}

// NewCompressor는 세션 압축기를 생성한다.
// threshold와 recentTurns는 pair(Q/A 쌍) 단위이다.
func NewCompressor(valkeyClient valkey.Client, gen CompressionGenerator, threshold, recentTurns int, timeout time.Duration) *Compressor {
	return &Compressor{
		valkeyClient:      valkeyClient,
		generator:         gen,
		compressThreshold: threshold,
		recentTurns:       recentTurns,
		compressTimeout:   timeout,
	}
}

// NeedsCompression은 턴 수가 압축 임계치를 초과하는지 판단한다.
func (c *Compressor) NeedsCompression(turnCount int) bool {
	if c == nil {
		return false
	}

	return turnCount > c.compressThreshold*2
}

// MaybeCompress는 임계치를 초과한 세션을 요약으로 압축한다.
// roomID, threadID, userID는 세션 식별에 사용되며 store의 키 형식과 일치해야 한다.
func (c *Compressor) MaybeCompress(ctx context.Context, roomID, threadID, userID string, turns []Turn) (Session, bool, error) {
	scope := compressScope(roomID, threadID, userID)
	recentCount := c.recentTurns * 2 // pair → turn 변환

	if len(turns) <= c.compressThreshold*2 {
		return Session{Turns: turns}, false, nil
	}

	client, err := c.clientOrError()
	if err != nil {
		return Session{}, false, fmt.Errorf("compress session client: %w", err)
	}

	if c.generator == nil {
		return Session{}, false, fmt.Errorf("compress session generator: %w", errCompressorUnavailable)
	}

	// 1. 캐시된 요약이 있으면 즉시 반환한다.
	if cached, ok, cacheErr := c.loadCachedSummary(ctx, client, scope); cacheErr != nil {
		return Session{}, false, cacheErr
	} else if ok {
		return Session{Summary: cached, Turns: recentSessionTurns(turns, recentCount)}, true, nil
	}

	// 2. 압축 lock 획득 — 실패하면 전체 turns fallback
	lockToken, locked, lockErr := c.acquireCompressionLock(ctx, client, scope)
	if lockErr != nil {
		return Session{}, false, lockErr
	}

	if !locked {
		return Session{Turns: turns}, false, nil
	}

	// lock 해제: token 기반 compare-and-delete로 남의 lock을 지우지 않는다.
	defer c.releaseCompressionLock(client, scope, lockToken)

	// 3. revision snapshot (CAS 시작점)
	startRevision, err := c.loadRevision(ctx, client, scope)
	if err != nil {
		return Session{}, false, err
	}

	// 4. LLM 호출로 요약 생성
	olderTurns := compressedSourceTurns(turns, recentCount)
	req := buildCompressionPrompt(olderTurns)

	compressCtx, cancel := context.WithTimeout(ctx, c.compressTimeout)
	defer cancel()

	summary, err := c.generator.Complete(compressCtx, req)
	if err != nil {
		return Session{Turns: turns}, false, nil
	}

	// 5. 요약 유효성 검사 (20자 미만 → 불량)
	if !validateSummary(summary) {
		return Session{Turns: turns}, false, nil
	}

	// 6. revision CAS — 압축 중 세션이 변경되었으면 결과 폐기
	currentRevision, err := c.loadRevision(ctx, client, scope)
	if err != nil {
		return Session{}, false, err
	}

	if startRevision != currentRevision {
		return Session{Turns: turns}, false, nil
	}

	// 7. 요약 캐시 저장
	if storeErr := c.storeSummary(ctx, client, scope, roomID, threadID, userID, summary); storeErr != nil {
		return Session{}, false, storeErr
	}

	return Session{Summary: summary, Turns: recentSessionTurns(turns, recentCount)}, true, nil
}

func (c *Compressor) clientOrError() (valkey.Client, error) {
	if c == nil || c.valkeyClient == nil {
		return nil, errCompressorUnavailable
	}

	return c.valkeyClient, nil
}

func (c *Compressor) loadCachedSummary(ctx context.Context, client valkey.Client, scope string) (string, bool, error) {
	resp := client.Do(ctx, client.B().Get().Key(summaryCacheKey(scope)).Build())
	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("get session summary cache: %w", err)
	}

	summary, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("decode session summary cache: %w", err)
	}

	return summary, true, nil
}

// acquireCompressionLock은 압축 lock을 획득하고 해제용 token을 반환한다.
func (c *Compressor) acquireCompressionLock(ctx context.Context, client valkey.Client, scope string) (string, bool, error) {
	token := uuid.NewString()
	resp := client.Do(ctx, client.B().Set().Key(compressionLockKey(scope)).Value(token).Nx().ExSeconds(30).Build())

	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return "", false, nil
		}

		return "", false, fmt.Errorf("acquire session compression lock: %w", err)
	}

	return token, true, nil
}

// luaCompareAndDelete는 token이 일치할 때만 lock을 삭제하는 Lua 스크립트이다.
var luaCompareAndDelete = valkey.NewLuaScript(`
if redis.call('GET', KEYS[1]) == ARGV[1] then
    return redis.call('DEL', KEYS[1])
end
return 0
`)

// releaseCompressionLock은 token 기반 compare-and-delete로 lock을 안전하게 해제한다.
func (c *Compressor) releaseCompressionLock(client valkey.Client, scope, token string) {
	_ = luaCompareAndDelete.Exec(context.Background(), client, []string{compressionLockKey(scope)}, []string{token}).Error()
}

func (c *Compressor) loadRevision(ctx context.Context, client valkey.Client, scope string) (string, error) {
	resp := client.Do(ctx, client.B().Get().Key(revisionKey(scope)).Build())
	if err := resp.Error(); err != nil {
		if valkey.IsValkeyNil(err) {
			return "", nil
		}

		return "", fmt.Errorf("get session revision: %w", err)
	}

	revision, err := resp.ToString()
	if err != nil {
		if valkey.IsValkeyNil(err) {
			return "", nil
		}

		return "", fmt.Errorf("decode session revision: %w", err)
	}

	return revision, nil
}

func (c *Compressor) storeSummary(ctx context.Context, client valkey.Client, scope, roomID, threadID, userID, summary string) error {
	ttl, err := c.sessionTTL(ctx, client, roomID, threadID, userID)
	if err != nil {
		return err
	}

	builder := client.B().Set().Key(summaryCacheKey(scope)).Value(summary)
	if ttl > 0 {
		if err := client.Do(ctx, builder.Px(ttl).Build()).Error(); err != nil {
			return fmt.Errorf("set session summary cache: %w", err)
		}

		return nil
	}

	if err := client.Do(ctx, builder.Build()).Error(); err != nil {
		return fmt.Errorf("set session summary cache: %w", err)
	}

	return nil
}

// sessionTTL은 실제 세션 데이터 키의 TTL을 조회한다.
// 세션 키 형식이 store.go의 sessionKey()와 동일하도록 sessionKey를 재사용한다.
func (c *Compressor) sessionTTL(ctx context.Context, client valkey.Client, roomID, threadID, userID string) (time.Duration, error) {
	resp := client.Do(ctx, client.B().Pttl().Key(sessionKey(roomID, threadID, userID)).Build())
	if err := resp.Error(); err != nil {
		return 0, fmt.Errorf("get session ttl: %w", err)
	}

	ms, err := resp.AsInt64()
	if err != nil {
		return 0, fmt.Errorf("decode session ttl: %w", err)
	}

	if ms <= 0 {
		return 0, nil
	}

	return time.Duration(ms) * time.Millisecond, nil
}

// compressScope는 압축 관련 키에 사용할 scope 문자열을 생성한다.
// sessionKey()의 prefix를 제외한 scope 부분과 동일하게 생성한다.
func compressScope(roomID, threadID, userID string) string {
	parts := []string{strings.TrimSpace(roomID)}
	if trimmed := strings.TrimSpace(threadID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	if trimmed := strings.TrimSpace(userID); trimmed != "" {
		parts = append(parts, trimmed)
	}

	return strings.Join(parts, ":")
}

func summaryCacheKey(scope string) string {
	return "chatbot:session-summary:{" + scope + "}"
}

func compressionLockKey(scope string) string {
	return "chatbot:session-compressing:{" + scope + "}"
}

func revisionKey(scope string) string {
	return "chatbot:session-rev:{" + scope + "}"
}

func buildCompressionPrompt(olderTurns []Turn) cliproxy.CompletionRequest {
	messages := make([]cliproxy.Message, 0, len(olderTurns)+1)
	messages = append(messages, cliproxy.Message{
		Role: "system",
		Content: strings.TrimSpace(`다음은 사용자와 AI 어시스턴트 사이의 대화 기록입니다.
이 대화의 핵심 맥락을 500자 이내로 요약해주세요.

포함할 내용:
- 주요 주제와 사용자의 의도
- 논의된 결정사항과 합의점
- 아직 미해결인 질문이나 과제
- 사용자가 언급한 중요한 수치, 이름, 기술 용어

요약만 출력하세요. 다른 설명은 불필요합니다.`),
	})

	for _, turn := range olderTurns {
		messages = append(messages, cliproxy.Message{
			Role:    turn.Role,
			Content: turn.Content,
		})
	}

	return cliproxy.CompletionRequest{Messages: messages}
}

func validateSummary(summary string) bool {
	return utf8.RuneCountInString(strings.TrimSpace(summary)) >= 20
}

// recentSessionTurns는 최근 N개 turn을 반환한다. N은 이미 turn 단위(pair×2)로 변환된 값이다.
func recentSessionTurns(turns []Turn, count int) []Turn {
	if count <= 0 || count >= len(turns) {
		return turns
	}

	return turns[len(turns)-count:]
}

// compressedSourceTurns는 압축 대상 turn(최근 N개 제외)을 반환한다.
func compressedSourceTurns(turns []Turn, count int) []Turn {
	if count <= 0 || count >= len(turns) {
		return turns
	}

	return turns[:len(turns)-count]
}
