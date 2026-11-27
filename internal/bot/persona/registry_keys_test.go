package persona_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/prompt"
)

func TestNewRegistryRejectsUnexpectedPersonaKeys(t *testing.T) {
	t.Parallel()

	structuredDeveloper := repoStructuredDeveloper(t)

	tests := []struct {
		name    string
		yaml    string
		wantErr string
	}{
		{
			name:    "unknown persona id",
			yaml:    "persona:\n  default:\n    anchor: \"anchor\"\n  sosuke:\n    anchor: \"anchor\"\n  miku:\n    anchor: \"anchor\"\n  unknown:\n    anchor: \"anchor\"\n",
			wantErr: `persona keys = [default miku sosuke unknown], want [default miku sosuke]`,
		},
		{
			name:    "unknown persona field",
			yaml:    "persona:\n  default:\n    anchor: \"anchor\"\n  sosuke:\n    anchor: \"anchor\"\n    label: \"unused\"\n  miku:\n    anchor: \"anchor\"\n",
			wantErr: `persona "sosuke" keys = [anchor label], want [anchor]`,
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			store, err := prompt.NewStoreFromYAML(tt.yaml)
			if err != nil {
				t.Fatalf("NewStoreFromYAML() = %v, want nil", err)
			}

			gotErr := assertNewRegistryFails(t, store, structuredDeveloper)
			if !strings.Contains(gotErr, tt.wantErr) {
				t.Fatalf("NewRegistry(...) = %q, want an error containing %q", gotErr, tt.wantErr)
			}
		})
	}
}
