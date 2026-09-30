package analytics

import (
	"testing"
	"time"
)

func TestEstimateDirectImageSeparatesTextAndImageInput(t *testing.T) {
	observation := Observation{Provider: testOpenAIProvider, Model: "gpt-image-2", Operation: "image_edit", StartedAt: time.Date(2026, time.September, 30, 0, 0, 0, 0, time.UTC), Outcome: testSucceededOutcome, Usage: Usage{Reported: true, Input: 300, Output: 400}, Billing: Billing{Image: &ImageUsage{TextInput: 100, ImageInput: 200}}}
	cost, complete, _ := Estimate(observation)

	if cost == nil || *cost != 14100000 || !complete {
		t.Fatalf("image cost = %v, %v; want 14100000, true", cost, complete)
	}

	observation.Billing.Image.TextInput = 101

	if cost, complete, _ := Estimate(observation); cost != nil || complete {
		t.Fatalf("inconsistent modalities priced: %v, %v", cost, complete)
	}
}
