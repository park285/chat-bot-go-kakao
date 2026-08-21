// Package websearch는 답변 생성 전에 외부 검색 근거를 만드는 grounding 계약을 정의한다.
package websearch

import (
	"context"
	"strings"

	"github.com/kapu/chat-bot-go-kakao/internal/cliproxy"
)

const MaxSources = 4

const (
	GroundingStatusSucceeded = "succeeded"
	GroundingStatusNoSearch  = "no_search"
	GroundingStatusFailed    = "failed"
)

// Result는 한 번의 grounding 호출이 만든 근거 요약과 출처다. Brief는 untrusted 데이터로 취급한다.
type Result struct {
	Brief          string
	Sources        []cliproxy.Citation
	SearchRequests int
}

type Grounder interface {
	Ground(ctx context.Context, query string) (Result, error)
}

func (r Result) Searched() bool {
	return r.SearchRequests > 0 && strings.TrimSpace(r.Brief) != ""
}

// Normalized는 https 출처만 남기고 중복을 제거한 뒤 MaxSources 개로 자른다.
func (r Result) Normalized() Result {
	out := Result{
		Brief:          strings.TrimSpace(r.Brief),
		SearchRequests: max(r.SearchRequests, 0),
	}

	seen := make(map[string]struct{}, len(r.Sources))

	for _, source := range r.Sources {
		sourceURL := strings.TrimSpace(source.URL)
		if !strings.HasPrefix(strings.ToLower(sourceURL), "https://") {
			continue
		}

		key := strings.ToLower(sourceURL)
		if _, exists := seen[key]; exists {
			continue
		}

		seen[key] = struct{}{}

		out.Sources = append(out.Sources, cliproxy.Citation{Title: strings.TrimSpace(source.Title), URL: sourceURL})

		if len(out.Sources) == MaxSources {
			break
		}
	}

	return out
}
