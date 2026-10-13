package youtube

import (
	"errors"
	"fmt"
	"slices"
	"strings"
	"testing"
)

const canonicalVideo = "https://www.youtube.com/watch?v=J-uSa6gguww"

func TestExtractExplicitVideoLinks(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		"https://youtu.be/J-uSa6gguww?si=tracking&t=90 이 영상 요약해줘",
		"[영상](https://www.youtube.com/watch?v=J-uSa6gguww&list=playlist)\n끝까지 요약",
		"<https://m.youtube.com/shorts/J-uSa6gguww>를 요약",
		"https://www.youtube-nocookie.com/embed/J-uSa6gguww?start=90&end=120",
		"https://www.youtube.com/live/J-uSa6gguww. " + canonicalVideo,
	} {
		got, err := Extract(input)
		if err != nil || !slices.Equal(got, []string{canonicalVideo}) {
			t.Errorf("Extract(%q) = %v, %v", input, got, err)
		}
	}
}

func TestExtractRejectsMalformedVideosAndIgnoresUnrelatedURLs(t *testing.T) {
	t.Parallel()

	for _, input := range []string{
		"https://youtube.com/watch?v=bad",
		"https://youtube.com/watch?v=J-uSa6gguww&v=aaaaaaaaaaa",
		"https://youtube.com:8443/watch?v=J-uSa6gguww",
		"https://credential@youtube.com/watch?v=J-uSa6gguww",
		"https://youtu.be/J-uSa6gguww/extra",
		"https://youtube.com/watch?v=J-uSa6gguw%0a",
		"https://youtu.be/J-uSa6gguww%ZZ",
		"https://youtube.com:not-a-port/watch?v=J-uSa6gguww",
	} {
		got, err := Extract(input)
		if !errors.Is(err, ErrInvalidVideoURL) || len(got) != 0 {
			t.Errorf("unsafe or malformed video accepted: %q -> %v, %v", input, got, err)
		}
	}

	for _, input := range []string{
		"https://youtube.com.evil.example/watch?v=J-uSa6gguww",
		"https://youtube.com@evil.example/watch?v=J-uSa6gguww",
		"https://www.youtube.com/@channel https://youtube.com/playlist?list=playlist",
		"https://127.0.0.1/video https://example.com/youtube.com/watch?v=J-uSa6gguww",
	} {
		got, err := Extract(input)
		if err != nil || len(got) != 0 {
			t.Errorf("non-video link became native input: %q -> %v, %v", input, got, err)
		}
	}
}

func TestExtractVideoLimitDoesNotSilentlyTruncate(t *testing.T) {
	t.Parallel()

	links := make([]string, 0, MaxVideos+1)

	for i := range MaxVideos {
		links = append(links, fmt.Sprintf("https://youtu.be/%011d", i))
	}

	got, err := Extract(strings.Join(append(slices.Clone(links), links[0]), " "))
	if err != nil || len(got) != MaxVideos || got[MaxVideos-1] != "https://www.youtube.com/watch?v=00000000009" {
		t.Fatalf("ten distinct videos with duplicate = %v, %v", got, err)
	}

	got, err = Extract(strings.Join(append(links, "https://youtu.be/00000000010"), " "))
	if !errors.Is(err, ErrTooManyVideos) || got != nil {
		t.Fatalf("overflow was truncated or accepted: %v, %v", got, err)
	}
}
