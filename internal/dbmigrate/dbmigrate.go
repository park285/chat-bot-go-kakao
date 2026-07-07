// Package dbmigrate는 scripts/migrations에 임베드된 prod 스키마 마이그레이션 SQL을
// manifest.txt 순서대로 ledger에 기록되지 않은 파일만 적용한다.
package dbmigrate

import (
	"context"
	"fmt"

	shareddb "github.com/park285/shared-go/pkg/dbmigrate"

	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

// DB는 마이그레이션 SQL 실행과 ledger 조회에 필요한 최소 인터페이스다(*sql.DB와 *sql.Conn이 충족).
type DB interface {
	shareddb.SQLExecer
	shareddb.SQLQueryRowContext
}

// Apply는 manifest 순서대로 임베드된 마이그레이션 SQL을 db에 적용한다.
func Apply(ctx context.Context, db DB) error {
	if err := shareddb.Apply(ctx, migrations.FS, shareddb.SQLExec(db), shareddb.WithLedger(shareddb.Ledger{}, shareddb.SQLQueryRow(db))); err != nil {
		return fmt.Errorf("apply migrations: %w", err)
	}

	return nil
}

// Manifest는 manifest.txt를 파싱해 적용 순서대로 .sql 파일명을 반환한다.
// 각 라인은 "NNN filename.sql" 형식이며 빈 줄과 '#' 주석은 무시한다.
func Manifest() ([]string, error) {
	names, err := shareddb.Manifest(migrations.FS)
	if err != nil {
		return nil, fmt.Errorf("load migration manifest: %w", err)
	}

	return names, nil
}
