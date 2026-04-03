package beopmang

import "fmt"

// APIError는 법망 API의 비정상 응답을 나타낸다.
type APIError struct {
	StatusCode int
	Body       string
}

// Error는 오류 문자열을 반환한다.
func (e *APIError) Error() string {
	if e.Body != "" {
		return fmt.Sprintf("beopmang api: status %d: %s", e.StatusCode, e.Body)
	}

	return fmt.Sprintf("beopmang api: status %d", e.StatusCode)
}

// SearchResult는 법망 법령 검색 결과 한 건을 나타낸다.
type SearchResult struct {
	LawID        string `json:"law_id"`
	LawName      string `json:"law_name"`
	LawType      string `json:"law_type"`
	Active       bool   `json:"active"`
	Purpose      string `json:"purpose"`
	ArticleCount int    `json:"article_count"`
}

// Article은 법령 조문 한 건을 나타낸다.
type Article struct {
	LawID    string  `json:"law_id"`
	LawName  string  `json:"law_name"`
	Label    string  `json:"label"`
	Title    *string `json:"title"`
	Content  string  `json:"content"`
	FullText string  `json:"full_text"`
	Path     string  `json:"path"`
}

// GetLawOptions는 법령 조문 조회 옵션을 나타낸다.
type GetLawOptions struct {
	LawID   string
	Name    string
	Article string
	Depth   int
	Grep    string
}

// CaseSearchResult는 판례 검색 결과 한 건을 나타낸다.
type CaseSearchResult struct {
	PrecID       string  `json:"prec_id"`
	CaseNo       string  `json:"case_no"`
	CaseName     string  `json:"case_name"`
	Summary      string  `json:"summary"`
	DecisionDate string  `json:"decision_date"`
	Similarity   float64 `json:"similarity,omitempty"`
}

// CaseDetail은 판례 상세 정보를 나타낸다.
type CaseDetail struct {
	PrecID       string `json:"prec_id"`
	CaseNo       string `json:"case_no"`
	CaseName     string `json:"case_name"`
	DecisionDate string `json:"decision_date"`
	Court        string `json:"court"`
	CaseType     string `json:"case_type"`
	DecisionType string `json:"decision_type"`
	Summary      string `json:"summary"`
	Reasoning    string `json:"reasoning"`
	RefArticles  string `json:"ref_articles"`
	RefCases     string `json:"ref_cases"`
}

// SearchCasesOptions는 판례 검색 옵션을 나타낸다.
type SearchCasesOptions struct {
	Query   string
	LawID   string
	Article string
	Mode    string
}

// OverviewOptions는 법령 종합 조회(overview) 옵션을 나타낸다.
type OverviewOptions struct {
	LawID string
	Name  string
	Query string
}

// OverviewResult는 법령 종합 조회 결과를 나타낸다.
type OverviewResult struct {
	LawID        string             `json:"law_id"`
	LawName      string             `json:"law_name"`
	LawType      string             `json:"law_type"`
	ArticleCount int                `json:"article_count"`
	TopArticles  []OverviewArticle  `json:"top_articles"`
	TopCases     []CaseSearchResult `json:"top_cases"`
	CaseTotal    int                `json:"case_total"`
}

// OverviewArticle은 overview에서 반환되는 주요 조문 요약이다.
type OverviewArticle struct {
	Label   string `json:"label"`
	Snippet string `json:"snippet"`
}
