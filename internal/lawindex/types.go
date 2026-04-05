// Package lawindex는 korea-law-index-light 데이터를 파싱하고
// 쿼리를 법령명으로 해소하는 기능을 제공한다.
package lawindex

// DocInfo는 법령군의 마스터 인덱스 정보를 담는다.
type DocInfo struct {
	Name     string // API 호환 문서명 (띄어쓰기 포함, 예: "형법")
	Ministry string // 소관부처 (예: "법무부")
}

// Index는 파싱된 법률 인덱스 데이터를 담는다.
type Index struct {
	// Aliases는 정규화된 검색어를 법령군 slug 목록에 매핑한다.
	// 예: "형법" → ["형법"], "가폭법" → ["가정폭력범죄의처벌등에관한특례법"]
	Aliases map[string][]string

	// Signals는 라우트 신호 키워드를 법령군 slug 목록에 매핑한다.
	// 예: "사기" → ["형법", "형사소송법"]
	Signals map[string][]string

	// Master는 법령군 slug를 문서 정보에 매핑한다.
	// 예: "형법" → DocInfo{Name: "형법", Ministry: "법무부"}
	Master map[string]DocInfo
}
