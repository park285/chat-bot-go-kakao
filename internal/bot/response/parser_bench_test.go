package response

import "testing"

const benchLLMResponsePayload = `{"response_mode":"answer","answer_body":"닌텐도는 십자 키와 어깨 버튼을 대중화하며 현대 게임 컨트롤러의 표준을 정립했습니다. 이후 아날로그 스틱과 진동 기능이 더해지며 입력 정밀도가 크게 향상되었습니다.","search_status":"web_search_used","related_concepts":["십자 키","아날로그 스틱","진동 피드백"],"sources":[{"title":"컨트롤러의 역사","url":"https://example.com/controller-history"},{"title":"입력 장치 표준","url":"https://example.com/input-standards"}]}`

func BenchmarkLLMResponseParse(b *testing.B) {
	b.ReportAllocs()

	for b.Loop() {
		resp, meta, err := Parse(benchLLMResponsePayload)
		if err != nil {
			b.Fatalf("Parse() error = %v", err)
		}

		if meta.UsedFallback || resp.ResponseMode != ModeAnswer || resp.AnswerBody == "" {
			b.Fatalf("Parse() = %#v meta=%+v, want strict answer", resp, meta)
		}
	}
}
