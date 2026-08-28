package mentioninbox

import (
	"testing"

	"github.com/park285/iris-client-go/v2/webhook"
)

func TestNormalizeAdmissionUsesObservedThreadOnlyForThreadScope(t *testing.T) {
	t.Parallel()

	rootThreadID := "100"
	invalidThreadID := "invalid"
	rootScope := 1
	threadScope := 2
	sharedScope := 3
	zeroScope := 0
	negativeScope := -1

	tests := []struct {
		name            string
		threadID        *string
		threadScope     *int
		sourceID        string
		wantID          string
		wantValid       bool
		wantSourceScope int
		wantSourceID    string
	}{
		{name: "missing scope falls back to source", threadID: &rootThreadID, sourceID: "200", wantID: "200", wantValid: true, wantSourceScope: 1},
		{name: "negative scope falls back to source", threadID: &rootThreadID, threadScope: &negativeScope, sourceID: "200", wantID: "200", wantValid: true, wantSourceScope: 1},
		{name: "zero scope falls back to source", threadID: &rootThreadID, threadScope: &zeroScope, sourceID: "200", wantID: "200", wantValid: true, wantSourceScope: 1},
		{name: "room scope falls back to source", threadID: &rootThreadID, threadScope: &rootScope, sourceID: "200", wantID: "200", wantValid: true, wantSourceScope: 1},
		{name: "thread scope uses observed thread", threadID: &rootThreadID, threadScope: &threadScope, sourceID: "200", wantID: "100", wantValid: true, wantSourceScope: 2, wantSourceID: "100"},
		{name: "shared scope uses observed thread", threadID: &rootThreadID, threadScope: &sharedScope, sourceID: "200", wantID: "100", wantValid: true, wantSourceScope: 3, wantSourceID: "100"},
		{name: "room scope requires valid source", threadID: &rootThreadID, threadScope: &rootScope, wantSourceScope: 1},
		{name: "thread scope requires observed thread", threadScope: &threadScope, sourceID: "200"},
		{name: "thread scope rejects invalid observed thread", threadID: &invalidThreadID, threadScope: &threadScope, sourceID: "200"},
	}

	for _, test := range tests {
		t.Run(test.name, func(t *testing.T) {
			t.Parallel()

			input := normalizeAdmission(&webhook.Message{JSON: &webhook.MessageJSON{
				ChatID:      "1",
				ChatLogID:   test.sourceID,
				UserID:      "300",
				ThreadID:    test.threadID,
				ThreadScope: test.threadScope,
			}})
			if input.replyThreadID != test.wantID || input.validThread != test.wantValid {
				t.Fatalf("reply target = (%q, %v), want (%q, %v)", input.replyThreadID, input.validThread, test.wantID, test.wantValid)
			}

			if input.sourceThreadScope != test.wantSourceScope || input.sourceThreadID != test.wantSourceID {
				t.Fatalf(
					"source context = (%d, %q), want (%d, %q)",
					input.sourceThreadScope,
					input.sourceThreadID,
					test.wantSourceScope,
					test.wantSourceID,
				)
			}
		})
	}
}

func TestNormalizeAdmissionAcceptsOnlyChatBotGoRoutes(t *testing.T) {
	t.Parallel()

	for _, test := range []struct {
		route string
		want  bool
	}{
		{route: "", want: true},
		{route: "chatbotgo", want: true},
		{route: "chatbotgo-observer", want: true},
		{route: "hololive", want: false},
	} {
		input := normalizeAdmission(&webhook.Message{JSON: &webhook.MessageJSON{
			Route:     test.route,
			ChatID:    "1",
			ChatLogID: "2",
			UserID:    "3",
		}})
		if input.validRoute != test.want {
			t.Fatalf("route %q valid = %v, want %v", test.route, input.validRoute, test.want)
		}
	}
}
