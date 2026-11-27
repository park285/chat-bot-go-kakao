package userprefs

import (
	"database/sql"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/statedb"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/statedbtest"
)

const personaSosuke = "sosuke"

func newPersonaTestStore(t *testing.T) (*Store, *statedb.DB) {
	t.Helper()

	db := statedbtest.Open(t)

	return NewStore(db), db
}

func TestPersonaIDRoundTripIntegration(t *testing.T) {
	store, _ := newPersonaTestStore(t)
	ctx := t.Context()

	initial, initialErr := personaIDOf(ctx, store, "user-1")
	if initialErr != nil || initial != "" {
		t.Fatalf("PersonaID(unset) = %q, %v; want %q, nil", initial, initialErr, "")
	}

	cases := []struct {
		name  string
		write string
		want  string
	}{
		{name: "select persona", write: personaSosuke, want: personaSosuke},
		{name: "switch persona", write: "miku", want: "miku"},
		{name: "trim surrounding space", write: "  sosuke\t", want: personaSosuke},
		{name: "reset to default", write: "", want: ""},
	}

	for _, tc := range cases {
		t.Run(tc.name, func(t *testing.T) {
			if setErr := store.SetPersonaID(ctx, "user-1", tc.write); setErr != nil {
				t.Fatalf("SetPersonaID(%q) error = %v", tc.write, setErr)
			}

			got, getErr := personaIDOf(ctx, store, "user-1")
			if getErr != nil {
				t.Fatalf("PersonaID() error = %v", getErr)
			}

			if got != tc.want {
				t.Fatalf("PersonaID() = %q, want %q", got, tc.want)
			}
		})
	}
}

func TestPersonaAndThreadPreferencesDoNotOverwriteEachOtherIntegration(t *testing.T) {
	store, _ := newPersonaTestStore(t)
	ctx := t.Context()

	if setErr := store.SetThreadRepliesEnabled(ctx, "user-1", false); setErr != nil {
		t.Fatalf("SetThreadRepliesEnabled() error = %v", setErr)
	}

	if setErr := store.SetPersonaID(ctx, "user-1", "miku"); setErr != nil {
		t.Fatalf("SetPersonaID() error = %v", setErr)
	}

	enabled, enabledErr := threadRepliesOf(ctx, store, "user-1")
	if enabledErr != nil || enabled {
		t.Fatalf("ThreadRepliesEnabled() = %v, %v; want false, nil", enabled, enabledErr)
	}

	if setErr := store.SetThreadRepliesEnabled(ctx, "user-1", true); setErr != nil {
		t.Fatalf("SetThreadRepliesEnabled() error = %v", setErr)
	}

	persona, personaErr := personaIDOf(ctx, store, "user-1")
	if personaErr != nil || persona != "miku" {
		t.Fatalf("PersonaID() = %q, %v; want %q, nil", persona, personaErr, "miku")
	}
}

func TestPersonaAccessorsRejectBlankUserIntegration(t *testing.T) {
	store, _ := newPersonaTestStore(t)
	ctx := t.Context()

	persona, personaErr := personaIDOf(ctx, store, " \t ")
	if personaErr != nil || persona != "" {
		t.Fatalf("PersonaID(blank) = %q, %v; want %q, nil", persona, personaErr, "")
	}

	if setErr := store.SetPersonaID(ctx, " \t ", personaSosuke); setErr == nil {
		t.Fatal("SetPersonaID(blank) error = nil, want rejection")
	}
}

func TestPersonaColumnContractAfterMigrationIntegration(t *testing.T) {
	_, db := newPersonaTestStore(t)

	var (
		columnType    string
		notNull       bool
		columnDefault sql.NullString
	)

	row := db.Reader().QueryRowContext(t.Context(),
		"SELECT type, \"notnull\", dflt_value FROM pragma_table_info('user_preferences') WHERE name = 'persona_id'")
	if err := row.Scan(&columnType, &notNull, &columnDefault); err != nil {
		t.Fatalf("scan user_preferences.persona_id contract: %v", err)
	}

	if columnType != "TEXT" || !notNull {
		t.Fatalf("persona_id column = (%s, notnull=%v), want (TEXT, true)", columnType, notNull)
	}

	if !columnDefault.Valid || columnDefault.String != "''" {
		t.Fatalf("persona_id column default = %#v, want %q", columnDefault, "''")
	}
}
