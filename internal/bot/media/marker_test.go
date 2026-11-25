package media

import (
	"bytes"
	jsonv2 "encoding/json/v2"
	"errors"
	"testing"

	"github.com/park285/iris-client-go/v6/webhook"
)

func TestParseDirectSourcesBindsCanonicalMarkerToOuterIdentity(t *testing.T) {
	generation := int64(0)
	rawSourceLogID := int64(41)
	sourceLogID := int64(73)
	identity := CapabilityIdentity{
		MessageID:          "outer-message-id",
		SourceGenerationID: &generation,
		RawSourceLogID:     &rawSourceLogID,
		SourceLogID:        &sourceLogID,
		ChatID:             "9223372036854775806",
		ChatLogID:          "9223372036854775805",
	}

	sources, declared, err := ParseDirectSources(webhook.MessageTypeMultiPhoto,
		`{"width":1,"media":{"version":1,"type":"27","count":2,"items":[{"index":0},{"index":1}]}}`, identity)
	if err != nil {
		t.Fatalf("ParseDirectSources() error = %v", err)
	}

	if !declared || len(sources) != 2 {
		t.Fatalf("ParseDirectSources() = (%d, %t), want two declared sources", len(sources), declared)
	}

	for index, source := range sources {
		ref := source.MediaRef
		if ref == nil || ref.MessageID != identity.MessageID || ref.SourceGenerationID != 0 ||
			ref.RawSourceLogID != rawSourceLogID || ref.SourceLogID != sourceLogID ||
			ref.ChatID != identity.ChatID || ref.ChatLogID != identity.ChatLogID ||
			ref.Type != webhook.MessageTypeMultiPhoto || ref.MediaIndex != index || ref.MediaCount != 2 {
			t.Fatalf("source[%d] ref = %+v, want lossless outer identity", index, ref)
		}
	}
}

func TestParseReferencedSourcesKeepsSelectorOutOfAuthorizationIdentity(t *testing.T) {
	identity := testCapabilityIdentity()

	sources, declared, err := ParseReferencedSources(
		`{"src_type":"2","srcLogId":"900","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		identity,
	)
	if err != nil {
		t.Fatalf("ParseReferencedSources() error = %v", err)
	}

	if !declared || len(sources) != 1 || sources[0].MediaRef == nil {
		t.Fatalf("ParseReferencedSources() = (%#v, %t)", sources, declared)
	}

	ref := sources[0].MediaRef
	if ref.MessageID != identity.MessageID || ref.RawSourceLogID != *identity.RawSourceLogID ||
		ref.SourceLogID != *identity.SourceLogID || ref.ChatLogID != identity.ChatLogID {
		t.Fatalf("referenced ref = %+v, want unchanged outer identity", ref)
	}

	raw, err := jsonv2.Marshal(ref)
	if err != nil {
		t.Fatalf("Marshal(ref) error = %v", err)
	}

	if len(raw) == 0 || bytesContain(raw, []byte(`"900"`)) {
		t.Fatalf("serialized ref unexpectedly contains srcLogId selector: %s", raw)
	}
}

func TestParseDirectSourcesRepresentsType18ForDedicatedFileConsumer(t *testing.T) {
	sources, declared, err := ParseDirectSources(webhook.MessageTypeFile,
		`{"media":{"version":1,"type":"18","count":1,"items":[{"index":0}]}}`, testCapabilityIdentity())
	if err != nil || !declared || len(sources) != 1 || sources[0].MediaRef == nil {
		t.Fatalf("ParseDirectSources(type18) = (%#v, %t, %v)", sources, declared, err)
	}

	if sources[0].MediaRef.Type != webhook.MessageTypeFile {
		t.Fatalf("type18 source type = %q", sources[0].MediaRef.Type)
	}
}

func TestMediaMarkerRejectsNonCanonicalOrAmbiguousForms(t *testing.T) {
	identity := testCapabilityIdentity()
	directInvalid := []string{
		`{"media":{"version":1,"type":"2","count":1,"items":[{"index":0,"url":"x"}]}}`,
		`{"media":{"version":1,"type":"2","count":1,"items":[{"index":0}],"token":"x"}}`,
		`{"media":{"version":1,"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"media":{"version":1,"type":"2","count":1,"items":[{"index":0}]},"media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"media":{"version":1,"type":"27","count":2,"items":[{"index":0},{"index":0}]}}`,
		`{"media":{"version":1,"type":"27","count":2,"items":[{"index":0},{"index":2}]}}`,
		`{"media":{"version":1,"type":"27","count":2,"items":[{"index":1},{"index":0}]}}`,
		`{"srcLogId":"selector","media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"media":{"version":1,"type":"18","count":1,"items":[{"index":0}]}}`,
	}

	for _, attachment := range directInvalid {
		_, declared, err := ParseDirectSources(webhook.MessageTypePhoto, attachment, identity)
		if !declared || !errors.Is(err, ErrInvalidMediaMarker) {
			t.Fatalf("ParseDirectSources(%s) = (declared=%t, err=%v), want declared invalid", attachment, declared, err)
		}
	}

	referencedInvalid := []string{
		`{"src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"src_type":"2","srcLogId":" ","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"src_type":"2","srcLogId":"not-numeric","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"src_type":"2","srcLogId":"01","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"src_type":"27","srcLogId":"900","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"srcLogId":"900","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"src_type":"2","src_logId":"900","src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
		`{"src_type":"2","srcLogId":"900","media":{"version":1,"type":"2","count":1,"items":[{"index":0}]},"src_media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`,
	}
	for _, attachment := range referencedInvalid {
		_, declared, err := ParseReferencedSources(attachment, identity)
		if !declared || !errors.Is(err, ErrInvalidMediaMarker) {
			t.Fatalf("ParseReferencedSources(%s) = (declared=%t, err=%v), want declared invalid", attachment, declared, err)
		}
	}
}

func TestParseMediaMarkerRequiresEveryOuterIdentityField(t *testing.T) {
	identity := testCapabilityIdentity()

	identity.SourceGenerationID = nil

	_, declared, err := ParseDirectSources(webhook.MessageTypePhoto,
		`{"media":{"version":1,"type":"2","count":1,"items":[{"index":0}]}}`, identity)

	if !declared || !errors.Is(err, ErrInvalidMediaMarker) {
		t.Fatalf("ParseDirectSources() = (declared=%t, err=%v), want identity rejection", declared, err)
	}
}

func TestImageSourceJSONRequiresExactlyOneVariant(t *testing.T) {
	ref := testMediaRef(webhook.MessageTypePhoto, 1)
	for _, raw := range []string{
		`{}`,
		`{"url":"https://example.test/image.jpg","mediaRef":` + mustJSON(t, ref) + `}`,
		`{"media":` + mustJSON(t, ref) + `}`,
	} {
		var source ImageSource

		if err := jsonv2.Unmarshal([]byte(raw), &source); !errors.Is(err, ErrInvalidImageSource) {
			t.Fatalf("Unmarshal(%s) error = %v, want ErrInvalidImageSource", raw, err)
		}
	}
}

func testCapabilityIdentity() CapabilityIdentity {
	generation := int64(3)
	raw := int64(101)
	source := int64(202)

	return CapabilityIdentity{
		MessageID:          "outer-message",
		SourceGenerationID: &generation,
		RawSourceLogID:     &raw,
		SourceLogID:        &source,
		ChatID:             "303",
		ChatLogID:          "404",
	}
}

func mustJSON(t *testing.T, value any) string {
	t.Helper()

	raw, err := jsonv2.Marshal(value)
	if err != nil {
		t.Fatalf("Marshal() error = %v", err)
	}

	return string(raw)
}

func bytesContain(value, needle []byte) bool {
	for index := 0; index+len(needle) <= len(value); index++ {
		if bytes.Equal(value[index:index+len(needle)], needle) {
			return true
		}
	}

	return false
}
