package factorio

import (
	"fmt"
	"io/fs"
	"os"
	"path/filepath"
	"strings"

	"gopkg.in/yaml.v3"
)

const markdownFrontmatterDelimiter = "---"

// MarkdownDoc은 커스텀 마크다운 문서 메타데이터를 표현한다.
type MarkdownDoc struct {
	Title    string
	Tags     []string
	Content  string
	FilePath string
}

type markdownFrontmatter struct {
	Title string   `yaml:"title"`
	Tags  []string `yaml:"tags"`
}

// LoadMarkdownDir은 디렉터리의 마크다운 문서를 읽어 메타데이터와 함께 반환한다.
func LoadMarkdownDir(dir string) ([]MarkdownDoc, error) {
	docs := make([]MarkdownDoc, 0)

	err := filepath.WalkDir(dir, func(path string, d fs.DirEntry, err error) error {
		if err != nil {
			return fmt.Errorf("walk markdown directory %s: %w", dir, err)
		}

		if shouldSkipMarkdownPath(path, d) {
			return nil
		}

		doc, readErr := loadMarkdownFile(dir, path)
		if readErr != nil {
			return fmt.Errorf("load markdown file %s: %w", path, readErr)
		}

		docs = append(docs, doc)

		return nil
	})
	if err != nil {
		return nil, fmt.Errorf("walk markdown docs %s: %w", dir, err)
	}

	return docs, nil
}

func shouldSkipMarkdownPath(path string, d fs.DirEntry) bool {
	if d.IsDir() {
		return true
	}

	if !strings.EqualFold(filepath.Ext(path), ".md") {
		return true
	}

	return strings.EqualFold(filepath.Base(path), "README.md")
}

func loadMarkdownFile(dir, path string) (MarkdownDoc, error) {
	// #nosec G304 -- filepath.WalkDir가 찾은 저장소 내부 파일만 읽는다.
	body, err := os.ReadFile(path)
	if err != nil {
		return MarkdownDoc{}, fmt.Errorf("read markdown file %s: %w", path, err)
	}

	relPath, err := filepath.Rel(dir, path)
	if err != nil {
		return MarkdownDoc{}, fmt.Errorf("compute markdown relative path %s: %w", path, err)
	}

	title, tags, content, err := parseMarkdownDoc(path, string(body))
	if err != nil {
		return MarkdownDoc{}, fmt.Errorf("parse markdown document %s: %w", path, err)
	}

	return MarkdownDoc{
		Title:    title,
		Tags:     tags,
		Content:  content,
		FilePath: filepath.ToSlash(relPath),
	}, nil
}

func parseMarkdownDoc(path, raw string) (title string, tags []string, body string, err error) { //nolint:nonamedreturns // gocritic unnamedResult 충돌 해소.
	frontmatter, content, hasFrontmatter := splitMarkdownFrontmatter(raw)
	if !hasFrontmatter {
		return strings.TrimSuffix(filepath.Base(path), filepath.Ext(path)), nil, strings.TrimSpace(raw), nil
	}

	meta, err := parseMarkdownFrontmatter(frontmatter)
	if err != nil {
		return "", nil, "", fmt.Errorf("parse markdown frontmatter %s: %w", path, err)
	}

	resolvedTitle := strings.TrimSpace(meta.Title)
	if resolvedTitle == "" {
		resolvedTitle = strings.TrimSuffix(filepath.Base(path), filepath.Ext(path))
	}

	return resolvedTitle, append([]string(nil), meta.Tags...), strings.TrimSpace(content), nil
}

func splitMarkdownFrontmatter(raw string) (front, body string, ok bool) { //nolint:nonamedreturns // gocritic unnamedResult 충돌 해소.
	if !strings.HasPrefix(raw, markdownFrontmatterDelimiter+"\n") {
		return "", raw, false
	}

	parts := strings.SplitN(raw, "\n"+markdownFrontmatterDelimiter+"\n", 2)
	if len(parts) != 2 {
		return "", raw, false
	}

	return strings.TrimPrefix(parts[0], markdownFrontmatterDelimiter+"\n"), parts[1], true
}

func parseMarkdownFrontmatter(raw string) (markdownFrontmatter, error) {
	var meta markdownFrontmatter

	if err := yaml.Unmarshal([]byte(raw), &meta); err != nil {
		return markdownFrontmatter{}, fmt.Errorf("unmarshal markdown frontmatter yaml: %w", err)
	}

	return meta, nil
}
