package app

import (
	"context"
	"fmt"

	"github.com/park285/iris-client-go/v4/webhook"
	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/codes"
)

type tracingAdmitter struct {
	inner webhook.MessageAdmitter
}

func newTracingAdmitter(inner webhook.MessageAdmitter) webhook.MessageAdmitter {
	if inner == nil {
		return nil
	}

	return &tracingAdmitter{inner: inner}
}

func (a *tracingAdmitter) AdmitMessage(ctx context.Context, message *webhook.Message, body []byte) error {
	ctx, span := otel.Tracer("chatbotgo/webhook").Start(ctx, "webhook.admit")
	defer span.End()

	if err := a.inner.AdmitMessage(ctx, message, body); err != nil {
		span.SetStatus(codes.Error, "admission failed")

		return fmt.Errorf("admit webhook message: %w", err)
	}

	return nil
}
