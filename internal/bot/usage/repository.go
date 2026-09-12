package usage

import (
	"context"
	"errors"
	"fmt"
	"math"
	"strings"
	"sync"
	"time"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"
	"github.com/park285/shared-go/v2/pkg/db/pgxdb"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
)

const MaxPruneBatch = 1000

var (
	ErrSessionDeletionInProgress = errors.New("managed session deletion is in progress")
	ErrSessionDeleted            = errors.New("managed session has been deleted")
)

type DailyUsage struct {
	UsedDate time.Time
	Tokens   int64
}

type Reservation struct {
	Tokens    int64
	Delivered bool
}

// StagedReplyKind는 outbox payload의 durable side-effect 종류다.
// Zero value는 기존 answer writer와 migration default에 대응한다.
type StagedReplyKind uint8

const (
	StagedReplyAnswer StagedReplyKind = iota
	StagedReplyNotice
)

const (
	stagedReplyKindAnswer = "answer"
	stagedReplyKindNotice = "notice"
)

func (k StagedReplyKind) databaseValue() (string, error) {
	switch k {
	case StagedReplyAnswer:
		return stagedReplyKindAnswer, nil
	case StagedReplyNotice:
		return stagedReplyKindNotice, nil
	default:
		return "", fmt.Errorf("unknown staged reply kind: %d", k)
	}
}

func parseStagedReplyKind(value string) (StagedReplyKind, error) {
	switch strings.TrimSpace(value) {
	case stagedReplyKindAnswer:
		return StagedReplyAnswer, nil
	case stagedReplyKindNotice:
		return StagedReplyNotice, nil
	default:
		return StagedReplyAnswer, fmt.Errorf("unknown persisted staged reply kind: %q", value)
	}
}

type StagedReply struct {
	CanonicalMessageID string
	UserID             string
	RoomID             string
	ThreadID           string
	ThreadScope        int
	ClientRequestID    string
	ActiveSessionID    string
	SessionThreadID    string
	Kind               StagedReplyKind
	ReplyText          string
	StorageText        string
	Artifact           *artifact.Prepared
	InputTokens        int
	OutputTokens       int
	TotalTokens        int
	CachedInput        int
	ReasoningOutput    int
	Model              string
	Delivered          bool
	Blocked            bool
	Finalized          bool
	Canceled           bool
	Persisted          bool
}

type database interface {
	Begin(ctx context.Context) (pgx.Tx, error)
	Exec(ctx context.Context, sql string, arguments ...any) (pgconn.CommandTag, error)
	QueryRow(ctx context.Context, sql string, args ...any) pgx.Row
}

type Repository struct {
	db  database
	now func() time.Time

	pruneMu     sync.Mutex
	pruneCursor int
}

func NewRepository(db *pgxpool.Pool) *Repository {
	var repositoryDB database

	if db != nil {
		repositoryDB = db
	}

	return &Repository{db: repositoryDB, now: time.Now}
}

func CanonicalTokens(total, input, output int64) (int64, error) {
	if total < 0 || input < 0 || output < 0 {
		return 0, errors.New("token counts must not be negative")
	}

	if total > 0 {
		return total, nil
	}

	if input > math.MaxInt64-output {
		return 0, errors.New("token count overflow")
	}

	return input + output, nil
}

func (r *Repository) Record(ctx context.Context, canonicalMessageID, userID string, tokens int64) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	userID = strings.TrimSpace(userID)

	if canonicalMessageID == "" {
		return errors.New("canonical message id is required")
	}

	if userID == "" {
		return errors.New("user id is required")
	}

	if tokens <= 0 {
		return errors.New("tokens must be positive")
	}

	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}

	if _, err := r.db.Exec(ctx, queryRecord, canonicalMessageID, userID, kstDate(r.clock()), tokens); err != nil {
		return fmt.Errorf("record AI usage: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // 입력 검증과 단일 SQL 결과를 순서대로 반환한다.
func (r *Repository) Reserve(ctx context.Context, canonicalMessageID, userID string, tokens int64) (Reservation, error) {
	canonicalMessageID, userID = strings.TrimSpace(canonicalMessageID), strings.TrimSpace(userID)
	if canonicalMessageID == "" || userID == "" || tokens <= 0 {
		return Reservation{}, errors.New("canonical identity, user id, and positive tokens are required")
	}
	if r == nil || r.db == nil {
		return Reservation{}, errors.New("usage repository unavailable")
	}
	var reserved int64
	var delivered bool
	if err := r.db.QueryRow(ctx, queryReserve, canonicalMessageID, userID, kstDate(r.clock()), tokens).Scan(&reserved, &delivered); err != nil {
		return Reservation{}, fmt.Errorf("reserve AI usage: %w", err)
	}

	return Reservation{Tokens: reserved, Delivered: delivered}, nil
}

//nolint:wsl_v5 // 입력 검증 뒤 단일 ledger 갱신을 수행한다.
func (r *Repository) Finalize(ctx context.Context, canonicalMessageID string, tokens int64, preserve bool) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || tokens < 0 {
		return errors.New("canonical identity and nonnegative tokens are required")
	}
	if r == nil || r.db == nil {
		return errors.New("usage repository unavailable")
	}
	if tokens == 0 {
		return nil
	}
	result, err := r.db.Exec(ctx, queryFinalize, canonicalMessageID, tokens, preserve)
	if err != nil {
		return fmt.Errorf("finalize AI usage: %w", err)
	}
	if result.RowsAffected() != 1 {
		return errors.New("finalize AI usage: reservation is missing")
	}

	return nil
}

//nolint:wsl_v5 // exact payload와 ledger를 한 transaction에서 단계별로 처리한다.
func (r *Repository) StageReply(ctx context.Context, staged StagedReply) (_ StagedReply, err error) {
	staged.CanonicalMessageID = strings.TrimSpace(staged.CanonicalMessageID)
	staged.UserID = strings.TrimSpace(staged.UserID)
	staged.RoomID = strings.TrimSpace(staged.RoomID)
	staged.ThreadID = strings.TrimSpace(staged.ThreadID)
	staged.ClientRequestID = strings.TrimSpace(staged.ClientRequestID)
	staged.ActiveSessionID = strings.TrimSpace(staged.ActiveSessionID)
	staged.SessionThreadID = strings.TrimSpace(staged.SessionThreadID)
	staged.Model = strings.TrimSpace(staged.Model)
	if err = validateStagedReply(staged); err != nil {
		return StagedReply{}, fmt.Errorf("validate staged question reply: %w", err)
	}
	if r == nil || r.db == nil {
		return StagedReply{}, errors.New("usage repository unavailable")
	}

	tx, err := r.db.Begin(ctx)
	if err != nil {
		return StagedReply{}, fmt.Errorf("begin question reply stage: %w", err)
	}
	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	if err = guardSessionReplyStage(ctx, tx, staged.ActiveSessionID); err != nil {
		return StagedReply{}, fmt.Errorf("guard staged question reply session: %w", err)
	}

	replyKind, err := staged.Kind.databaseValue()
	if err != nil {
		return StagedReply{}, fmt.Errorf("encode staged question reply kind: %w", err)
	}

	artifactFormat, artifactFileName, artifactContentType, artifactContent := stagedArtifactFields(staged.Artifact)
	if _, err = tx.Exec(ctx, queryStageReply,
		staged.CanonicalMessageID, staged.UserID, staged.RoomID, staged.ThreadID, staged.ThreadScope, staged.ClientRequestID, staged.ReplyText, staged.StorageText,
		artifactFormat, artifactFileName, artifactContentType, artifactContent,
		staged.InputTokens, staged.OutputTokens, staged.TotalTokens, staged.CachedInput,
		staged.ReasoningOutput, staged.Model, staged.ActiveSessionID, staged.SessionThreadID, replyKind,
	); err != nil {
		return StagedReply{}, fmt.Errorf("stage question reply: %w", err)
	}

	result, err := scanStagedReply(tx.QueryRow(ctx, queryLoadReply, staged.CanonicalMessageID))
	if err != nil {
		return StagedReply{}, fmt.Errorf("read staged question reply: %w", err)
	}
	tokens, err := CanonicalTokens(int64(result.TotalTokens), int64(result.InputTokens), int64(result.OutputTokens))
	if err != nil {
		return StagedReply{}, fmt.Errorf("canonicalize staged usage: %w", err)
	}
	if tokens > 0 && !result.Blocked && !result.Finalized && !result.Canceled {
		if _, err = tx.Exec(ctx, queryReserve, result.CanonicalMessageID, result.UserID, kstDate(r.clock()), tokens); err != nil {
			return StagedReply{}, fmt.Errorf("reserve staged AI usage: %w", err)
		}
	}
	if err = tx.Commit(ctx); err != nil {
		return StagedReply{}, fmt.Errorf("commit question reply stage: %w", err)
	}
	result.Persisted = true

	return result, nil
}

//nolint:wsl_v5 // not-found와 저장소 오류를 구분한다.
func (r *Repository) LoadReply(ctx context.Context, canonicalMessageID string) (StagedReply, bool, error) {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" {
		return StagedReply{}, false, nil
	}
	if r == nil || r.db == nil {
		return StagedReply{}, false, errors.New("usage repository unavailable")
	}
	staged, err := scanStagedReply(r.db.QueryRow(ctx, queryLoadReply, canonicalMessageID))
	if errors.Is(err, pgx.ErrNoRows) {
		return StagedReply{}, false, nil
	}
	if err != nil {
		return StagedReply{}, false, fmt.Errorf("load question reply: %w", err)
	}
	staged.Persisted = true

	return staged, true, nil
}

//nolint:wsl_v5 // outbox와 ledger를 동일 transaction에서 확정한다.
func (r *Repository) MarkReplyDelivered(ctx context.Context, canonicalMessageID string) (err error) {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || r == nil || r.db == nil {
		return errors.New("canonical identity and repository are required")
	}
	tx, err := r.db.Begin(ctx)
	if err != nil {
		return fmt.Errorf("begin question reply delivery: %w", err)
	}
	defer pgxdb.RollbackDeferred(ctx, tx, &err)

	var totalTokens, inputTokens, outputTokens int64
	if err = tx.QueryRow(ctx, queryMarkReplyDelivered, canonicalMessageID).Scan(&totalTokens, &inputTokens, &outputTokens); errors.Is(err, pgx.ErrNoRows) {
		return errors.New("mark question reply delivered: staged reply is missing or blocked")
	} else if err != nil {
		return fmt.Errorf("mark question reply delivered: %w", err)
	}
	tokens, err := CanonicalTokens(totalTokens, inputTokens, outputTokens)
	if err != nil {
		return fmt.Errorf("canonicalize delivered question reply usage: %w", err)
	}
	if tokens == 0 {
		if err = tx.Commit(ctx); err != nil {
			return fmt.Errorf("commit zero-usage question reply delivery: %w", err)
		}

		return nil
	}
	usageResult, err := tx.Exec(ctx, queryFinalizeStagedUsage, canonicalMessageID)
	if err != nil {
		return fmt.Errorf("finalize staged AI usage: %w", err)
	}
	if usageResult.RowsAffected() != 1 {
		return errors.New("finalize staged AI usage: reservation is missing")
	}
	if err = tx.Commit(ctx); err != nil {
		return fmt.Errorf("commit question reply delivery: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // conflict 상태만 저장하며 원문 오류는 저장하지 않는다.
func (r *Repository) BlockReply(ctx context.Context, canonicalMessageID string) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || r == nil || r.db == nil {
		return errors.New("canonical identity and repository are required")
	}
	result, err := r.db.Exec(ctx, queryBlockReply, canonicalMessageID)
	if err != nil {
		return fmt.Errorf("block conflicting question reply: %w", err)
	}
	if result.RowsAffected() != 1 {
		return errors.New("block conflicting question reply: staged reply is missing or terminal")
	}

	return nil
}

type rowScanner interface{ Scan(...any) error }

//nolint:wsl_v5 // SQL column order와 struct mapping을 한곳에 둔다.
func scanStagedReply(row rowScanner) (StagedReply, error) {
	var staged StagedReply
	var artifactFormat, artifactFileName, artifactContentType string
	var artifactContent []byte
	var replyKind, state string
	if err := row.Scan(&staged.CanonicalMessageID, &staged.UserID, &staged.RoomID, &staged.ThreadID, &staged.ThreadScope, &staged.ClientRequestID, &staged.ReplyText, &staged.StorageText,
		&artifactFormat, &artifactFileName, &artifactContentType, &artifactContent,
		&staged.InputTokens, &staged.OutputTokens, &staged.TotalTokens, &staged.CachedInput,
		&staged.ReasoningOutput, &staged.Model, &staged.ActiveSessionID, &staged.SessionThreadID,
		&replyKind, &state); err != nil {
		return StagedReply{}, fmt.Errorf("load staged question reply: %w", err)
	}
	parsedKind, err := parseStagedReplyKind(replyKind)
	if err != nil {
		return StagedReply{}, fmt.Errorf("load staged question reply kind: %w", err)
	}
	staged.Kind = parsedKind
	if artifactFormat != "" {
		prepared, err := artifact.Restore(artifact.Format(artifactFormat), artifactFileName, artifactContentType, artifactContent)
		if err != nil {
			return StagedReply{}, fmt.Errorf("restore staged question artifact: %w", err)
		}

		staged.Artifact = prepared
	}
	staged.Delivered = state == "delivered"
	staged.Blocked = state == "blocked"
	staged.Finalized = state == "finalized"
	staged.Canceled = state == "canceled"

	return staged, nil
}

//nolint:wsl_v5 // DB constraint 이전에 값 불변식을 확인한다.
func validateStagedReply(staged StagedReply) error {
	if staged.CanonicalMessageID == "" || staged.UserID == "" || staged.RoomID == "" || staged.ClientRequestID == "" || strings.TrimSpace(staged.ReplyText) == "" {
		return errors.New("canonical identity, user id, reply target, request id, and reply text are required")
	}
	if staged.ThreadScope < 0 {
		return errors.New("thread scope must not be negative")
	}
	if staged.InputTokens < 0 || staged.OutputTokens < 0 || staged.TotalTokens < 0 || staged.CachedInput < 0 || staged.ReasoningOutput < 0 {
		return errors.New("staged token counts must not be negative")
	}
	if _, err := staged.Kind.databaseValue(); err != nil {
		return err
	}
	if err := validateNoticeEffects(staged); err != nil {
		return err
	}
	if staged.Artifact != nil {
		if _, err := artifact.Restore(staged.Artifact.Format, staged.Artifact.FileName, staged.Artifact.ContentType, staged.Artifact.Content); err != nil {
			return fmt.Errorf("validate staged artifact: %w", err)
		}
	}

	return nil
}

func validateNoticeEffects(staged StagedReply) error {
	if staged.Kind != StagedReplyNotice {
		return nil
	}

	if strings.TrimSpace(staged.StorageText) != "" || staged.Artifact != nil || staged.InputTokens != 0 || staged.OutputTokens != 0 ||
		staged.TotalTokens != 0 || staged.CachedInput != 0 || staged.ReasoningOutput != 0 || staged.Model != "" ||
		staged.ActiveSessionID != "" || staged.SessionThreadID != "" {
		return errors.New("staged notice must not contain session, artifact, model, or usage effects")
	}

	return nil
}

func stagedArtifactFields(prepared *artifact.Prepared) (string, string, string, []byte) {
	if prepared == nil {
		return "", "", "", []byte{}
	}

	return string(prepared.Format), prepared.FileName, prepared.ContentType, prepared.Content
}

func (r *Repository) Get(ctx context.Context, userID string) (DailyUsage, error) {
	userID = strings.TrimSpace(userID)
	if userID == "" {
		return DailyUsage{}, errors.New("user id is required")
	}

	if r == nil || r.db == nil {
		return DailyUsage{}, errors.New("usage repository unavailable")
	}

	date := kstDate(r.clock())

	var tokens int64

	if err := r.db.QueryRow(ctx, queryGet, userID, date).Scan(&tokens); err != nil {
		return DailyUsage{}, fmt.Errorf("get daily AI usage: %w", err)
	}

	return DailyUsage{UsedDate: date, Tokens: tokens}, nil
}

func (r *Repository) clock() time.Time {
	if r.now == nil {
		return time.Now()
	}

	return r.now()
}

func kstDate(now time.Time) time.Time {
	year, month, day := now.In(bottypes.KSTZone).Date()

	return time.Date(year, month, day, 0, 0, 0, 0, bottypes.KSTZone)
}
