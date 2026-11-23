package valkeyimport

import (
	"errors"

	"github.com/jackc/pgx/v5/pgconn"
)

type Phase uint8

const (
	SourceRead Phase = iota + 1
	SourceLayout
	SourceValue
	SourceExpiry
	SourceIndex
	DestinationWrite
	DestinationVerify
)

type refusal struct {
	phase Phase
	state string
}

func Refused(phase Phase, cause error) error {
	r := &refusal{phase: phase}

	if pg, ok := errors.AsType[*pgconn.PgError](cause); ok && len(pg.Code) == 5 {
		for _, c := range pg.Code {
			if (c < '0' || c > '9') && (c < 'A' || c > 'Z') {
				return r
			}
		}

		r.state = pg.Code
	}

	return r
}

func (r *refusal) Error() string {
	names := [...]string{"unclassified", "source-read", "source-layout", "source-value", "source-expiry", "source-index", "destination-write", "destination-verify"}
	phase := names[0]

	if int(r.phase) < len(names) {
		phase = names[r.phase]
	}

	if r.state != "" {
		return phase + " SQLSTATE=" + r.state
	}

	return phase
}

func Diagnostic(err error) string {
	if r, ok := errors.AsType[*refusal](err); ok {
		return r.Error()
	}

	return "unclassified"
}
