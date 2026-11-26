package openaicompat

import (
	"strings"
	"testing"

	"github.com/kapu/chat-bot-go-kakao/internal/ai"
)

func TestDirectImageBillingKeepsReportedModalitiesWithoutChangingImageResult(t *testing.T) {
	for _, tc := range []struct {
		details  string
		reported bool
	}{
		{`{"text_tokens":100,"image_tokens":200}`, true},
		{`{"text_tokens":0,"image_tokens":0}`, true},
		{`{"text_tokens":100}`, false},
		{`{"text_tokens":"unavailable","image_tokens":200}`, false},
	} {
		body := "event: image_edit.completed\n" +
			`data: {"type":"image_edit.completed","b64_json":"aGVsbG8=","usage":{"input_tokens":300,"output_tokens":400,"total_tokens":700,"input_tokens_details":` + tc.details + "}}\n\n"
		result, err := consumeImageEditStream(strings.NewReader(body), &ai.ImageGenerationRequest{Model: "gpt-image-2"}, nil)

		if err != nil || result == nil || string(result.ImageData) != testGeneratedImagePayload || (result.Billing.Image != nil) != tc.reported {
			t.Fatalf("details=%s result=%+v error=%v", tc.details, result, err)
		}
	}
}
