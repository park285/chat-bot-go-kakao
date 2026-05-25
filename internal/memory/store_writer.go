package memory

import (
	"context"
	"crypto/sha256"
	"encoding/hex"
	"errors"
	"fmt"
	"strings"
	"time"

	"github.com/google/uuid"
	"github.com/pgvector/pgvector-go"
)

func (s *Store) DeleteByID(ctx context.Context, id string) error {
	if strings.TrimSpace(id) == "" {
		return errors.New("memory id is required")
	}

	if _, err := s.db.ExecContext(ctx, fmt.Sprintf("DELETE FROM %s WHERE id = $1", memoryTableName), strings.TrimSpace(id)); err != nil {
		return fmt.Errorf("delete semantic memory: %w", err)
	}

	return nil
}

// resolveUpsertInput는 nil 입력을 처리하고 타임스탬프 기본값을 적용한다.
func resolveUpsertInput(input *UpsertInput) UpsertInput {
	resolved := UpsertInput{}

	if input != nil {
		resolved = *input
	}

	if resolved.CreatedAt.IsZero() {
		resolved.CreatedAt = time.Now().UTC()
	}

	return resolved
}

// buildUpsertModel은 입력으로부터 upsert용 memoryModel을 구성한다.
func buildUpsertModel(input *UpsertInput) memoryModel {
	now := time.Now().UTC()
	hash := hashContent(input.ScopeKey, input.Title, input.Summary, input.Body)

	return memoryModel{
		ID:          uuid.NewString(),
		ScopeKey:    input.ScopeKey,
		ContentHash: hash,
		RoomID:      input.RoomID,
		UserID:      input.UserID,
		ThreadID:    input.ThreadID,
		Title:       input.Title,
		Summary:     input.Summary,
		Body:        input.Body,
		Tags:        input.Tags,
		Importance:  input.Importance,
		SourceKind:  input.SourceKind,
		EmbedModel:  input.EmbedModel,
		IndexModel:  input.IndexModel,
		Embedding:   pgvector.NewVector(input.Embedding),
		CreatedAt:   input.CreatedAt,
		UpdatedAt:   now,
	}
}

func (s *Store) Upsert(ctx context.Context, input *UpsertInput) error {
	resolved := resolveUpsertInput(input)
	model := buildUpsertModel(&resolved)

	tx, err := s.db.BeginTx(ctx, nil)
	if err != nil {
		return fmt.Errorf("begin upsert transaction: %w", err)
	}
	defer rollbackTx(tx)

	if err := applySemanticDedup(ctx, tx, &model, &resolved); err != nil {
		return fmt.Errorf("apply semantic dedup: %w", err)
	}

	if err := insertMemoryModels(ctx, tx, []memoryModel{model}); err != nil {
		return fmt.Errorf("upsert semantic memory: %w", err)
	}

	if err := tx.Commit(); err != nil {
		return fmt.Errorf("commit upsert transaction: %w", err)
	}

	return nil
}

func upsertAssignmentColumns() []string {
	return []string{
		"room_id",
		"user_id",
		"thread_id",
		fieldTitle,
		fieldSummary,
		fieldBody,
		"tags",
		"importance",
		"source_kind",
		"embed_model",
		"index_model",
		"embedding",
		"updated_at",
	}
}

func upsertAssignmentClause() string {
	assignments := make([]string, 0, len(upsertAssignmentColumns()))
	for _, column := range upsertAssignmentColumns() {
		assignments = append(assignments, fmt.Sprintf("%s = EXCLUDED.%s", column, column))
	}

	return strings.Join(assignments, ", ")
}

func hashContent(scopeKey, title, summary, body string) string {
	sum := sha256.Sum256([]byte(strings.Join([]string{
		strings.TrimSpace(scopeKey),
		normalizeIdentityField(title),
		normalizeIdentityField(summary),
		normalizeIdentityField(body),
	}, "\n")))

	return hex.EncodeToString(sum[:])
}

func normalizeIdentityField(value string) string {
	return strings.ToLower(strings.TrimSpace(value))
}
