package lawindex

import (
	"testing"

	"github.com/stretchr/testify/assert"
)

func TestTrimPostposition(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name string
		word string
		want string
	}{
		{name: "strips suffix euro", word: "기관으로", want: "기관"},
		{name: "strips suffix ege", word: "시민에게", want: "시민"},
		{name: "strips suffix eseo", word: "법원에서", want: "법원"},
		{name: "strips suffix hante", word: "상대방한테", want: "상대방"},
		{name: "strips suffix kkeseo", word: "원장께서", want: "원장"},
		{name: "strips suffix gwa", word: "판결과", want: "판결"},
		{name: "strips suffix wa", word: "사례와", want: "사례"},
		{name: "strips suffix eun", word: "조문은", want: "조문"},
		{name: "strips suffix neun", word: "판례는", want: "판례"},
		{name: "strips suffix i", word: "쟁점이", want: "쟁점"},
		{name: "strips suffix ga", word: "사례가", want: "사례"},
		{name: "strips suffix eul", word: "규정을", want: "규정"},
		{name: "strips suffix reul", word: "질의를", want: "질의"},
		{name: "strips suffix ui", word: "국가의", want: "국가"},
		{name: "strips suffix do", word: "판례도", want: "판례"},
		{name: "strips suffix man", word: "사안만", want: "사안"},
		{name: "strips suffix e", word: "국가에", want: "국가"},
		{name: "strips repeated suffixes", word: "기관에게는", want: "기관"},
		{name: "strips repeated particles", word: "판결과도", want: "판결"},
		{name: "strips repeated location particles", word: "국가에만", want: "국가"},
		{name: "leaves unsupported ending", word: "기관에게서", want: "기관에게서"},
		{name: "leaves unsupported compound ending", word: "사안으로서", want: "사안으로서"},
		{name: "leaves word without suffix", word: "판례", want: "판례"},
		{name: "keeps original when stem would be one rune", word: "집에", want: "집에"},
		{name: "stops repeated trimming before one-rune stem", word: "법에만", want: "법에"},
		{name: "empty word stays empty", word: "", want: ""},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.want, trimPostposition(tt.word))
		})
	}
}

func TestNormalizeLookupWords(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		words []string
		want  []string
	}{
		{
			name:  "trims punctuation and repeated postpositions",
			words: []string{`"판결과도"`, "기관에게는?", "(조문에만)", "범주"},
			want:  []string{"판결", "기관", "조문", "범주"},
		},
		{
			name:  "drops punctuation only tokens",
			words: []string{"...", `""`, "??", "판례는"},
			want:  []string{"판례"},
		},
		{
			name:  "keeps unsupported endings after punctuation trim",
			words: []string{"기관에게서,", "사안으로서."},
			want:  []string{"기관에게서", "사안으로서"},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.want, normalizeLookupWords(tt.words))
		})
	}
}

//nolint:funlen,maintidx // 별칭/신호 우선순위 시나리오를 한 테스트 표에 모으는 편이 의도를 드러낸다.
func TestResolve(t *testing.T) {
	t.Parallel()

	index := &Index{
		Aliases: map[string][]string{
			"형법":              {"형법"},
			testLawCivilProc:  {testLawCivilProc},
			testLawCivilExec:  {testLawCivilExec},
			testLawInsurance:  {testLawInsurance},
			testLawHealthIns:  {testLawHealthIns},
			testLawPension:    {testLawPension},
			testLawLabor:      {testLawLabor},
			testLawIndustrial: {testLawIndustrial},
			testLawDomestic:   {"가정폭력범죄의처벌등에관한특례법"},
			"사기":              {"없는슬러그"},
			"초과":              {"형법", testLawCrimProc, testLawComms, "민법"},
		},
		Signals: map[string][]string{
			"사기":  {"형법", testLawCrimProc, testLawComms},
			"추가":  {"민법"},
			"쟁점":  {"민법"},
			"소송":  {testLawCivilProc},
			"집행":  {testLawCivilExec},
			"보험":  {testLawInsurance, testLawHealthIns},
			"연금":  {testLawPension},
			"노동":  {testLawLabor},
			"산재":  {testLawIndustrial},
			"공무원": {testLawCivilServ, testLawLocalCivServ},
		},
		Master: map[string]DocInfo{
			"형법":              {Name: "형법", Ministry: testMinistry},
			testLawCivilProc:  {Name: testLawCivilProc, Ministry: testMinistry},
			testLawCivilExec:  {Name: testLawCivilExec, Ministry: testMinistry},
			testLawInsurance:  {Name: testLawInsurance, Ministry: "금융위원회"},
			testLawHealthIns:  {Name: testLawHealthIns, Ministry: "보건복지부"},
			testLawPension:    {Name: testLawPension, Ministry: "보건복지부"},
			testLawLabor:      {Name: testLawLabor, Ministry: "고용노동부"},
			testLawIndustrial: {Name: testLawIndustrial, Ministry: "고용노동부"},
			"가정폭력범죄의처벌등에관한특례법": {Name: testLawDomestic, Ministry: testMinistry},
			testLawCrimProc: {Name: testLawCrimProc, Ministry: testMinistry},
			testLawComms:    {Name: testLawComms, Ministry: "과학기술정보통신부"},
			"민법":            {Name: "민법", Ministry: testMinistry},
			testLawMilitary: {Name: testLawMilitary, Ministry: "국방부"},
			"군무원의구분변경에따른전직임용등에관한특례규정": {Name: "군무원의 구분 변경에 따른 전직임용 등에 관한 특례규정", Ministry: "국방부"},
			testLawCivilServ:    {Name: testLawCivilServ, Ministry: "인사혁신처"},
			testLawLocalCivServ: {Name: testLawLocalCivServ, Ministry: "행정안전부"},
		},
	}

	index.Aliases[testLawMilitary] = []string{testLawMilitary}
	index.Aliases["군무원의 구분 변경에 따른 전직임용 등에 관한 특례규정"] = []string{"군무원의구분변경에따른전직임용등에관한특례규정"}

	// 특금법: 실제 인덱스와 동일한 alias/master 구조
	index.Aliases["특정금융거래정보의보고및이용등에관한법률"] = []string{"특정금융거래정보의보고및이용등에관한법률"}
	index.Aliases["특정 금융거래정보의 보고 및 이용 등에 관한 법률"] = []string{"특정금융거래정보의보고및이용등에관한법률"}
	index.Master["특정금융거래정보의보고및이용등에관한법률"] = DocInfo{Name: "특정 금융거래정보의 보고 및 이용 등에 관한 법률", Ministry: "금융위원회"}

	resolver := NewResolver(index)
	tests := []struct {
		name  string
		query string
		want  []string
	}{
		{
			name:  "exact alias match",
			query: "형법",
			want:  []string{"형법"},
		},
		{
			name:  "alias with spaces",
			query: testLawDomestic,
			want:  []string{testLawDomestic},
		},
		{
			name:  "partial alias in query",
			query: "형법 제21조 정당방위",
			want:  []string{"형법"},
		},
		{
			name:  "signal match",
			query: "사기 피해",
			want:  []string{"형법", testLawCrimProc, testLawComms},
		},
		{
			name:  "alias priority over signal",
			query: "형법 사기",
			want:  []string{"형법"},
		},
		{
			name:  "no match",
			query: "날씨 어때",
			want:  nil,
		},
		{
			name:  "empty query",
			query: "",
			want:  nil,
		},
		{
			name:  "whitespace only query",
			query: "   \t\n ",
			want:  nil,
		},
		{
			name:  "slug exists in alias but not in master",
			query: "사기",
			want:  nil,
		},
		{
			name:  "max 3 results cap",
			query: "초과",
			want:  []string{"형법", testLawCrimProc, testLawComms},
		},
		{
			name:  "generic alias query survives punctuation and suffix trimming",
			query: `"민사소송법은?"`,
			want:  []string{testLawCivilProc},
		},
		{
			name:  "generic signal query uses normalized token",
			query: "쟁점은?",
			want:  []string{"민법"},
		},
		{
			name:  "generic multi law expansion for procedure domain",
			query: "소송과 집행 절차",
			want:  []string{testLawCivilProc, testLawCivilExec},
		},
		{
			name:  "generic multi law expansion for insurance and pension domain",
			query: "보험과 연금 범위",
			want:  []string{testLawInsurance, testLawHealthIns, testLawPension},
		},
		{
			name:  "generic multi law expansion with punctuation in labor domain",
			query: `"노동과" 산재 보상은?`,
			want:  []string{testLawLabor, testLawIndustrial},
		},
		{
			name:  "natural query expands military and public servant laws",
			query: "군무원과 공무원 범주 구분",
			want:  []string{testLawMilitary, testLawCivilServ, testLawLocalCivServ},
		},
		{
			name:  "punctuated query still resolves normalized tokens",
			query: `"군무원과도" 공무원에게는?`,
			want:  []string{testLawMilitary, testLawCivilServ, testLawLocalCivServ},
		},
		{
			name:  "long law name with trimmed postposition resolves via prefix fallback",
			query: "특정금융거래정보의 보고 및 이용 등에 관한 법률 의심거래보고 자금세탁행위",
			want:  []string{"특정 금융거래정보의 보고 및 이용 등에 관한 법률"},
		},
		{
			name:  "normalized alias enables sliding window match despite postposition trimming",
			query: "가정폭력범죄의 처벌 등에 관한 특례법 위반 사건",
			want:  []string{testLawDomestic},
		},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			assert.Equal(t, tt.want, resolver.Resolve(tt.query))
		})
	}
}
