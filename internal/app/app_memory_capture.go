package app

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"log/slog"
	"strconv"
	"strings"
	"time"

	promptguard "github.com/park285/shared-go/pkg/promptguard"

	"github.com/kapu/chat-bot-go-kakao/internal/agentmemory"
	"github.com/kapu/chat-bot-go-kakao/internal/bot/memcapture"
	"github.com/kapu/chat-bot-go-kakao/internal/gemini"
)

const captureTypeChatTurn = "chat_turn"

type memoryExtractor interface {
	ExtractMemories(ctx context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error)
}

type memoryCandidateValidator interface {
	Check(req promptguard.CheckRequest) (promptguard.Evaluation, error)
}

var errMemoryCandidateValidationUnavailable = errors.New("memory candidate validation unavailable")

type geminiMemoryExtractor struct {
	client *gemini.Client
}

func (e geminiMemoryExtractor) ExtractMemories(ctx context.Context, input *gemini.MemoryExtractionInput) ([]gemini.MemoryCandidate, error) {
	if e.client == nil {
		return nil, errors.New("gemini client unavailable")
	}

	resolved := gemini.MemoryExtractionInput{}

	if input != nil {
		resolved = *input
	}

	candidates, err := e.client.ExtractMemories(ctx, resolved)
	if err != nil {
		return nil, fmt.Errorf("extract memories with gemini client: %w", err)
	}

	return candidates, nil
}

type agentMemoryCapturePublisher struct {
	store     agentMemoryStore
	extractor memoryExtractor
	validator memoryCandidateValidator
	logger    *slog.Logger
}

func (p *agentMemoryCapturePublisher) Publish(ctx context.Context, input *memcapture.CaptureRequest) error {
	if p == nil || p.store == nil || p.extractor == nil {
		return errors.New("agent memory capture publisher unavailable")
	}

	if p.validator == nil {
		return errMemoryCandidateValidationUnavailable
	}

	captureInput := resolveAgentMemoryCaptureRequest(input)

	extractionCtx, cancel, err := memoryExtractionContext(ctx, captureInput.CommitReserve)
	if err != nil {
		return fmt.Errorf("create memory extraction context: %w", err)
	}
	defer cancel()

	candidates, err := p.extractor.ExtractMemories(extractionCtx, &gemini.MemoryExtractionInput{
		RoomID:   captureInput.RoomID,
		UserID:   captureInput.UserID,
		ThreadID: captureInput.ThreadID,
		Prompt:   captureInput.Prompt,
		Answer:   captureInput.Answer,
		When:     captureInput.When,
	})
	if err != nil {
		return fmt.Errorf("extract memory candidates: %w", err)
	}

	if len(candidates) == 0 {
		return nil
	}

	stored, errs := p.upsertCandidates(ctx, &captureInput, candidates)
	if p.logger != nil && stored > 0 {
		p.logger.Info("memory_captured", slog.String("scope", agentmemory.Scope{RoomID: captureInput.RoomID, UserID: captureInput.UserID}.Key()), slog.String("room", captureInput.RoomID), slog.String("user_id", captureInput.UserID), slog.Int("candidates", len(candidates)), slog.Int("stored", stored))
	}

	if len(errs) > 0 {
		return errors.Join(errs...)
	}

	return nil
}

func memoryExtractionContext(ctx context.Context, commitReserve time.Duration) (context.Context, context.CancelFunc, error) {
	if commitReserve <= 0 {
		return ctx, func() {}, nil
	}

	deadline, ok := ctx.Deadline()
	if !ok {
		return ctx, func() {}, nil
	}

	extractionDeadline := deadline.Add(-commitReserve)
	if !time.Now().Before(extractionDeadline) {
		return nil, nil, fmt.Errorf("memory capture budget is smaller than commit reserve %s", commitReserve)
	}

	extractionCtx, cancel := context.WithDeadline(ctx, extractionDeadline)

	return extractionCtx, cancel, nil
}

type disabledCapturePublisher struct{}

func (disabledCapturePublisher) Publish(context.Context, *memcapture.CaptureRequest) error {
	return nil
}

func (p *agentMemoryCapturePublisher) upsertCandidates(ctx context.Context, input *memcapture.CaptureRequest, candidates []gemini.MemoryCandidate) (int, []error) {
	records, err := p.capturedRecords(input, candidates)
	if err != nil {
		return 0, []error{err}
	}

	if len(records) == 0 {
		return 0, nil
	}

	if err := p.store.UpsertBatch(ctx, records); err == nil {
		return len(records), nil
	}

	// batch 실패 시 per-record로 fallback한다. captureRecordID가 결정적이고 upsert가
	// ON CONFLICT (id) DO UPDATE라 일부 성공 후 재실행해도 멱등하므로 중복이 생기지 않는다.
	return upsertRecordsIndividually(ctx, p.store, records)
}

func (p *agentMemoryCapturePublisher) capturedRecords(input *memcapture.CaptureRequest, candidates []gemini.MemoryCandidate) ([]agentmemory.Record, error) {
	if p.validator == nil {
		return nil, errMemoryCandidateValidationUnavailable
	}

	if len(candidates) > memcapture.MaxCandidates {
		return nil, fmt.Errorf("%w: candidates exceeds %d items", memcapture.ErrInvalidMemoryDocument, memcapture.MaxCandidates)
	}

	scope := agentmemory.Scope{RoomID: input.RoomID, UserID: input.UserID, ThreadID: input.ThreadID}

	records := make([]agentmemory.Record, 0, len(candidates))
	rejected := 0
	invalid := 0

	for i := range candidates {
		normalized := normalizeAgentMemoryCandidate(&candidates[i])
		if !normalized.ok {
			invalid++
			continue
		}

		document, err := memcapture.MarshalGuardDocument(memcapture.GuardDocument{
			Title: normalized.title, Summary: normalized.summary, Body: normalized.body, Tags: normalized.tags,
		})
		if err != nil {
			invalid++
			continue
		}

		blocked, err := p.blockedCapturedCandidate(string(document))
		if err != nil {
			return nil, fmt.Errorf("validate captured memory candidate: %w", err)
		}

		if blocked {
			rejected++
			continue
		}

		records = append(records, agentmemory.Record{
			ID:         captureRecordID(input, i),
			ScopeKey:   scope.Key(),
			RoomID:     strings.TrimSpace(input.RoomID),
			UserID:     strings.TrimSpace(input.UserID),
			ThreadID:   strings.TrimSpace(input.ThreadID),
			Title:      normalized.title,
			Summary:    normalized.summary,
			Body:       normalized.body,
			Tags:       append([]string(nil), normalized.tags...),
			Importance: candidates[i].Importance,
			SourceKind: captureTypeChatTurn,
			CreatedAt:  input.When.UTC(),
		})
	}

	if p.logger != nil && (rejected > 0 || invalid > 0) {
		p.logger.Warn("memory_candidates_rejected",
			slog.Int("guard_rejected", rejected),
			slog.Int("invalid", invalid),
		)
	}

	return records, nil
}

func upsertRecordsIndividually(ctx context.Context, store agentMemoryStore, records []agentmemory.Record) (int, []error) {
	var errs []error

	stored := 0

	for i := range records {
		if err := store.Upsert(ctx, records[i]); err != nil {
			errs = append(errs, fmt.Errorf("upsert memory document %d: %w", i, err))

			continue
		}

		stored++
	}

	return stored, errs
}

func (p *agentMemoryCapturePublisher) blockedCapturedCandidate(document string) (bool, error) {
	if p.validator == nil {
		return false, errMemoryCandidateValidationUnavailable
	}

	_, err := p.validator.Check(promptguard.CheckRequest{
		Text:        document,
		Source:      promptguard.SourceMemoryCandidate,
		Enforcement: promptguard.EnforcementPersistent,
	})
	if err == nil {
		return false, nil
	}

	var blocked *promptguard.BlockedError

	if errors.As(err, &blocked) {
		return true, nil
	}

	return false, errMemoryCandidateValidationUnavailable
}

func resolveAgentMemoryCaptureRequest(input *memcapture.CaptureRequest) memcapture.CaptureRequest {
	if input == nil {
		return memcapture.CaptureRequest{}
	}

	return *input
}

type normalizedAgentMemoryCandidate struct {
	title   string
	summary string
	body    string
	tags    []string
	ok      bool
}

func normalizeAgentMemoryCandidate(candidate *gemini.MemoryCandidate) normalizedAgentMemoryCandidate {
	if candidate == nil {
		return normalizedAgentMemoryCandidate{}
	}

	title := strings.TrimSpace(candidate.Title)
	summary := strings.TrimSpace(candidate.Summary)
	body := strings.TrimSpace(candidate.Body)
	tags := append([]string(nil), candidate.Tags...)

	if title == "" || summary == "" || body == "" {
		return normalizedAgentMemoryCandidate{}
	}

	if err := memcapture.ValidateGuardDocument(memcapture.GuardDocument{
		Title: title, Summary: summary, Body: body, Tags: tags,
	}); err != nil {
		return normalizedAgentMemoryCandidate{}
	}

	if err := memcapture.ValidateImportance(candidate.Importance); err != nil {
		return normalizedAgentMemoryCandidate{}
	}

	return normalizedAgentMemoryCandidate{title: title, summary: summary, body: body, tags: tags, ok: true}
}

// CaptureID 부재 시 임의 uuid로 채우면 동일 capture 재시도가 매번 새 행을 만들어
// upsertCandidates의 멱등 계약이 깨진다.
func captureRecordID(input *memcapture.CaptureRequest, index int) string {
	captureID := strings.TrimSpace(input.CaptureID)
	if captureID == "" {
		sum := sha256.Sum256([]byte(strings.Join([]string{
			input.RoomID,
			input.UserID,
			strconv.FormatInt(input.When.UTC().UnixNano(), 10),
			input.Prompt,
		}, "\x00")))

		captureID = "cap-" + hex.EncodeToString(sum[:16])
	}

	return captureID + "-" + strconv.Itoa(index+1)
}
