package hololive

import (
	"os"
	"path/filepath"
	"reflect"
	"testing"
)

func TestProfileHelperSignaturesUseConcreteTypes(t *testing.T) {
	t.Parallel()

	if got := reflect.TypeOf(buildProfileDocument).In(1); got != reflect.TypeFor[*OfficialProfile]() {
		t.Fatalf("buildProfileDocument profile type = %v, want %v", got, reflect.TypeFor[*OfficialProfile]())
	}
}

func TestLoadOfficialProfiles(t *testing.T) {
	t.Parallel()

	dir := t.TempDir()

	path := filepath.Join(dir, "profiles.json")
	if err := os.WriteFile(path, []byte(`{
  "tokino-sora": {
    "display_name": "Tokino Sora",
    "catchphrase": "소라토모 여러분~!",
    "summary": "홀로라이브 최초의 버츄얼 아이돌입니다.",
    "highlights": ["메이저 데뷔", "첫 단독 라이브"],
    "data": [
      {"label": "생일", "value": "5월 15일"},
      {"label": "유닛", "value": "홀로라이브 0기생"}
    ]
  },
  "blank": {
    "display_name": "   ",
    "summary": "   "
  }
}`), 0o600); err != nil {
		t.Fatalf("WriteFile() error = %v", err)
	}

	docs, err := LoadOfficialProfiles(path)
	if err != nil {
		t.Fatalf("LoadOfficialProfiles() error = %v", err)
	}

	if len(docs) != 1 {
		t.Fatalf("len(docs) = %d, want 1", len(docs))
	}

	doc := docs[0]
	if doc.Slug != "tokino-sora" || doc.Title != "Tokino Sora" {
		t.Fatalf("doc = %#v", doc)
	}

	if doc.Summary != "홀로라이브 최초의 버츄얼 아이돌입니다." {
		t.Fatalf("doc.Summary = %q", doc.Summary)
	}

	if doc.Body != "캐치프레이즈: 소라토모 여러분~!\n하이라이트: 메이저 데뷔 / 첫 단독 라이브\n생일: 5월 15일\n유닛: 홀로라이브 0기생" {
		t.Fatalf("doc.Body = %q", doc.Body)
	}

	if len(doc.Tags) != 3 || doc.Tags[2] != "tokino-sora" {
		t.Fatalf("doc.Tags = %#v", doc.Tags)
	}

	if doc.Importance != 0.8 {
		t.Fatalf("doc.Importance = %v, want 0.8", doc.Importance)
	}
}
