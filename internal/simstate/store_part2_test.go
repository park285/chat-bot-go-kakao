//nolint:gocritic,gocyclo // store tests intentionally spell out field-level state contracts.
package simstate

import (
	"strings"
	"testing"
	"time"
)

func testState() SimState {
	now := time.Date(2026, time.March, 27, 10, 0, 0, 0, time.UTC)

	return SimState{
		Version: 1,
		Session: SessionMeta{
			Turn:       3,
			StartedAt:  now.Add(-time.Hour),
			UpdatedAt:  now,
			Terminal:   false,
			SaveHintAt: 20,
		},
		Protagonist: ProtagonistState{
			Name:           "카푸",
			Age:            "20",
			NativeLanguage: "Korean",
			Class:          "탐험가",
			Livelihood:     "상인",
			Skills:         "관찰, 협상",
			Limits:         "체력 부족",
		},
		World: WorldState{
			LocationName: "북쪽 항구",
			Latitude:     37.5,
			Longitude:    126.9,
			TimeText:     "새벽",
			Weather:      "안개",
			MoonPhase:    "초승달",
			Temperature:  "11C",
			EventName:    "입항",
			Progress:     "1장",
		},
		Narrative: NarrativeState{
			Summary:          []string{"항구에 도착했다."},
			Inventory:        []string{"지도", "나침반"},
			OpenThreads:      []string{"등대의 불빛"},
			Flags:            map[string]string{"harbor_open": "true"},
			Hope:             "등대를 찾는다",
			CriticalState:    "안정",
			LanguageMode:     "ko",
			AbsoluteLawShown: true,
		},
	}
}

func assertStateEqual(t *testing.T, got, want SimState) {
	t.Helper()

	if got.Version != want.Version {
		t.Fatalf("Version = %d, want %d", got.Version, want.Version)
	}

	if got.Session != want.Session {
		t.Fatalf("Session = %#v, want %#v", got.Session, want.Session)
	}

	if got.Protagonist != want.Protagonist {
		t.Fatalf("Protagonist = %#v, want %#v", got.Protagonist, want.Protagonist)
	}

	if got.World != want.World {
		t.Fatalf("World = %#v, want %#v", got.World, want.World)
	}

	if strings.Join(got.Narrative.Summary, "|") != strings.Join(want.Narrative.Summary, "|") {
		t.Fatalf("Narrative.Summary = %#v, want %#v", got.Narrative.Summary, want.Narrative.Summary)
	}

	if strings.Join(got.Narrative.Inventory, "|") != strings.Join(want.Narrative.Inventory, "|") {
		t.Fatalf("Narrative.Inventory = %#v, want %#v", got.Narrative.Inventory, want.Narrative.Inventory)
	}

	if strings.Join(got.Narrative.OpenThreads, "|") != strings.Join(want.Narrative.OpenThreads, "|") {
		t.Fatalf("Narrative.OpenThreads = %#v, want %#v", got.Narrative.OpenThreads, want.Narrative.OpenThreads)
	}

	if got.Narrative.Hope != want.Narrative.Hope ||
		got.Narrative.CriticalState != want.Narrative.CriticalState ||
		got.Narrative.LanguageMode != want.Narrative.LanguageMode ||
		got.Narrative.AbsoluteLawShown != want.Narrative.AbsoluteLawShown {
		t.Fatalf("Narrative = %#v, want %#v", got.Narrative, want.Narrative)
	}

	if len(got.Narrative.Flags) != len(want.Narrative.Flags) || got.Narrative.Flags["harbor_open"] != want.Narrative.Flags["harbor_open"] {
		t.Fatalf("Narrative.Flags = %#v, want %#v", got.Narrative.Flags, want.Narrative.Flags)
	}
}
