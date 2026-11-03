package media

import (
	jsonv2 "encoding/json/v2"
	"errors"
	"fmt"
	"strings"
)

var ErrInvalidImageSource = errors.New("invalid image source")

// decodeUniqueObject는 허용 key set을 조회만 하므로 호출마다 만들지 않고 공유한다.
var imageSourceFields = map[string]struct{}{"url": {}, "mediaRef": {}}

// ImageSource는 검증된 URL 또는 Iris media capability 중 하나만 보존한다.
type ImageSource struct {
	URL      string    `json:"url,omitempty"`
	MediaRef *MediaRef `json:"mediaRef,omitempty"`
}

func NewURLSource(rawURL string) (ImageSource, error) {
	source := ImageSource{URL: strings.TrimSpace(rawURL)}
	if err := source.Validate(); err != nil {
		return ImageSource{}, fmt.Errorf("validate URL image source: %w", err)
	}

	return source, nil
}

func NewCapabilitySource(ref MediaRef) (ImageSource, error) {
	source := ImageSource{MediaRef: &ref}
	if err := source.Validate(); err != nil {
		return ImageSource{}, fmt.Errorf("validate capability image source: %w", err)
	}

	return source, nil
}

func (source *ImageSource) Validate() error {
	hasURL := strings.TrimSpace(source.URL) != ""
	hasCapability := source.MediaRef != nil

	if hasURL == hasCapability {
		return ErrInvalidImageSource
	}

	if hasCapability {
		if err := source.MediaRef.Validate(); err != nil {
			return fmt.Errorf("%w: capability: %w", ErrInvalidImageSource, err)
		}
	}

	return nil
}

func (source *ImageSource) UnmarshalJSON(data []byte) error {
	fields, err := decodeUniqueObject(data, imageSourceFields)
	if err != nil {
		return fmt.Errorf("%w: decode source", ErrInvalidImageSource)
	}

	candidate := ImageSource{}

	if rawURL, ok := fields["url"]; ok {
		if err := jsonv2.Unmarshal(rawURL, &candidate.URL); err != nil {
			return fmt.Errorf("%w: decode URL", ErrInvalidImageSource)
		}

		candidate.URL = strings.TrimSpace(candidate.URL)
	}

	if rawRef, ok := fields["mediaRef"]; ok {
		var ref MediaRef

		if err := jsonv2.Unmarshal(rawRef, &ref); err != nil {
			return fmt.Errorf("%w: decode capability", ErrInvalidImageSource)
		}

		candidate.MediaRef = &ref
	}

	if err := candidate.Validate(); err != nil {
		return fmt.Errorf("validate decoded image source: %w", err)
	}

	*source = candidate

	return nil
}

func CloneImageSources(sources []ImageSource) []ImageSource {
	if len(sources) == 0 {
		return nil
	}

	cloned := make([]ImageSource, len(sources))
	for index, source := range sources {
		cloned[index] = source
		if source.MediaRef != nil {
			ref := *source.MediaRef

			cloned[index].MediaRef = &ref
		}
	}

	return cloned
}

func ValidateImageSourceSet(sources []ImageSource) error {
	if len(sources) == 0 || len(sources) > MaxMediaCount {
		return ErrInvalidImageSource
	}

	for _, source := range sources {
		if err := source.Validate(); err != nil {
			return fmt.Errorf("validate image source set item: %w", err)
		}
	}

	if sources[0].MediaRef == nil {
		for _, source := range sources[1:] {
			if source.MediaRef != nil {
				return ErrInvalidImageSource
			}
		}

		return nil
	}

	first := *sources[0].MediaRef
	if len(sources) != first.MediaCount {
		return ErrInvalidImageSource
	}

	for index, source := range sources {
		if source.MediaRef == nil || source.MediaRef.MediaIndex != index {
			return ErrInvalidImageSource
		}

		candidate := *source.MediaRef

		candidate.MediaIndex = first.MediaIndex

		if candidate != first {
			return ErrInvalidImageSource
		}
	}

	return nil
}
