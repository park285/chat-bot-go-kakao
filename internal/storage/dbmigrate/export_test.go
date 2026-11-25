package dbmigrate

import (
	"context"
	"io/fs"

	"github.com/park285/shared-go/postgres/pgxdb"
)

func ReleaseForTest(files, requirements fs.FS, runtimeRole string) (func(context.Context, DB) error, func(context.Context, DB) (string, error), error) {
	r, err := loadRelease(files, requirements)
	if err != nil {
		return nil, nil, err
	}

	r.runtimeRole = runtimeRole

	return r.apply, r.verify, nil
}

func VerifyBaselineSchemaForTest(ctx context.Context, db pgxdb.Querier) error {
	return (release{}).verifyRequired(ctx, db, 0)
}
