package analytics

import (
	"encoding/json/jsontext"
	jsonv2 "encoding/json/v2"
	"errors"
	"os"
	"reflect"
	"testing"
	"time"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

func TestReadMatchesPostgresFixture(t *testing.T) {
	db := statedbtest.Open(t)

	for _, o := range readFixtureObservations() {
		statedbtest.Exec(t, db, `INSERT INTO admin_ai_observations (
    id, provider, model, operation, started_at, duration_ms, outcome, usage_reported,
    input_tokens, output_tokens, cached_input_tokens, cache_write_tokens, reasoning_output_tokens,
    estimated_cost_nanousd, cost_complete, price_version, search_requests
) VALUES (?1, ?2, ?3, ?4, ?5, ?6, ?7, ?8, ?9, ?10, ?11, ?12, ?13, ?14, ?15, ?16, ?17)`,
			o.id, o.provider, o.model, o.operation, o.startedAt, o.durationMS, o.outcome, o.reported,
			o.input, o.output, o.cachedInput, o.cacheWrite, o.reasoning, o.cost, o.complete, o.priceVersion, o.search)
	}

	raw, err := os.ReadFile("testdata/read_postgres_fixture.json")
	if err != nil {
		t.Fatal(err)
	}

	var fixtures map[string]jsontext.Value

	if err := jsonv2.Unmarshal(raw, &fixtures); err != nil {
		t.Fatal(err)
	}

	cases := readFixtureCases()
	if len(fixtures) != len(cases) {
		t.Fatalf("fixture cases = %d, want %d", len(fixtures), len(cases))
	}

	repo := NewRepository(db, nil)

	for _, c := range cases {
		t.Run(c.name, func(t *testing.T) {
			var want Snapshot

			if err := jsonv2.Unmarshal(fixtures[c.name], &want, jsonv2.RejectUnknownMembers(true)); err != nil {
				t.Fatal(err)
			}

			got, err := repo.read(t.Context(), time.UnixMilli(c.from), time.UnixMilli(c.to), time.Duration(c.bucketSeconds)*time.Second, readFixturePrices())
			if err != nil {
				t.Fatal(err)
			}

			if !reflect.DeepEqual(got, want) {
				gotJSON, gotErr := jsonv2.Marshal(got, jsontext.Multiline(true))
				wantJSON, wantErr := jsonv2.Marshal(want, jsontext.Multiline(true))
				t.Fatalf("snapshot differs from PostgreSQL output (%v)\ngot:  %s\nwant: %s", errors.Join(gotErr, wantErr), gotJSON, wantJSON)
			}
		})
	}
}
