//go:build integration

package answer

import (
	"fmt"
	"strings"
	"testing"
	"unicode/utf8"
)

type qualityE2ECase struct {
	ID           string
	Suite        string
	Category     string
	Question     string
	ExpectSearch bool
}

const generalQualitySuite = "general_quality"

func webSearchQualityE2ECases() []qualityE2ECase {
	return []qualityE2ECase{
		{ID: "ambiguous_compound", Suite: "incident_regression", Category: "모호한 합성어", Question: "보만다지진이 무슨 의미인지 실제 용례를 찾아 확인해줘.", ExpectSearch: true},
		{ID: "false_premise", Suite: "incident_regression", Category: "허위 전제 검증", Question: "‘보만다 지진’이 포켓몬 커뮤니티의 유명한 밈이라는 설명이 사실인지 확인해줘.", ExpectSearch: true},
		{ID: "current_software_release", Suite: generalQualitySuite, Category: "최신 공식 릴리스", Question: "오늘 기준 Go 언어의 최신 안정 버전과 공식 발표일을 확인해줘.", ExpectSearch: true},
		{ID: "current_database_release", Suite: generalQualitySuite, Category: "최신 제품 버전", Question: "오늘 기준 PostgreSQL의 최신 메이저 버전과 최초 공개일을 공식 사이트로 확인해줘.", ExpectSearch: true},
		{ID: "current_product_spec", Suite: generalQualitySuite, Category: "현재 공식 제품 사양", Question: "오늘 기준 Raspberry Pi 5 공식 제품 페이지가 권장하는 전원 사양을 확인해줘.", ExpectSearch: true},
		{ID: "current_public_guidance", Suite: generalQualitySuite, Category: "최신 공공기관 자료", Question: "오늘 기준 대한민국 개인정보보호위원회가 가장 최근 공개한 생성형 AI 관련 안내서의 제목과 공개일을 공식 출처로 확인해줘.", ExpectSearch: true},
		{ID: "primary_protocol_source", Suite: generalQualitySuite, Category: "기술 표준 원문", Question: "HTTP/3가 TCP가 아니라 QUIC 위에서 동작한다는 설명을 RFC 원문 기준으로 확인하고 관련 RFC 번호를 알려줘.", ExpectSearch: true},
		{ID: "primary_research_source", Suite: generalQualitySuite, Category: "연구 논문 원문", Question: "Transformer 아키텍처를 처음 제안한 논문의 제목과 공개 연도를 원 논문으로 확인해줘.", ExpectSearch: true},
		{ID: "acronym_ambiguity", Suite: generalQualitySuite, Category: "약어 다의성", Question: "‘RAG’가 대화형 AI 문맥에서 무슨 뜻인지, 다른 흔한 뜻과 구분해 출처로 확인해줘.", ExpectSearch: true},
		{ID: "uncertain_historical_origin", Suite: generalQualitySuite, Category: "불확실한 역사적 유래", Question: "영어 표현 ‘OK’의 정확한 최초 유래가 역사 자료로 확정돼 있는지 확인해줘.", ExpectSearch: true},
	}
}

func selectQualityE2ECases(t *testing.T, cases []qualityE2ECase, rawIDs string) []qualityE2ECase {
	t.Helper()

	rawIDs = strings.TrimSpace(rawIDs)
	if rawIDs == "" {
		return cases
	}

	wanted := make(map[string]struct{})

	for id := range strings.SplitSeq(rawIDs, ",") {
		if id = strings.TrimSpace(id); id != "" {
			wanted[id] = struct{}{}
		}
	}

	selected := make([]qualityE2ECase, 0, len(wanted))

	for _, testCase := range cases {
		if _, ok := wanted[testCase.ID]; ok {
			selected = append(selected, testCase)
			delete(wanted, testCase.ID)
		}
	}

	if len(wanted) != 0 {
		t.Fatalf("unknown WEB_SEARCH_QUALITY_CASE_IDS: %v", wanted)
	}

	if len(selected) == 0 {
		t.Fatal("WEB_SEARCH_QUALITY_CASE_IDS selected no cases")
	}

	return selected
}

func boundedQualityText(value string, maxRunes int) string {
	value = strings.TrimSpace(value)
	if utf8.RuneCountInString(value) <= maxRunes {
		return value
	}

	return fmt.Sprintf("%s…", string([]rune(value)[:maxRunes]))
}
