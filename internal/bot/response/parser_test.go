package response

import "testing"

func TestParseResponseStrictJSON(t *testing.T) {
	t.Parallel()

	got, meta, err := Parse(`{"response_mode":"answer","answer_body":"본문","search_status":"web_search_used","sources":[{"title":"출처","url":"https://example.com"}]}`)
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

func TestParseIgnoresLegacyRelatedConceptsKey(t *testing.T) {
	t.Parallel()

	got, meta, err := Parse(`{"response_mode":"answer","answer_body":"본문","search_status":"not_applicable","related_concepts":["과거 저장 응답의 잔존 키"],"sources":[]}`)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if meta.UsedFallback {
		t.Fatal("Parse() UsedFallback = true, want false")
	}

	if got.AnswerBody != "본문" {
		t.Fatalf("Parse() = %#v", got)
	}
}

func TestParseResponseFallsBackToEmbeddedJSONObject(t *testing.T) {
	t.Parallel()

	raw := "Here is the JSON:\n```json\n{\"response_mode\":\"answer\",\"answer_body\":\"본문\",\"search_status\":\"not_applicable\",\"sources\":[]}\n```"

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

	raw := "{\"response_mode\":\"answer\",\"answer_body\":\"본문\",\"search_status\":\"not_applicable\",\"sources\":[]}\n추가 설명 }"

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

func TestParseResponseRecoversAssistantObjectFromMixedProviderOutput(t *testing.T) {
	t.Parallel()

	raw := "{\"tool_name\":\"web_search\",\"query\":\"닌텐도 게임 컨트롤러 역사 혁신 현대 컨트롤러 기원\"}\n<result>\nBased on search results, I can now provide a comprehensive answer.\n</result>\n\n{\"answer_body\":\"핵심은 닌텐도가 현대 컨트롤러 요소를 대중화했다는 점입니다.\",\"sources\":[],\"search_status\":\"searched\"}"

	got, meta, err := ParseForModel("claude-sonnet-4-6", raw)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if !meta.UsedFallback {
		t.Fatal("Parse() UsedFallback = false, want true")
	}

	if got.ResponseMode != ModeAnswer {
		t.Fatalf("ResponseMode = %q, want %q", got.ResponseMode, ModeAnswer)
	}

	if got.AnswerBody != "핵심은 닌텐도가 현대 컨트롤러 요소를 대중화했다는 점입니다." {
		t.Fatalf("AnswerBody = %q", got.AnswerBody)
	}

	if got.SearchStatus != SearchStatusWebSearchUsed {
		t.Fatalf("SearchStatus = %q, want %q", got.SearchStatus, SearchStatusWebSearchUsed)
	}
}

func TestParseResponseKeepsDefaultProfileStrictForMixedProviderOutput(t *testing.T) {
	t.Parallel()

	raw := "{\"tool_name\":\"web_search\",\"query\":\"닌텐도 게임 컨트롤러 역사 혁신 현대 컨트롤러 기원\"}\n<result>\nBased on search results, I can now provide a comprehensive answer.\n</result>\n\n{\"answer_body\":\"핵심은 닌텐도가 현대 컨트롤러 요소를 대중화했다는 점입니다.\",\"sources\":[],\"search_status\":\"searched\"}"

	if _, _, err := ParseForModel("gpt-5.4-mini", raw); err == nil {
		t.Fatal("ParseForModel() error = nil, want strict-profile validation error")
	}
}

func TestParseResponseRejectsInvalidPayload(t *testing.T) {
	t.Parallel()

	if _, _, err := Parse(`{"response_mode":"answer","answer_body":"","search_status":"not_applicable","sources":[]}`); err == nil {
		t.Fatal("Parse() error = nil, want validation error")
	}
}
