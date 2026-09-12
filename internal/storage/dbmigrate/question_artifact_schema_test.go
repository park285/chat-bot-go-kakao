package dbmigrate_test

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/storage/dbmigrate"
	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
	migrations "github.com/kapu/chat-bot-go-kakao/scripts/migrations"
)

func TestQuestionArtifactSchemaIsVerifiedAndRepaired(t *testing.T) {
	dsn := dbtest.RequireDSN(t)

	migration, err := migrations.FS.ReadFile("0028_question_reply_artifacts.sql")
	if err != nil {
		t.Fatalf("read artifact migration: %v", err)
	}

	noticeMigration, err := migrations.FS.ReadFile("0039_question_reply_notice_kind.sql")
	if err != nil {
		t.Fatalf("read notice migration: %v", err)
	}

	for _, column := range []string{"artifact_format", "artifact_file_name", "artifact_content_type", "artifact_content"} {
		t.Run(column, func(t *testing.T) {
			db, pool := newTempDBAndPool(t, dsn)
			if applyErr := dbmigrate.Apply(t.Context(), pool); applyErr != nil {
				t.Fatalf("Apply() error = %v", applyErr)
			}

			if _, dropErr := db.Exec(t.Context(), "ALTER TABLE question_reply_outbox DROP COLUMN "+column+" CASCADE"); dropErr != nil {
				t.Fatalf("drop %s: %v", column, dropErr)
			}

			verifyErr := dbmigrate.VerifyRequiredSchema(t.Context(), pool)
			if verifyErr == nil || !strings.Contains(verifyErr.Error(), "question_reply_outbox exact payload") {
				t.Fatalf("VerifyRequiredSchema() after drop = %v", verifyErr)
			}

			if _, reapplyErr := db.Exec(t.Context(), string(migration)); reapplyErr != nil {
				t.Fatalf("reapply artifact migration: %v", reapplyErr)
			}

			if _, reapplyErr := db.Exec(t.Context(), string(noticeMigration)); reapplyErr != nil {
				t.Fatalf("reapply dependent notice constraint: %v", reapplyErr)
			}

			if verifyErr = dbmigrate.VerifyRequiredSchema(t.Context(), pool); verifyErr != nil {
				t.Fatalf("VerifyRequiredSchema() after repair = %v", verifyErr)
			}
		})
	}
}
