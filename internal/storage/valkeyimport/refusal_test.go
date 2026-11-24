package valkeyimport

import (
	"errors"
	"fmt"
	"testing"

	"github.com/jackc/pgx/v5/pgconn"
)

func TestDiagnosticRedactsSourceAndDatabaseDetails(t *testing.T) {
	const private = "Cookie: session=private-fixture"

	cause := &pgconn.PgError{Code: "23503", Message: private, Detail: private}
	wrapped := fmt.Errorf("%s: %w", private, Refused(DestinationWrite, cause))

	if got := Diagnostic(wrapped); got != "destination-write SQLSTATE=23503" {
		t.Fatal("safe SQL diagnostic missing or unexpected fields exposed")
	}

	if got := Diagnostic(errors.New(private)); got != "unclassified" {
		t.Fatal("untyped source error exposed")
	}

	cause.Code = "x\n123"
	if got := Diagnostic(Refused(SourceIndex, cause)); got != "source-index" {
		t.Fatal("untrusted diagnostic code exposed")
	}
}
