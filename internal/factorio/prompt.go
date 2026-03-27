package factorio

import (
	"sort"
	"strconv"
	"strings"
)

// BuildDocumentBlock는 검색 결과를 문서 블록 문자열로 조립한다.
func BuildDocumentBlock(results []SearchResult) string {
	if len(results) == 0 {
		return ""
	}

	groups, order := groupSearchResults(results)

	blocks := make([]string, 0, len(order))
	for _, sourceKey := range order {
		blocks = append(blocks, buildDocumentGroup(groups[sourceKey]))
	}

	return strings.Join(blocks, "\n\n")
}

type documentGroup struct {
	pageTitle string
	section   string
	chunks    []Chunk
}

func groupSearchResults(results []SearchResult) (map[string]*documentGroup, []string) { //nolint:gocritic // map과 slice 반환 조합에서 이름을 붙이면 가독성이 더 나빠진다.
	groups := make(map[string]*documentGroup, len(results))
	order := make([]string, 0, len(results))

	for idx := range results {
		result := &results[idx]

		groupKey := documentGroupKey(result, idx)
		if _, ok := groups[groupKey]; !ok {
			groups[groupKey] = &documentGroup{pageTitle: result.PageTitle, section: result.Section}
			order = append(order, groupKey)
		}

		groups[groupKey].chunks = append(groups[groupKey].chunks, result.Chunk)
	}

	return groups, order
}

func documentGroupKey(result *SearchResult, index int) string {
	if strings.TrimSpace(result.SourceKey) != "" {
		return result.SourceKey
	}

	return result.PageTitle + "\x00" + result.Section + "\x00" + strconv.Itoa(index)
}

func buildDocumentGroup(group *documentGroup) string {
	sort.SliceStable(group.chunks, func(i, j int) bool {
		return group.chunks[i].ChunkIndex < group.chunks[j].ChunkIndex
	})

	lines := make([]string, 0, len(group.chunks)+1)

	lines = append(lines, buildDocumentHeader(group.pageTitle, group.section))

	for idx := range group.chunks {
		lines = append(lines, group.chunks[idx].Content)
	}

	return strings.Join(lines, "\n")
}

func buildDocumentHeader(pageTitle, section string) string {
	if strings.TrimSpace(section) == "" {
		return "[문서: " + pageTitle + "]"
	}

	return "[문서: " + pageTitle + " - " + section + "]"
}
