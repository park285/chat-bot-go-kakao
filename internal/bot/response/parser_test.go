package response

import "testing"

func TestParseResponseStrictJSON(t *testing.T) {
	t.Parallel()

	got, meta, err := Parse(`{"response_mode":"answer","answer_body":"본문","search_status":"web_search_used","related_concepts":["개념"],"sources":[{"title":"출처","url":"https://example.com"}]}`)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if meta.UsedFallback {
		t.Fatal("Parse() UsedFallback = true, want false")
	}

	if got.ResponseMode != ModeAnswer || got.AnswerBody != "본문" || got.SearchStatus != SearchStatusWebSearchUsed {
		t.Fatalf("Parse() = %#v", got)
	}
}

func TestParseResponseFallsBackToEmbeddedJSONObject(t *testing.T) {
	t.Parallel()

	raw := "Here is the JSON:\n```json\n{\"response_mode\":\"answer\",\"answer_body\":\"본문\",\"search_status\":\"not_applicable\",\"related_concepts\":[],\"sources\":[]}\n```"

	got, meta, err := Parse(raw)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if !meta.UsedFallback {
		t.Fatal("Parse() UsedFallback = false, want true")
	}

	if got.AnswerBody != "본문" || got.SearchStatus != SearchStatusNotApplicable {
		t.Fatalf("Parse() = %#v", got)
	}
}

func TestParseResponseFallsBackWhenTrailingProseContainsExtraBrace(t *testing.T) {
	t.Parallel()

	raw := "{\"response_mode\":\"answer\",\"answer_body\":\"본문\",\"search_status\":\"not_applicable\",\"related_concepts\":[],\"sources\":[]}\n추가 설명 }"

	got, meta, err := Parse(raw)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if !meta.UsedFallback {
		t.Fatal("Parse() UsedFallback = false, want true")
	}

	if got.AnswerBody != "본문" {
		t.Fatalf("Parse() = %#v", got)
	}
}

func TestParseResponseRejectsInvalidPayload(t *testing.T) {
	t.Parallel()

	if _, _, err := Parse(`{"response_mode":"answer","answer_body":"","search_status":"not_applicable","related_concepts":[],"sources":[]}`); err == nil {
		t.Fatal("Parse() error = nil, want validation error")
	}
}
