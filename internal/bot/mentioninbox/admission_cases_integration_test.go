package mentioninbox_test

import (
	"maps"
	"slices"
	"strings"
	"testing"
	"time"

	"github.com/park285/iris-client-go/v6/webhook"

	"github.com/kapu/chat-bot-go-kakao/internal/bot/mentioninbox"
	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const (
	counterRecordStored    = "record:" + mentioninbox.RecordResultStored
	counterRecordDuplicate = "record:" + mentioninbox.RecordResultDuplicate
	counterRecordSkipped   = "record:" + mentioninbox.RecordResultSkipped
	counterResolveExpired  = "resolve:" + mentioninbox.ResolutionExpired
	counterResolveRecent   = "resolve:" + mentioninbox.ResolutionRecentReturn
	counterClaimEmpty      = "claim:" + mentioninbox.ClaimResultEmpty
	counterClaimCreated    = "claim:" + mentioninbox.ClaimResultCreated
	counterClaimActive     = "claim:" + mentioninbox.ClaimResultActiveExists
	counterPolicyUser      = "policy:" + mentioninbox.PolicyPhaseAdmission + ":" + mentioninbox.PolicyScopeUser
)

type admissionCounterRecorder struct {
	counts map[string]int
}

func (recorder *admissionCounterRecorder) ObserveMentionInboxRecord(result string, count int) {
	recorder.counts["record:"+result] += count
}

func (recorder *admissionCounterRecorder) ObserveMentionInboxResolve(reason string, count int) {
	recorder.counts["resolve:"+reason] += count
}

func (recorder *admissionCounterRecorder) ObserveMentionDigestClaim(result string) {
	recorder.counts["claim:"+result]++
}

func (recorder *admissionCounterRecorder) ObserveMentionInboxPolicyBlock(phase, scope string, count int) {
	recorder.counts["policy:"+phase+":"+scope] += count
}

type admissionItemRow struct {
	SourceMessageID string
	TargetUserID    string
	State           string
	Reason          string
	Claimed         bool
}

type admissionClaimRow struct {
	ReturnMessageID string
	TargetUserID    string
	State           string
	Remaining       int
}

type admissionCaseStep struct {
	name       string
	message    *webhook.Message
	admittedAt time.Time
	counters   map[string]int
	items      []admissionItemRow
	claims     []admissionClaimRow
}

func TestAdmissionRecorderKeepsRowsAndHookCountersPerAdmissionCase(t *testing.T) {
	db := newMentionInboxTestDB(t)
	metrics := &admissionCounterRecorder{counts: make(map[string]int)}
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{
		Enabled:         true,
		DisabledUserIDs: []string{"7001"},
		RecentWindow:    10 * time.Minute,
		Retention:       24 * time.Hour,
	}, metrics)
	returnedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	steps := admissionCaseSteps(returnedAt)

	for _, step := range steps {
		clear(metrics.counts)
		applyAdmission(t, db, recorder, step.message, step.admittedAt)

		if !maps.Equal(metrics.counts, step.counters) {
			t.Fatalf("%s: hook counters = %v, want %v", step.name, metrics.counts, step.counters)
		}

		assertAdmissionCaseRows(t, db, step.name, step.items, step.claims)
	}

	last := steps[len(steps)-1]

	clear(metrics.counts)
	applyAdmission(t, db, recorder, returnWebhook("return-second", "201", "9001"), returnedAt.Add(30*time.Minute))

	if want := map[string]int{counterClaimActive: 1}; !maps.Equal(metrics.counts, want) {
		t.Fatalf("return while claim is active: hook counters = %v, want %v", metrics.counts, want)
	}

	assertAdmissionCaseRows(t, db, "return while claim is active", last.items, last.claims)
}

var (
	caseFirstTarget  = admissionItemRow{SourceMessageID: "100", TargetUserID: "9001", State: mentioninbox.ItemStatePending}
	caseSecondTarget = admissionItemRow{SourceMessageID: "100", TargetUserID: "9002", State: mentioninbox.ItemStatePending}
	caseExpired      = admissionItemRow{SourceMessageID: "101", TargetUserID: "9001", State: mentioninbox.ItemStatePending}
	caseRecent       = admissionItemRow{SourceMessageID: "102", TargetUserID: "9001", State: mentioninbox.ItemStatePending}
	caseLate         = admissionItemRow{SourceMessageID: "103", TargetUserID: "9001", State: mentioninbox.ItemStatePending}

	caseClaimedFirstTarget = admissionItemRow{SourceMessageID: "100", TargetUserID: "9001", State: mentioninbox.ItemStateClaimed, Claimed: true}
	caseIgnoredExpired     = admissionItemRow{SourceMessageID: "101", TargetUserID: "9001", State: mentioninbox.ItemStateIgnored, Reason: mentioninbox.ResolutionExpired}
	caseIgnoredRecent      = admissionItemRow{SourceMessageID: "102", TargetUserID: "9001", State: mentioninbox.ItemStateIgnored, Reason: mentioninbox.ResolutionRecentReturn}
)

func admissionCaseSteps(returnedAt time.Time) []admissionCaseStep {
	return append(admissionCaptureSteps(returnedAt), admissionReturnSteps(returnedAt)...)
}

func admissionCaptureSteps(returnedAt time.Time) []admissionCaseStep {
	twoTargets := mentionWebhook("capture-two", "1", "100", "8001", "민수", "9001")

	twoTargets.JSON.Mentions = append(twoTargets.JSON.Mentions, webhook.WebhookMention{UserID: "9002"})

	return []admissionCaseStep{
		{
			name:       "opted-out sender without mention",
			message:    returnWebhook("plain-opted-out", "50", "7001"),
			admittedAt: returnedAt.Add(-3 * time.Hour),
			counters:   map[string]int{counterRecordSkipped: 1, counterPolicyUser: 1},
		},
		{
			name:       "two mentions",
			message:    twoTargets,
			admittedAt: returnedAt.Add(-2 * time.Hour),
			counters:   map[string]int{counterRecordStored: 2, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget},
		},
		{
			name:       "redelivered mentions",
			message:    twoTargets,
			admittedAt: returnedAt.Add(-2 * time.Hour),
			counters:   map[string]int{counterRecordDuplicate: 2, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget},
		},
		{
			name:       "mention older than retention",
			message:    mentionWebhook("capture-expired", "1", "101", "8002", "영희", "9001"),
			admittedAt: returnedAt.Add(-25 * time.Hour),
			counters:   map[string]int{counterRecordStored: 1, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget, caseExpired},
		},
		{
			name:       "mention inside recent window",
			message:    mentionWebhook("capture-recent", "1", "102", "8003", "철수", "9001"),
			admittedAt: returnedAt.Add(-5 * time.Minute),
			counters:   map[string]int{counterRecordStored: 1, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseFirstTarget, caseSecondTarget, caseExpired, caseRecent},
		},
	}
}

func admissionReturnSteps(returnedAt time.Time) []admissionCaseStep {
	activeClaim := []admissionClaimRow{{ReturnMessageID: "200", TargetUserID: "9001", State: mentioninbox.ClaimStatePreparing}}

	return []admissionCaseStep{
		{
			name:       "return with expired, recent and due items",
			message:    returnWebhook("return-first", "200", "9001"),
			admittedAt: returnedAt,
			counters:   map[string]int{counterResolveExpired: 1, counterResolveRecent: 1, counterClaimCreated: 1},
			items:      []admissionItemRow{caseClaimedFirstTarget, caseSecondTarget, caseIgnoredExpired, caseIgnoredRecent},
			claims:     activeClaim,
		},
		{
			name:       "mention while claim is active",
			message:    mentionWebhook("capture-late", "1", "103", "8004", "지수", "9001"),
			admittedAt: returnedAt.Add(time.Minute),
			counters:   map[string]int{counterRecordStored: 1, counterClaimEmpty: 1},
			items:      []admissionItemRow{caseClaimedFirstTarget, caseSecondTarget, caseIgnoredExpired, caseIgnoredRecent, caseLate},
			claims:     activeClaim,
		},
	}
}

func assertAdmissionCaseRows(t *testing.T, db *statedb.DB, name string, wantItems []admissionItemRow, wantClaims []admissionClaimRow) {
	t.Helper()

	itemRows, err := db.Reader().QueryContext(t.Context(), `
		SELECT source_message_id, target_user_id, state, COALESCE(resolution_reason, ''), claim_id IS NOT NULL
		FROM mention_inbox_items
		ORDER BY source_message_id, target_user_id`)
	if err != nil {
		t.Fatalf("%s: query mention inbox items: %v", name, err)
	}
	defer itemRows.Close()

	var items []admissionItemRow

	for itemRows.Next() {
		var item admissionItemRow

		if err = itemRows.Scan(&item.SourceMessageID, &item.TargetUserID, &item.State, &item.Reason, &item.Claimed); err != nil {
			t.Fatalf("%s: scan mention inbox item: %v", name, err)
		}

		items = append(items, item)
	}

	if err = itemRows.Err(); err != nil {
		t.Fatalf("%s: iterate mention inbox items: %v", name, err)
	}

	if !slices.Equal(items, wantItems) {
		t.Fatalf("%s: mention inbox items = %+v, want %+v", name, items, wantItems)
	}

	claimRows, err := db.Reader().QueryContext(t.Context(), `
		SELECT return_message_id, target_user_id, state, remaining_count
		FROM mention_digest_claims
		ORDER BY return_message_id`)
	if err != nil {
		t.Fatalf("%s: query mention digest claims: %v", name, err)
	}
	defer claimRows.Close()

	var claims []admissionClaimRow

	for claimRows.Next() {
		var claim admissionClaimRow

		if err := claimRows.Scan(&claim.ReturnMessageID, &claim.TargetUserID, &claim.State, &claim.Remaining); err != nil {
			t.Fatalf("%s: scan mention digest claim: %v", name, err)
		}

		claims = append(claims, claim)
	}

	if err := claimRows.Err(); err != nil {
		t.Fatalf("%s: iterate mention digest claims: %v", name, err)
	}

	if !slices.Equal(claims, wantClaims) {
		t.Fatalf("%s: mention digest claims = %+v, want %+v", name, claims, wantClaims)
	}
}

func TestAdmissionRecorderFailsWholeAdmissionWhenStatementFails(t *testing.T) {
	db := newMentionInboxTestDB(t)
	metrics := &admissionCounterRecorder{counts: make(map[string]int)}
	recorder := newAdmissionRecorder(t, mentioninbox.Policy{Enabled: true, Retention: testRetention}, metrics)
	admittedAt := time.Date(2026, time.July, 15, 12, 0, 0, 0, time.UTC)
	message := mentionWebhook("capture-blocked", "1", "100", "8001", "민수", "9001")

	statedbtest.Exec(t, db, `CREATE TRIGGER fail_mention_capture BEFORE INSERT ON mention_inbox_items
BEGIN
	SELECT RAISE(ABORT, 'injected mention capture failure');
END`)

	hook, err := recordAdmission(t, db, recorder, message, admittedAt)
	if hook != nil || err == nil || !strings.Contains(err.Error(), "injected mention capture failure") {
		t.Fatalf("RecordAdmission() = hook %t, error %v; want the injected statement failure", hook != nil, err)
	}

	assertAdmissionCaseRows(t, db, "failed admission", nil, nil)

	statedbtest.Exec(t, db, `DROP TRIGGER fail_mention_capture`)
	clear(metrics.counts)
	applyAdmission(t, db, recorder, message, admittedAt)

	if want := map[string]int{counterRecordStored: 1, counterClaimEmpty: 1}; !maps.Equal(metrics.counts, want) {
		t.Fatalf("admission after failure: hook counters = %v, want %v", metrics.counts, want)
	}
}
