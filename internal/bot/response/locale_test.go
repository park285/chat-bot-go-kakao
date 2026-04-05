package response

import "testing"

func TestResolveLocale(t *testing.T) {
	t.Parallel()

	tests := []struct {
		name  string
		input string
		want  string
	}{
		{name: "korean", input: "안녕하세요", want: "ko"},
		{name: "japanese", input: "こんにちは", want: "ja"},
		{name: "chinese", input: "你好世界", want: "zh"},
		{name: "english", input: "hello world", want: "en"},
		{name: "fallback", input: "12345", want: "en"},
	}

	for _, tt := range tests {
		t.Run(tt.name, func(t *testing.T) {
			t.Parallel()

			if got := ResolveLocale(tt.input); got != tt.want {
				t.Fatalf("ResolveLocale() = %q, want %q", got, tt.want)
			}
		})
	}
}
