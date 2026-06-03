// Package dbmigrate는 scripts/migrations에 임베드된 prod 스키마 마이그레이션 SQL을
// manifest.txt 순서대로 적용한다. 모든 DDL은 멱등(IF NOT EXISTS / DO 가드)이므로
// 재적용이 안전하다.
package dbmigrate

import (
	"bufio"
	"context"
	"database/sql"
	"fmt"
	"strings"

	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

const manifestName = "manifest.txt"

// Execer는 마이그레이션 SQL 실행에 필요한 최소 인터페이스다(*sql.DB가 충족).
type Execer interface {
	ExecContext(ctx context.Context, query string, args ...any) (sql.Result, error)
}

type options struct {
	only map[string]bool
}

// Option은 Apply 동작을 조정하는 함수형 옵션이다.
type Option func(*options)

// WithOnly는 지정한 파일명만 적용하도록 제한한다(테스트용 부분 적용).
func WithOnly(names ...string) Option {
	return func(o *options) {
		o.only = make(map[string]bool, len(names))
		for _, n := range names {
			o.only[n] = true
		}
	}
}

// Apply는 manifest 순서대로 임베드된 마이그레이션 SQL을 db에 적용한다.
func Apply(ctx context.Context, db Execer, opts ...Option) error {
	var cfg options

	for _, opt := range opts {
		opt(&cfg)
	}

	entries, err := Manifest()
	if err != nil {
		return fmt.Errorf("dbmigrate: %w", err)
	}

	for _, name := range entries {
		if cfg.only != nil && !cfg.only[name] {
			continue
		}

		sqlBytes, readErr := migrations.FS.ReadFile(name)
		if readErr != nil {
			return fmt.Errorf("dbmigrate: read %s: %w", name, readErr)
		}

		// 인자 없는 Exec는 pgx stdlib에서 simple query protocol로 전송되어
		// 한 파일 내 다중 statement(및 DO 블록)를 함께 실행한다.
		if _, execErr := db.ExecContext(ctx, string(sqlBytes)); execErr != nil {
			return fmt.Errorf("dbmigrate: exec %s: %w", name, execErr)
		}
	}

	return nil
}

// Manifest는 manifest.txt를 파싱해 적용 순서대로 .sql 파일명을 반환한다.
// 각 라인은 "NNN filename.sql" 형식이며 빈 줄과 '#' 주석은 무시한다.
func Manifest() ([]string, error) {
	f, err := migrations.FS.Open(manifestName)
	if err != nil {
		return nil, fmt.Errorf("open manifest: %w", err)
	}

	defer func() { _ = f.Close() }()

	var names []string

	scanner := bufio.NewScanner(f)
	for scanner.Scan() {
		line := strings.TrimSpace(scanner.Text())
		if line == "" || strings.HasPrefix(line, "#") {
			continue
		}

		fields := strings.Fields(line)
		if len(fields) < 2 {
			return nil, fmt.Errorf("malformed manifest line %q (want \"NNN filename.sql\")", line)
		}

		names = append(names, fields[len(fields)-1])
	}

	if scanErr := scanner.Err(); scanErr != nil {
		return nil, fmt.Errorf("scan manifest: %w", scanErr)
	}

	if len(names) == 0 {
		return nil, fmt.Errorf("manifest %q has no entries", manifestName)
	}

	return names, nil
}
