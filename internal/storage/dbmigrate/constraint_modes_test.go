package dbmigrate_test

import (
	"errors"
	"strings"
	"testing"

	"github.com/jackc/pgx/v5/pgconn"
	"github.com/jackc/pgx/v5/pgxpool"

	"github.com/kapu/chat-bot-go-kakao/internal/testsupport/dbtest"
)

const declaredConstraints = seedIncrement + `
CREATE SCHEMA "step,secondary";
CREATE TABLE public.mode_parent (id int PRIMARY KEY);
CREATE TABLE public.immediate_child (
    id int CONSTRAINT "shared, ""fk""" REFERENCES public.mode_parent DEFERRABLE INITIALLY IMMEDIATE
);
CREATE TABLE "step,secondary".deferred_child (
    id int CONSTRAINT "shared, ""fk""" REFERENCES public.mode_parent DEFERRABLE INITIALLY DEFERRED
);
SET CONSTRAINTS public."shared, ""fk""" DEFERRED;
SET CONSTRAINTS "step,secondary"."shared, ""fk""" IMMEDIATE;
`

const deferredWrites = `CREATE TABLE public.new_deferred_child (
    id int REFERENCES public.mode_parent DEFERRABLE INITIALLY DEFERRED
);
INSERT INTO "step,secondary".deferred_child VALUES (41);
INSERT INTO public.new_deferred_child VALUES (42);
INSERT INTO public.mode_parent VALUES (41), (42);`

const immediateWrites = `INSERT INTO public.immediate_child VALUES (43);
INSERT INTO public.mode_parent VALUES (43);`

func TestConstraintTimingMatchesSeparateTransactions(t *testing.T) {
	t.Parallel()

	for _, invocation := range []string{"batch", "split"} {
		t.Run(invocation+"/initially-deferred", func(t *testing.T) {
			t.Parallel()

			db := constraintOrigin(t, invocation)
			apply, verify := candidate(t, declaredConstraints, deferredWrites)

			if err := apply(t.Context(), db); err != nil {
				t.Fatal(err)
			}

			if lineage, err := verify(t.Context(), db); err != nil || lineage != baselineOrigin {
				t.Fatalf("head after deferred child then parent = %q, %v", lineage, err)
			}

			var rows int

			if err := db.QueryRow(t.Context(), `SELECT count(*) FROM public.mode_parent AS p
                JOIN (SELECT id FROM "step,secondary".deferred_child UNION ALL SELECT id FROM public.new_deferred_child) AS c
                USING (id)`).Scan(&rows); err != nil || rows != 2 {
				t.Fatalf("existing and newly declared deferred children = %d, %v", rows, err)
			}
		})
		t.Run(invocation+"/initially-immediate", func(t *testing.T) {
			t.Parallel()

			db := constraintOrigin(t, invocation)
			before := installationReceipts(t, db)
			apply, _ := candidate(t, declaredConstraints, immediateWrites)

			err := apply(t.Context(), db)
			pgErr, ok := errors.AsType[*pgconn.PgError](err)

			if !ok || pgErr.Code != "23503" || pgErr.SchemaName != "public" || pgErr.TableName != "immediate_child" {
				t.Fatalf("immediate child then parent = %v, want immediate_child FK rejection", err)
			}

			if got := installationReceipts(t, db); got != before {
				t.Fatalf("failed suffix changed receipts: got %s, want %s", got, before)
			}
		})
	}
}

func constraintOrigin(t *testing.T, invocation string) *pgxpool.Pool {
	t.Helper()

	db := dbtest.NewTempDB(t, dbtest.RequireDSN(t), t.Name())
	apply, _ := candidate(t)

	if invocation == "split" {
		apply, _ = candidate(t, declaredConstraints)
	}

	if err := apply(t.Context(), db); err != nil {
		t.Fatal(err)
	}

	return db
}

func TestMixedConstraintModesInOneNamespaceAreUnaddressable(t *testing.T) {
	t.Parallel()

	db := constraintOrigin(t, "batch")
	before := installationReceipts(t, db)
	apply, _ := candidate(t, declaredConstraints+`
CREATE TABLE public.conflicting_child (
    id int CONSTRAINT "shared, ""fk""" REFERENCES public.mode_parent DEFERRABLE INITIALLY DEFERRED
);`, deferredWrites)

	err := apply(t.Context(), db)
	if err == nil || !strings.Contains(err.Error(), `mixed initial modes for constraint public."shared, ""fk"""`) {
		t.Fatalf("indistinguishable initial modes = %v", err)
	}

	var rolledBack bool

	if err := db.QueryRow(t.Context(), `SELECT to_regclass('public.mode_parent') IS NULL AND
        to_regnamespace('"step,secondary"') IS NULL`).Scan(&rolledBack); err != nil || !rolledBack || installationReceipts(t, db) != before {
		t.Fatalf("ambiguous constraint modes left schema or receipts: rolled back=%t, error=%v", rolledBack, err)
	}
}
