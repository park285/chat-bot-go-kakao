package memoryv2

type Patch struct {
	PatchSchemaVersion int             `json:"patch_schema_version"`
	MergeVersion       int             `json:"merge_version"`
	SetSessionGoal     *GoalPatch      `json:"set_session_goal,omitempty"`
	UpsertFacts        []PatchItem     `json:"upsert_facts,omitempty"`
	UpsertConstraints  []PatchItem     `json:"upsert_constraints,omitempty"`
	UpsertDecisions    []PatchDecision `json:"upsert_decisions,omitempty"`
	UpsertOpenItems    []PatchOpenItem `json:"upsert_open_items,omitempty"`
	UpsertArtifacts    []PatchArtifact `json:"upsert_artifacts,omitempty"`
	SegmentSummary     string          `json:"segment_summary"`
}

type GoalPatch struct {
	Text            *string `json:"text"`
	Priority        string  `json:"priority"`
	EvidenceTurnIDs []int64 `json:"evidence_turn_ids"`
}

type PatchItem struct {
	TargetID        *string `json:"target_id"`
	Text            string  `json:"text"`
	Status          string  `json:"status"`
	Priority        string  `json:"priority"`
	EvidenceTurnIDs []int64 `json:"evidence_turn_ids"`
}

type PatchDecision struct {
	PatchItem

	Topic    string `json:"topic"`
	Decision string `json:"decision"`
}

type PatchOpenItem struct {
	PatchItem

	Owner string `json:"owner"`
}

type PatchArtifact struct {
	PatchItem

	Name  string `json:"name"`
	Kind  string `json:"kind"`
	Value string `json:"value"`
}

type ExistingIndex struct {
	Facts       []IndexEntry `json:"facts"`
	Constraints []IndexEntry `json:"constraints"`
	Decisions   []IndexEntry `json:"decisions"`
	Artifacts   []IndexEntry `json:"artifacts"`
	OpenItems   []IndexEntry `json:"open_items"`
}

type IndexEntry struct {
	ID    string `json:"id"`
	Key   string `json:"key,omitempty"`
	Text  string `json:"text,omitempty"`
	Topic string `json:"topic,omitempty"`
	Name  string `json:"name,omitempty"`
	Kind  string `json:"kind,omitempty"`
	Value string `json:"value,omitempty"`
}
