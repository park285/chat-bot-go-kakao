// Package dbmigrate는 scripts/migrations에 임베드된 prod 스키마 마이그레이션 SQL을
// manifest.txt 순서대로 ledger에 기록되지 않은 파일만 적용한다.
package dbmigrate

import (
	"context"
	"fmt"

	"github.com/jackc/pgx/v5"
	"github.com/jackc/pgx/v5/pgconn"
	shareddb "github.com/park285/shared-go/v2/pkg/dbmigrate"

	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

type DB interface {
	Exec(ctx context.Context, sql string, args ...any) (pgconn.CommandTag, error)
	QueryRow(ctx context.Context, sql string, args ...any) pgx.Row
}

// Apply는 manifest 순서대로 임베드된 마이그레이션 SQL 중 ledger에 없는 것만 db에 적용한다.
// 인자 only를 주면 그 migration만 적용한다(shared dbmigrate.ApplyOptions.Only 계약). 세션 timeout은 걸지
// 않는다: db가 pool일 수 있어 세션 설정은 마이그레이션 전용 conn을 소유한 호출자가 건다.
func Apply(ctx context.Context, db DB, only ...string) error {
	exec := func(ctx context.Context, query string, args ...any) error {
		if _, err := db.Exec(ctx, query, args...); err != nil {
			return fmt.Errorf("exec migration statement: %w", err)
		}

		return nil
	}

	if err := shareddb.Apply(ctx, migrations.FS, exec, shareddb.ApplyOptions{
		Only:          only,
		Ledger:        &shareddb.Ledger{},
		LedgerQuerier: pgxRowQuerier{db: db},
	}); err != nil {
		return fmt.Errorf("apply migrations: %w", err)
	}

	return nil
}

type pgxRowQuerier struct{ db DB }

func (q pgxRowQuerier) QueryRow(ctx context.Context, query string, args ...any) shareddb.Row {
	return q.db.QueryRow(ctx, query, args...)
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
