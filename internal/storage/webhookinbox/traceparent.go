package webhookinbox

import (
	"context"
	"strings"

	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/attribute"
	"go.opentelemetry.io/otel/propagation"
	"go.opentelemetry.io/otel/trace"
)

const traceparentHeader = "traceparent"

func traceparentFromContext(ctx context.Context) string {
	carrier := propagation.MapCarrier{}
	propagation.TraceContext{}.Inject(ctx, carrier)

	return carrier.Get(traceparentHeader)
}

// 부모-자식이 아니라 link로 잇는다 — admission span은 이 시점에 이미 종료돼 있다.
func LinkContextFromTraceparent(ctx context.Context, traceparent string) context.Context {
	if traceparent == "" {
		return ctx
	}

	return propagation.TraceContext{}.Extract(ctx, propagation.MapCarrier{traceparentHeader: traceparent})
}

func startProcessSpan(ctx context.Context, item Item) (context.Context, trace.Span) {
	tracer := otel.Tracer("chatbotgo/webhook")

	attrs := []attribute.KeyValue{attribute.Int("webhook.attempts", item.Attempts)}
	if item.Message.JSON != nil {
		if id := strings.TrimSpace(item.Message.JSON.MessageID); id != "" {
			attrs = append(attrs, attribute.String("iris.message_id", id))
		}
	}

	linkCtx := LinkContextFromTraceparent(ctx, item.Traceparent)
	if link := trace.SpanContextFromContext(linkCtx); link.IsValid() {
		return tracer.Start(ctx, "webhook.process", trace.WithLinks(trace.Link{SpanContext: link}),
			trace.WithAttributes(attrs...))
	}

	return tracer.Start(ctx, "webhook.process", trace.WithAttributes(attrs...))
}
