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

// search_status는 모델 입력이 아니므로 과거 prompt를 따른 응답에 남아 있어도 해석하지 않는다.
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

// strict 파싱에 실패한 응답에서 JSON 객체 후보를 추출해 다시 해석하던 salvage 경로는 30일 운영 로그의
// parse_recovered 0건(T18, 2026-09-26)을 근거로 삭제했다. 앞뒤에 산문이 붙은 응답은 복구하지 않고 오류로 끝낸다.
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

// TestParseResponseRejectsMixedProviderOutputWithoutResponseMode는 모델 이름과 관계없이 response_mode가 없는 응답을
// 채워 넣지 않고 거절하는지 고정한다. 이전에는 Claude 계열 모델에만 ModeAnswer를 기본값으로 넣었다.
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
