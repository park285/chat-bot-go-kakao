package hangang

import (
	"fmt"
	"math/rand/v2"
	"os"
	"path/filepath"

	"gopkg.in/yaml.v3"
)

// commentConfig는 YAML 구조 매핑.
type commentConfig struct {
	Common []string       `yaml:"common"`
	Ranges []commentRange `yaml:"ranges"`
}

// commentRange는 온도 구간 하나.
type commentRange struct {
	MinTemp  *float64 `yaml:"min_temp"`
	MaxTemp  *float64 `yaml:"max_temp"`
	Comments []string `yaml:"comments"`
}

// CommentPicker는 수온 기반 코멘트 선택기.
type CommentPicker struct {
	common []string
	ranges []commentRange
}

// NewCommentPickerFromYAML은 YAML 바이트에서 CommentPicker를 생성.
func NewCommentPickerFromYAML(data []byte) (*CommentPicker, error) {
	var cfg commentConfig
	if err := yaml.Unmarshal(data, &cfg); err != nil {
		return nil, fmt.Errorf("unmarshal hangang comments: %w", err)
	}

	return &CommentPicker{common: cfg.Common, ranges: cfg.Ranges}, nil
}

// NewCommentPickerFromPath는 파일 경로에서 CommentPicker를 생성.
func NewCommentPickerFromPath(path string) (*CommentPicker, error) {
	data, err := os.ReadFile(filepath.Clean(path))
	if err != nil {
		return nil, fmt.Errorf("read hangang comments file: %w", err)
	}

	picker, err := NewCommentPickerFromYAML(data)
	if err != nil {
		return nil, fmt.Errorf("load hangang comments from path: %w", err)
	}

	return picker, nil
}

// Pick은 수온에 맞는 코멘트를 랜덤 선택.
func (p *CommentPicker) Pick(temp float64) string {
	return p.PickWith(temp, nil)
}

// PickWith은 지정된 RNG로 코멘트 선택한다.
func (p *CommentPicker) PickWith(temp float64, rng *rand.Rand) string {
	pool := p.buildPool(temp)
	if len(pool) == 0 {
		return ""
	}

	if rng == nil {
		return pool[rand.IntN(len(pool))] //nolint:gosec // Feature requires lightweight non-cryptographic random comment selection.
	}

	return pool[rng.IntN(len(pool))]
}

func (p *CommentPicker) buildPool(temp float64) []string {
	var matched []string

	for _, r := range p.ranges {
		if r.contains(temp) {
			matched = r.Comments

			break
		}
	}

	if len(matched) == 0 {
		return p.common
	}

	pool := make([]string, len(matched)+len(p.common))
	copy(pool, matched)
	copy(pool[len(matched):], p.common)

	return pool
}

func (r commentRange) contains(temp float64) bool {
	if r.MinTemp != nil && temp < *r.MinTemp {
		return false
	}

	if r.MaxTemp != nil && temp >= *r.MaxTemp {
		return false
	}

	return true
}
