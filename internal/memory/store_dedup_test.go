package memory

import (
	"context"
	"database/sql"
	"database/sql/driver"
	"testing"

	"github.com/stretchr/testify/assert"
	"github.com/stretchr/testify/require"
)

// recordingExecutor는 applySearchSessionSettings가 발행하는 SET LOCAL 쿼리를 기록한다.
type recordingExecutor struct {
	queries []string
}

func (r *recordingExecutor) ExecContext(_ context.Context, query string, _ ...any) (sql.Result, error) {
	r.queries = append(r.queries, query)

	return driver.RowsAffected(0), nil
}

// applySemanticDedup이 dedup 유사도 쿼리 전에 호출하는 applySearchSessionSettings의
// 계약을 고정한다: ef_search 옵션이 있으면 SET LOCAL hnsw.ef_search를 선발행한다.
func TestApplySearchSessionSettingsEmitsEFSearch(t *testing.T) {
	t.Parallel()

	exec := &recordingExecutor{}
	err := applySearchSessionSettings(t.Context(), exec, SearchOptions{HNSWEFSearch: 120})
	require.NoError(t, err)
	require.Equal(t, []string{"SET LOCAL hnsw.ef_search = 120"}, exec.queries)
}

// TestApplySearchSessionSettingsNoOpForDedupDefaults는 dedup 경로가 전달하는
// SearchOptions{}가 no-op임을 보장한다. 세션 설정 추가로 dedup 임계/의미가 바뀌지 않는다.
func TestApplySearchSessionSettingsNoOpForDedupDefaults(t *testing.T) {
	t.Parallel()

	exec := &recordingExecutor{}
	err := applySearchSessionSettings(t.Context(), exec, SearchOptions{})
	require.NoError(t, err)
	assert.Empty(t, exec.queries, "dedup default SearchOptions must not emit session settings")
}

// TestApplySearchSessionSettingsNilExecutor는 nil executor에서 panic 없이
// 동작함을 검증한다(execSearchSetting 가드).
func TestApplySearchSessionSettingsNilExecutor(t *testing.T) {
	t.Parallel()

	err := applySearchSessionSettings(t.Context(), nil, SearchOptions{HNSWEFSearch: 64})
	require.NoError(t, err)
}

// dedup 임계 판정은 H12 변경과 무관하게 score >= threshold 의미를 유지해야 한다.
func TestIsSemanticDuplicateThresholdUnchanged(t *testing.T) {
	t.Parallel()

	assert.True(t, isSemanticDuplicate(0.95, 0.95))
	assert.True(t, isSemanticDuplicate(0.96, 0.95))
	assert.False(t, isSemanticDuplicate(0.949, 0.95))
}
