package observability

import (
	"context"
	"fmt"
	"strings"

	"go.opentelemetry.io/otel"
	"go.opentelemetry.io/otel/exporters/otlp/otlptrace/otlptracegrpc"
	"go.opentelemetry.io/otel/propagation"
	"go.opentelemetry.io/otel/sdk/resource"
	sdktrace "go.opentelemetry.io/otel/sdk/trace"
	semconv "go.opentelemetry.io/otel/semconv/v1.26.0"
)

type TracingConfig struct {
	ServiceName      string
	ServiceVersion   string
	Environment      string
	ExporterEndpoint string
	ExporterInsecure bool
	SampleRatio      float64
}

func SetupTracing(ctx context.Context, cfg ...TracingConfig) (func(context.Context) error, error) {
	tracingCfg := TracingConfig{}

	if len(cfg) > 0 {
		tracingCfg = cfg[0]
	}

	otel.SetTextMapPropagator(propagation.NewCompositeTextMapPropagator(
		propagation.TraceContext{},
		propagation.Baggage{},
	))

	if strings.TrimSpace(tracingCfg.ExporterEndpoint) == "" {
		return func(context.Context) error { return nil }, nil
	}

	exporterOptions := []otlptracegrpc.Option{
		otlptracegrpc.WithEndpoint(strings.TrimSpace(tracingCfg.ExporterEndpoint)),
	}
	if tracingCfg.ExporterInsecure {
		exporterOptions = append(exporterOptions, otlptracegrpc.WithInsecure())
	}

	exporter, err := otlptracegrpc.New(ctx, exporterOptions...)
	if err != nil {
		return nil, fmt.Errorf("create otlp trace exporter: %w", err)
	}

	resourceAttributes := []resource.Option{
		resource.WithAttributes(semconv.ServiceName(tracingCfg.ServiceName)),
	}
	if tracingCfg.ServiceVersion != "" {
		resourceAttributes = append(resourceAttributes, resource.WithAttributes(semconv.ServiceVersion(tracingCfg.ServiceVersion)))
	}

	if tracingCfg.Environment != "" {
		resourceAttributes = append(resourceAttributes, resource.WithAttributes(semconv.DeploymentEnvironment(tracingCfg.Environment)))
	}

	res, err := resource.New(ctx, resourceAttributes...)
	if err != nil {
		return nil, fmt.Errorf("build otel resource: %w", err)
	}

	tp := sdktrace.NewTracerProvider(
		sdktrace.WithBatcher(exporter),
		sdktrace.WithResource(res),
		sdktrace.WithSampler(sdktrace.ParentBased(sdktrace.TraceIDRatioBased(tracingCfg.SampleRatio))),
	)

	otel.SetTracerProvider(tp)

	return tp.Shutdown, nil
}
