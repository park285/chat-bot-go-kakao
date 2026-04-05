# memoryv2 validation, merge, brief

목적: patch 검증 강화를 하고, ID 생성과 brief 렌더링을 안정화한다.

선행 문서: `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md`
## 13) `internal/session/memoryv2/validate.go`

### 변경 목적
- patch schema validation을 “버전 존재 여부” 수준에서 실제 semantic validation 수준으로 끌어올린다.
- 섹션 간 target-id 오염을 막는다.

### 전체 치환

```go
package memoryv2

import (
    "errors"
    "fmt"
    "strings"
)

var (
    ErrInvalidPatchSchema   = errors.New("invalid patch schema")
    ErrInvalidPatchEvidence = errors.New("invalid patch evidence")
    ErrInvalidPatchTarget   = errors.New("invalid patch target")
)

const (
    patchSchemaVersionCurrent = 1
    patchMergeVersionCurrent  = 1
    maxPatchTextLen           = 4000
    maxPatchSummaryLen        = 6000
    maxPatchItemsPerSection   = 64
)

func ValidatePatch(patch *Patch, state *CanonicalState, turns []Turn) error {
    if err := validateSchema(patch); err != nil {
        return fmt.Errorf("validate patch schema: %w", err)
    }

    if err := validateEvidence(patch, turns); err != nil {
        return fmt.Errorf("validate patch evidence: %w", err)
    }

    if err := validateTargets(patch, state); err != nil {
        return fmt.Errorf("validate patch targets: %w", err)
    }

    return nil
}

func validateSchema(patch *Patch) error {
    if patch == nil {
        return fmt.Errorf("%w: nil patch", ErrInvalidPatchSchema)
    }

    if patch.PatchSchemaVersion != patchSchemaVersionCurrent {
        return fmt.Errorf("%w: patch_schema_version=%d", ErrInvalidPatchSchema, patch.PatchSchemaVersion)
    }

    if patch.MergeVersion != patchMergeVersionCurrent {
        return fmt.Errorf("%w: merge_version=%d", ErrInvalidPatchSchema, patch.MergeVersion)
    }

    if len(strings.TrimSpace(patch.SegmentSummary)) > maxPatchSummaryLen {
        return fmt.Errorf("%w: segment_summary too long", ErrInvalidPatchSchema)
    }

    if len(patch.UpsertFacts) > maxPatchItemsPerSection ||
        len(patch.UpsertConstraints) > maxPatchItemsPerSection ||
        len(patch.UpsertDecisions) > maxPatchItemsPerSection ||
        len(patch.UpsertOpenItems) > maxPatchItemsPerSection ||
        len(patch.UpsertArtifacts) > maxPatchItemsPerSection {
        return fmt.Errorf("%w: too many patch items", ErrInvalidPatchSchema)
    }

    if patch.SetSessionGoal != nil {
        if patch.SetSessionGoal.Text != nil && strings.TrimSpace(*patch.SetSessionGoal.Text) == "" {
            return fmt.Errorf("%w: empty goal text", ErrInvalidPatchSchema)
        }

        if !validPriority(patch.SetSessionGoal.Priority) {
            return fmt.Errorf("%w: invalid goal priority=%q", ErrInvalidPatchSchema, patch.SetSessionGoal.Priority)
        }
    }

    for i := range patch.UpsertFacts {
        if err := validatePatchItem(patch.UpsertFacts[i].PatchItemLike(), "fact"); err != nil {
            return err
        }
    }

    for i := range patch.UpsertConstraints {
        if err := validatePatchItem(patch.UpsertConstraints[i].PatchItemLike(), "constraint"); err != nil {
            return err
        }
    }

    for i := range patch.UpsertDecisions {
        if err := validatePatchItem(patch.UpsertDecisions[i].PatchItemLike(), "decision"); err != nil {
            return err
        }

        if strings.TrimSpace(patch.UpsertDecisions[i].Decision) == "" {
            return fmt.Errorf("%w: decision[%d] empty decision", ErrInvalidPatchSchema, i)
        }
    }

    for i := range patch.UpsertOpenItems {
        if err := validatePatchItem(patch.UpsertOpenItems[i].PatchItemLike(), "open_item"); err != nil {
            return err
        }

        if !validOwner(patch.UpsertOpenItems[i].Owner) {
            return fmt.Errorf("%w: open_item[%d] invalid owner=%q", ErrInvalidPatchSchema, i, patch.UpsertOpenItems[i].Owner)
        }
    }

    for i := range patch.UpsertArtifacts {
        if err := validatePatchItem(patch.UpsertArtifacts[i].PatchItemLike(), "artifact"); err != nil {
            return err
        }

        if strings.TrimSpace(patch.UpsertArtifacts[i].Kind) == "" {
            return fmt.Errorf("%w: artifact[%d] empty kind", ErrInvalidPatchSchema, i)
        }

        if strings.TrimSpace(patch.UpsertArtifacts[i].Value) == "" {
            return fmt.Errorf("%w: artifact[%d] empty value", ErrInvalidPatchSchema, i)
        }
    }

    return nil
}

type patchItemView struct {
    TargetID        *string
    Text            string
    Status          string
    Priority        string
    EvidenceTurnIDs []int64
}

func (p PatchItem) PatchItemLike() patchItemView {
    return patchItemView{
        TargetID:        p.TargetID,
        Text:            p.Text,
        Status:          p.Status,
        Priority:        p.Priority,
        EvidenceTurnIDs: p.EvidenceTurnIDs,
    }
}

func (p PatchDecision) PatchItemLike() patchItemView { return p.PatchItem.PatchItemLike() }
func (p PatchOpenItem) PatchItemLike() patchItemView { return p.PatchItem.PatchItemLike() }
func (p PatchArtifact) PatchItemLike() patchItemView { return p.PatchItem.PatchItemLike() }

func validatePatchItem(item patchItemView, section string) error {
    if strings.TrimSpace(item.Text) == "" {
        return fmt.Errorf("%w: %s empty text", ErrInvalidPatchSchema, section)
    }

    if len(strings.TrimSpace(item.Text)) > maxPatchTextLen {
        return fmt.Errorf("%w: %s text too long", ErrInvalidPatchSchema, section)
    }

    if !validStatus(item.Status) {
        return fmt.Errorf("%w: %s invalid status=%q", ErrInvalidPatchSchema, section, item.Status)
    }

    if !validPriority(item.Priority) {
        return fmt.Errorf("%w: %s invalid priority=%q", ErrInvalidPatchSchema, section, item.Priority)
    }

    if len(item.EvidenceTurnIDs) == 0 {
        return fmt.Errorf("%w: %s missing evidence_turn_ids", ErrInvalidPatchSchema, section)
    }

    for _, id := range item.EvidenceTurnIDs {
        if id <= 0 {
            return fmt.Errorf("%w: %s invalid evidence_turn_id=%d", ErrInvalidPatchSchema, section, id)
        }
    }

    if item.TargetID != nil && strings.TrimSpace(*item.TargetID) == "" {
        return fmt.Errorf("%w: %s empty target_id", ErrInvalidPatchSchema, section)
    }

    return nil
}

func validateEvidence(patch *Patch, turns []Turn) error {
    allowed := make(map[int64]struct{}, len(turns))
    for _, turn := range turns {
        allowed[turn.TurnID] = struct{}{}
    }

    for _, ids := range patchEvidenceIDs(patch) {
        for _, id := range ids {
            if _, ok := allowed[id]; !ok {
                return fmt.Errorf("%w: turn_id=%d", ErrInvalidPatchEvidence, id)
            }
        }
    }

    return nil
}

func validateTargets(patch *Patch, state *CanonicalState) error {
    facts := stateItemIndex(state.Facts)
    constraints := stateItemIndex(state.Constraints)
    decisions := stateDecisionIndex(state.Decisions)
    openItems := stateOpenItemIndex(state.OpenItems)
    artifacts := stateArtifactIndex(state.Artifacts)

    for i := range patch.UpsertFacts {
        if err := validateTargetInIndex("fact", patch.UpsertFacts[i].TargetID, facts); err != nil {
            return err
        }
    }

    for i := range patch.UpsertConstraints {
        if err := validateTargetInIndex("constraint", patch.UpsertConstraints[i].TargetID, constraints); err != nil {
            return err
        }
    }

    for i := range patch.UpsertDecisions {
        if err := validateTargetInIndex("decision", patch.UpsertDecisions[i].TargetID, decisions); err != nil {
            return err
        }
    }

    for i := range patch.UpsertOpenItems {
        if err := validateTargetInIndex("open_item", patch.UpsertOpenItems[i].TargetID, openItems); err != nil {
            return err
        }
    }

    for i := range patch.UpsertArtifacts {
        if err := validateTargetInIndex("artifact", patch.UpsertArtifacts[i].TargetID, artifacts); err != nil {
            return err
        }
    }

    return nil
}

func validateTargetInIndex(section string, targetID *string, index map[string]struct{}) error {
    if targetID == nil {
        return nil
    }

    trimmed := strings.TrimSpace(*targetID)
    if trimmed == "" {
        return nil
    }

    if _, ok := index[trimmed]; !ok {
        return fmt.Errorf("%w: section=%s target_id=%s", ErrInvalidPatchTarget, section, trimmed)
    }

    return nil
}

func stateItemIndex(items []Item) map[string]struct{} {
    out := make(map[string]struct{}, len(items))
    for i := range items {
        out[items[i].ID] = struct{}{}
    }
    return out
}

func stateDecisionIndex(items []DecisionItem) map[string]struct{} {
    out := make(map[string]struct{}, len(items))
    for i := range items {
        out[items[i].ID] = struct{}{}
    }
    return out
}

func stateOpenItemIndex(items []OpenItem) map[string]struct{} {
    out := make(map[string]struct{}, len(items))
    for i := range items {
        out[items[i].ID] = struct{}{}
    }
    return out
}

func stateArtifactIndex(items []ArtifactItem) map[string]struct{} {
    out := make(map[string]struct{}, len(items))
    for i := range items {
        out[items[i].ID] = struct{}{}
    }
    return out
}

func validStatus(status string) bool {
    switch status {
    case StatusActive, StatusSuperseded, StatusResolved, StatusArchived:
        return true
    default:
        return false
    }
}

func validPriority(priority string) bool {
    switch priority {
    case PriorityHigh, PriorityNormal:
        return true
    default:
        return false
    }
}

func validOwner(owner string) bool {
    switch owner {
    case OwnerUser, OwnerAssistant, OwnerShared, OwnerUnknown:
        return true
    default:
        return false
    }
}

func patchEvidenceIDs(patch *Patch) [][]int64 {
    ids := make([][]int64, 0, 1+len(patch.UpsertFacts)+len(patch.UpsertConstraints)+len(patch.UpsertDecisions)+len(patch.UpsertOpenItems)+len(patch.UpsertArtifacts))
    if patch.SetSessionGoal != nil {
        ids = append(ids, patch.SetSessionGoal.EvidenceTurnIDs)
    }

    for i := range patch.UpsertFacts {
        ids = append(ids, patch.UpsertFacts[i].EvidenceTurnIDs)
    }

    for i := range patch.UpsertConstraints {
        ids = append(ids, patch.UpsertConstraints[i].EvidenceTurnIDs)
    }

    for i := range patch.UpsertDecisions {
        ids = append(ids, patch.UpsertDecisions[i].EvidenceTurnIDs)
    }

    for i := range patch.UpsertOpenItems {
        ids = append(ids, patch.UpsertOpenItems[i].EvidenceTurnIDs)
    }

    for i := range patch.UpsertArtifacts {
        ids = append(ids, patch.UpsertArtifacts[i].EvidenceTurnIDs)
    }

    return ids
}
```

---

---

## 14) `internal/session/memoryv2/merge.go`

### 변경 목적
- prune 이후 새 item이 들어올 때 `len(items)+1` 기반 ID 재사용 충돌을 막는다.

### `upsertItems` / `upsertDecisions` / `upsertOpenItems` / `upsertArtifacts`와 helper를 아래처럼 교체

```go
func upsertItems(prefix string, items []Item, patches []PatchItem) []Item {
    nextSeq := nextItemSequence(prefix, items)

    for _, patch := range patches {
        idx := locateItem(items, patch.TargetID, normalizeKey(patch.Text))
        if idx >= 0 {
            items[idx].Text = patch.Text
            items[idx].Status = patch.Status
            items[idx].Priority = patch.Priority
            items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
            items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))
            continue
        }

        items = append(items, Item{
            ID:                formatItemID(prefix, nextSeq),
            Text:              patch.Text,
            Status:            patch.Status,
            Priority:          patch.Priority,
            EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
            LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
        })
        nextSeq++
    }

    return items
}

func upsertDecisions(items []DecisionItem, patches []PatchDecision) []DecisionItem {
    nextSeq := nextDecisionSequence(items)

    for _, patch := range patches {
        idx := locateDecision(items, patch.TargetID, compositeKey(patch.Topic, patch.Decision))
        if idx >= 0 {
            items[idx].Text = patch.Text
            items[idx].Status = patch.Status
            items[idx].Priority = patch.Priority
            items[idx].Topic = patch.Topic
            items[idx].Decision = patch.Decision
            items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
            items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))
            continue
        }

        items = append(items, DecisionItem{
            Item: Item{
                ID:                formatItemID("decision", nextSeq),
                Text:              patch.Text,
                Status:            patch.Status,
                Priority:          patch.Priority,
                EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
                LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
            },
            Topic:    patch.Topic,
            Decision: patch.Decision,
        })
        nextSeq++
    }

    return items
}

func upsertOpenItems(items []OpenItem, patches []PatchOpenItem) []OpenItem {
    nextSeq := nextOpenItemSequence(items)

    for _, patch := range patches {
        idx := locateOpenItem(items, patch.TargetID, compositeKey(patch.Owner, patch.Text))
        if idx >= 0 {
            items[idx].Text = patch.Text
            items[idx].Status = patch.Status
            items[idx].Priority = patch.Priority
            items[idx].Owner = patch.Owner
            items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
            items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))
            continue
        }

        items = append(items, OpenItem{
            Item: Item{
                ID:                formatItemID("open", nextSeq),
                Text:              patch.Text,
                Status:            patch.Status,
                Priority:          patch.Priority,
                EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
                LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
            },
            Owner: patch.Owner,
        })
        nextSeq++
    }

    return items
}

func upsertArtifacts(items []ArtifactItem, patches []PatchArtifact) []ArtifactItem {
    nextSeq := nextArtifactSequence(items)

    for i := range patches {
        patch := &patches[i]

        idx := locateArtifact(items, patch.TargetID, compositeKey(patch.Kind, patch.Name, patch.Value))
        if idx >= 0 {
            items[idx].Text = patch.Text
            items[idx].Status = patch.Status
            items[idx].Priority = patch.Priority
            items[idx].Name = patch.Name
            items[idx].Kind = patch.Kind
            items[idx].Value = patch.Value
            items[idx].EvidenceTurnIDs = unionInt64(items[idx].EvidenceTurnIDs, patch.EvidenceTurnIDs)
            items[idx].LastTouchedTurnID = maxInt64(items[idx].LastTouchedTurnID, maxEvidence(patch.EvidenceTurnIDs))
            continue
        }

        items = append(items, ArtifactItem{
            Item: Item{
                ID:                formatItemID("artifact", nextSeq),
                Text:              patch.Text,
                Status:            patch.Status,
                Priority:          patch.Priority,
                EvidenceTurnIDs:   uniqueSortedInt64(patch.EvidenceTurnIDs),
                LastTouchedTurnID: maxEvidence(patch.EvidenceTurnIDs),
            },
            Name:  patch.Name,
            Kind:  patch.Kind,
            Value: patch.Value,
        })
        nextSeq++
    }

    return items
}

func nextID(prefix string, n int) string {
    return formatItemID(prefix, n)
}

func formatItemID(prefix string, n int) string {
    return fmt.Sprintf("%s_%03d", prefix, n)
}

func nextItemSequence(prefix string, items []Item) int {
    return nextSequence(prefix, len(items), func(i int) string { return items[i].ID })
}

func nextDecisionSequence(items []DecisionItem) int {
    return nextSequence("decision", len(items), func(i int) string { return items[i].ID })
}

func nextOpenItemSequence(items []OpenItem) int {
    return nextSequence("open", len(items), func(i int) string { return items[i].ID })
}

func nextArtifactSequence(items []ArtifactItem) int {
    return nextSequence("artifact", len(items), func(i int) string { return items[i].ID })
}

func nextSequence(prefix string, count int, idAt func(i int) string) int {
    maxSeq := 0
    for i := 0; i < count; i++ {
        if seq, ok := parseItemSequence(prefix, idAt(i)); ok && seq > maxSeq {
            maxSeq = seq
        }
    }

    return maxSeq + 1
}

func parseItemSequence(prefix, id string) (int, bool) {
    expectedPrefix := prefix + "_"
    if !strings.HasPrefix(id, expectedPrefix) {
        return 0, false
    }

    seq, err := strconv.Atoi(strings.TrimPrefix(id, expectedPrefix))
    if err != nil || seq <= 0 {
        return 0, false
    }

    return seq, true
}
```

> 이 파일은 `strconv` import가 추가되어야 한다.

---

---

## 15) `internal/session/memoryv2/brief.go`

### 변경 목적
- canonical state의 `Facts`가 brief 렌더링에서 빠지는 문제를 해결한다.

### `Render` 함수 안에 아래 한 줄 추가

```go
renderItems("[핵심 사실]", activeTextLines(state.Facts, 10))
```

### 최종 형태 예시

```go
func (r *BriefRenderer) Render(state *CanonicalState) string {
    var builder strings.Builder

    if state.SessionGoal != nil && strings.TrimSpace(state.SessionGoal.Text) != "" {
        builder.WriteString("[세션 목표]\n")
        builder.WriteString("- ")
        builder.WriteString(strings.TrimSpace(state.SessionGoal.Text))
        builder.WriteString("\n\n")
    }

    renderItems := func(title string, lines []string) {
        if len(lines) == 0 {
            return
        }

        builder.WriteString(title)
        builder.WriteString("\n")

        for _, line := range lines {
            builder.WriteString("- ")
            builder.WriteString(line)
            builder.WriteString("\n")
        }

        builder.WriteString("\n")
    }

    renderItems("[핵심 사실]", activeTextLines(state.Facts, 10))
    renderItems("[활성 제약]", activeTextLines(state.Constraints, 10))
    renderItems("[확정 결정]", activeDecisionLines(state.Decisions, 10))
    renderItems("[열린 항목]", activeOpenItemLines(state.OpenItems, 10))
    renderItems("[중요 기술 식별자]", activeArtifactLines(state.Artifacts, 10))

    return strings.TrimSpace(builder.String())
}
```

---
