package usage

import (
	"context"
	"database/sql"
	"errors"
	"fmt"
	"math"
	"strings"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/artifact"
	bottypes "github.com/kapu/chat-bot-go-kakao/internal/bot/types"
	"github.com/kapu/chat-bot-go-kakao/internal/session"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
)

var (
	ErrSessionDeletionInProgress = errors.New("managed session deletion is in progress")
	ErrSessionDeleted            = errors.New("managed session has been deleted")
)

type DailyUsage struct {
	UsedDate time.Time
	Tokens   int64
}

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
	RichText           bool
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
}

type Repository struct {
	db  *statedb.DB
	now func() time.Time
}

func NewRepository(db *statedb.DB) *Repository {
	return &Repository{db: db, now: time.Now}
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

//nolint:wsl_v5 // exact payload와 ledger를 한 transaction에서 단계별로 처리한다.
func (r *Repository) StageReply(ctx context.Context, staged StagedReply) (StagedReply, error) {
	staged.CanonicalMessageID = strings.TrimSpace(staged.CanonicalMessageID)
	staged.UserID = strings.TrimSpace(staged.UserID)
	staged.RoomID = strings.TrimSpace(staged.RoomID)
	staged.ThreadID = strings.TrimSpace(staged.ThreadID)
	staged.ClientRequestID = strings.TrimSpace(staged.ClientRequestID)
	staged.ActiveSessionID = strings.TrimSpace(staged.ActiveSessionID)
	staged.SessionThreadID = strings.TrimSpace(staged.SessionThreadID)
	staged.Model = strings.TrimSpace(staged.Model)
	if err := validateStagedReply(staged); err != nil {
		return StagedReply{}, fmt.Errorf("validate staged question reply: %w", err)
	}
	if r == nil || r.db == nil {
		return StagedReply{}, errors.New("usage repository unavailable")
	}
	replyKind, err := staged.Kind.databaseValue()
	if err != nil {
		return StagedReply{}, fmt.Errorf("encode staged question reply kind: %w", err)
	}

	var result StagedReply

	err = statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		stored, stageErr := r.stageReply(ctx, tx, staged, replyKind)

		result = stored

		return stageErr
	})
	if err != nil {
		return StagedReply{}, fmt.Errorf("commit question reply stage: %w", err)
	}

	return result, nil
}

//nolint:wsl_v5 // exact payload와 ledger를 한 transaction에서 단계별로 처리한다.
func (r *Repository) stageReply(ctx context.Context, tx *statedb.Tx, staged StagedReply, replyKind string) (StagedReply, error) {
	if err := guardSessionReplyStage(ctx, tx, staged.ActiveSessionID); err != nil {
		return StagedReply{}, fmt.Errorf("guard staged question reply session: %w", err)
	}
	artifactFormat, artifactFileName, artifactContentType, artifactContent := stagedArtifactFields(staged.Artifact)
	inserted, err := execCount(ctx, tx, stageReplySQL,
		staged.CanonicalMessageID, staged.UserID, staged.RoomID, staged.ThreadID, staged.ThreadScope, staged.ClientRequestID, staged.ReplyText, staged.StorageText,
		artifactFormat, artifactFileName, artifactContentType, artifactContent,
		staged.InputTokens, staged.OutputTokens, staged.TotalTokens, staged.CachedInput,
		staged.ReasoningOutput, staged.Model, staged.ActiveSessionID, staged.SessionThreadID, replyKind, staged.RichText, tx.NowMS(),
	)
	if err != nil {
		return StagedReply{}, fmt.Errorf("stage question reply: %w", err)
	}
	result, err := scanStagedReply(tx.QueryRowContext(ctx, loadReplySQL, staged.CanonicalMessageID))
	if err != nil {
		return StagedReply{}, fmt.Errorf("read staged question reply: %w", err)
	}
	if inserted == 1 && strings.TrimSpace(result.ActiveSessionID) != "" && strings.TrimSpace(result.ThreadID) != "" {
		if err = session.BindReplyThread(ctx, tx, session.ThreadBinding{
			RoomID: result.RoomID, UserID: result.UserID, ThreadID: result.ThreadID, SessionID: result.ActiveSessionID,
		}); err != nil {
			return StagedReply{}, fmt.Errorf("bind staged question reply thread: %w", err)
		}
	}
	tokens, err := CanonicalTokens(int64(result.TotalTokens), int64(result.InputTokens), int64(result.OutputTokens))
	if err != nil {
		return StagedReply{}, fmt.Errorf("canonicalize staged usage: %w", err)
	}
	if tokens > 0 && !result.Blocked && !result.Finalized && !result.Canceled {
		if _, err = tx.ExecContext(ctx, reserveSQL, result.CanonicalMessageID, result.UserID, usageDate(r.clock()), tokens, tx.NowMS()); err != nil {
			return StagedReply{}, fmt.Errorf("reserve staged AI usage: %w", err)
		}
	}

	return result, nil
}

func usageDate(now time.Time) string {
	return bottypes.KSTDate(now).Format(time.DateOnly)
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
	staged, err := scanStagedReply(r.db.Reader().QueryRowContext(ctx, loadReplySQL, canonicalMessageID))
	if errors.Is(err, sql.ErrNoRows) {
		return StagedReply{}, false, nil
	}
	if err != nil {
		return StagedReply{}, false, fmt.Errorf("load question reply: %w", err)
	}

	return staged, true, nil
}

func (r *Repository) MarkReplyDelivered(ctx context.Context, canonicalMessageID string) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || r == nil || r.db == nil {
		return errors.New("canonical identity and repository are required")
	}

	if err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error { return markReplyDelivered(ctx, tx, canonicalMessageID) }); err != nil {
		return fmt.Errorf("commit question reply delivery: %w", err)
	}

	return nil
}

//nolint:wsl_v5 // outbox와 ledger를 동일 transaction에서 확정한다.
func markReplyDelivered(ctx context.Context, tx *statedb.Tx, canonicalMessageID string) error {
	var totalTokens, inputTokens, outputTokens int64
	if err := tx.QueryRowContext(ctx, markReplyDeliveredSQL, canonicalMessageID, tx.NowMS()).Scan(&totalTokens, &inputTokens, &outputTokens); errors.Is(err, sql.ErrNoRows) {
		return errors.New("mark question reply delivered: staged reply is missing or blocked")
	} else if err != nil {
		return fmt.Errorf("mark question reply delivered: %w", err)
	}
	tokens, err := CanonicalTokens(totalTokens, inputTokens, outputTokens)
	if err != nil {
		return fmt.Errorf("canonicalize delivered question reply usage: %w", err)
	}
	if tokens == 0 {
		return nil
	}
	updated, err := execCount(ctx, tx, finalizeStagedUsageSQL, canonicalMessageID)
	if err != nil {
		return fmt.Errorf("finalize staged AI usage: %w", err)
	}
	if updated != 1 {
		return errors.New("finalize staged AI usage: reservation is missing")
	}

	return nil
}

func execCount(ctx context.Context, tx *statedb.Tx, query string, args ...any) (int64, error) {
	result, err := tx.ExecContext(ctx, query, args...)
	if err != nil {
		return 0, fmt.Errorf("exec usage statement: %w", err)
	}

	affected, err := result.RowsAffected()
	if err != nil {
		return 0, fmt.Errorf("count usage statement rows: %w", err)
	}

	return affected, nil
}

func (r *Repository) writeCount(ctx context.Context, query string, args ...any) (int64, error) {
	var affected int64

	err := statedb.Write(ctx, r.db, func(tx *statedb.Tx) error {
		count, err := execCount(ctx, tx, query, append(args, tx.NowMS())...)

		affected = count

		return err
	})
	if err != nil {
		return 0, fmt.Errorf("write usage statement: %w", err)
	}

	return affected, nil
}

//nolint:wsl_v5 // conflict 상태만 저장하며 원문 오류는 저장하지 않는다.
func (r *Repository) BlockReply(ctx context.Context, canonicalMessageID string) error {
	canonicalMessageID = strings.TrimSpace(canonicalMessageID)
	if canonicalMessageID == "" || r == nil || r.db == nil {
		return errors.New("canonical identity and repository are required")
	}
	blocked, err := r.writeCount(ctx, blockReplySQL, canonicalMessageID)
	if err != nil {
		return fmt.Errorf("block conflicting question reply: %w", err)
	}
	if blocked != 1 {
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
		&replyKind, &state, &staged.RichText); err != nil {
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

	date := bottypes.KSTDate(r.clock())

	var tokens int64

	if err := r.db.Reader().QueryRowContext(ctx, getSQL, userID, date.Format(time.DateOnly)).Scan(&tokens); err != nil {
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
