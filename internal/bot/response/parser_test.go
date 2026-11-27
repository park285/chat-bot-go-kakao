package response

import "testing"

func TestParseResponseStrictJSON(t *testing.T) {
	t.Parallel()

	got, err := Parse(`{"response_mode":"answer","answer_body":"본문","sources":[{"title":"출처","url":"https://example.com"}]}`)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if got.ResponseMode != ModeAnswer || got.AnswerBody != "본문" || len(got.Sources) != 1 {
		t.Fatalf("Parse() = %#v", got)
	}
}

func TestParseIgnoresModelSearchStatus(t *testing.T) {
	t.Parallel()

	for _, status := range []string{"web_search_used", "not_applicable", "searched", "invalid"} {
		got, err := Parse(`{"response_mode":"answer","answer_body":"본문","search_status":"` + status + `","sources":[]}`)
		if err != nil {
			t.Fatalf("Parse(search_status=%q) error = %v", status, err)
		}

		if got.SearchStatus != "" {
			t.Fatalf("Parse(search_status=%q) SearchStatus = %q, want application-owned empty value", status, got.SearchStatus)
		}
	}
}

func TestParseCannotClaimNativeVideoEvidence(t *testing.T) {
	t.Parallel()

	for _, key := range []string{"input_video_urls", "InputVideoURLs"} {
		got, err := Parse(`{"response_mode":"answer","answer_body":"Video claim.","sources":[],"` + key + `":["https://www.youtube.com/watch?v=J-uSa6gguww"]}`)
		if err != nil {
			t.Fatal(err)
		}

		if len(got.InputVideoURLs) != 0 {
			t.Fatalf("model field %q injected native input evidence: %+v", key, got)
		}
	}
}

func TestParseIgnoresLegacyRelatedConceptsKey(t *testing.T) {
	t.Parallel()

	got, err := Parse(`{"response_mode":"answer","answer_body":"본문","related_concepts":["과거 저장 응답의 잔존 키"],"sources":[]}`)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if got.AnswerBody != "본문" {
		t.Fatalf("Parse() = %#v", got)
	}
}

func TestParseDropsInternalActiveStanceField(t *testing.T) {
	t.Parallel()

	got, err := Parse(`{"active_stance":"비공개 내면 판단","response_mode":"answer","answer_body":"사용자에게만 보이는 본문","artifact":null,"sources":[]}`)
	if err != nil {
		t.Fatalf("Parse() error = %v", err)
	}

	if got.ResponseMode != ModeAnswer || got.AnswerBody != "사용자에게만 보이는 본문" {
		t.Fatalf("Parse() = %#v", got)
	}
}

func TestParseResponseRejectsProseAroundJSONObject(t *testing.T) {
	t.Parallel()

	for name, raw := range map[string]string{
		"fenced":         "Here is the JSON:\n```json\n{\"response_mode\":\"answer\",\"answer_body\":\"본문\",\"sources\":[]}\n```",
		"trailing_brace": "{\"response_mode\":\"answer\",\"answer_body\":\"본문\",\"sources\":[]}\n추가 설명 }",
	} {
		if _, err := Parse(raw); err == nil {
			t.Fatalf("Parse(%s) error = nil, want strict JSON error", name)
		}
	}
}

func TestParseResponseRejectsMixedProviderOutputWithoutResponseMode(t *testing.T) {
	t.Parallel()

	raw := "{\"tool_name\":\"web_search\",\"query\":\"닌텐도 게임 컨트롤러 역사 혁신 현대 컨트롤러 기원\"}\n<result>\nBased on search results, I can now provide a comprehensive answer.\n</result>\n\n{\"answer_body\":\"핵심은 닌텐도가 현대 컨트롤러 요소를 대중화했다는 점입니다.\",\"sources\":[]}"

	if _, err := Parse(raw); err == nil {
		t.Fatal("Parse() error = nil, want response_mode validation error")
	}
}

func TestParseResponseRejectsInvalidPayload(t *testing.T) {
	t.Parallel()

	if _, err := Parse(`{"response_mode":"answer","answer_body":"","sources":[]}`); err == nil {
		t.Fatal("Parse() error = nil, want validation error")
	}
}
