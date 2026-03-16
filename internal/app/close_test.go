package app

import (
	"context"
	"errors"
	"io"
	"reflect"
	"testing"
)

type orderedCloser struct {
	order *[]string
	name  string
	err   error
}

func (c *orderedCloser) Close() error {
	if c.order != nil {
		*c.order = append(*c.order, c.name)
	}

	return c.err
}

var _ io.Closer = (*orderedCloser)(nil)

func TestCollectRuntimeTailCloseErrorsOrdersTraceLogAndValkey(t *testing.T) {
	t.Parallel()

	var order []string

	errs := CollectRuntimeTailCloseErrors(
		t.Context(),
		func(context.Context) error {
			order = append(order, "trace")
			return nil
		},
		&orderedCloser{order: &order, name: "log"},
		func() {
			order = append(order, "valkey")
		},
	)

	if len(errs) != 0 {
		t.Fatalf("CollectRuntimeTailCloseErrors() errs = %v, want no errors", errs)
	}

	if want := []string{"trace", "log", "valkey"}; !reflect.DeepEqual(order, want) {
		t.Fatalf("CollectRuntimeTailCloseErrors() order = %v, want %v", order, want)
	}
}

func TestCollectRuntimeTailCloseErrorsCollectsTraceAndLogErrors(t *testing.T) {
	t.Parallel()

	var order []string

	errs := CollectRuntimeTailCloseErrors(
		t.Context(),
		func(context.Context) error {
			order = append(order, "trace")
			return errors.New("trace boom")
		},
		&orderedCloser{order: &order, name: "log", err: errors.New("log boom")},
		func() {
			order = append(order, "valkey")
		},
	)

	if want := []string{"trace boom", "log boom"}; !reflect.DeepEqual(errs, want) {
		t.Fatalf("CollectRuntimeTailCloseErrors() errs = %v, want %v", errs, want)
	}

	if want := []string{"trace", "log", "valkey"}; !reflect.DeepEqual(order, want) {
		t.Fatalf("CollectRuntimeTailCloseErrors() order = %v, want %v", order, want)
	}
}
