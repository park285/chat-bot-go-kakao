package hololive

import (
	"errors"
	"fmt"
	"os"
	"path/filepath"
	"sort"
	"strings"

	jsonx "github.com/kapu/chat-bot-go-kakao/internal/json"
)

const (
	OfficialProfilesScope     = "corpus::hololive:official_profiles_ko"
	OfficialProfileSourceKind = "hololive_official_profile"
	defaultProfileImportance  = 0.8
)

type OfficialProfile struct {
	DisplayName string              `json:"display_name"`
	Catchphrase string              `json:"catchphrase"`
	Summary     string              `json:"summary"`
	Highlights  []string            `json:"highlights"`
	Data        []OfficialProfileKV `json:"data"`
}

type OfficialProfileKV struct {
	Label string `json:"label"`
	Value string `json:"value"`
}

type ProfileDocument struct {
	Slug       string
	Title      string
	Summary    string
	Body       string
	Tags       []string
	Importance float64
}

func LoadOfficialProfiles(path string) ([]ProfileDocument, error) {
	path = strings.TrimSpace(path)
	if path == "" {
		return nil, errors.New("official profile path is required")
	}

	path = filepath.Clean(path)

	info, err := os.Stat(path)
	if err != nil {
		return nil, fmt.Errorf("stat official profiles: %w", err)
	}

	if !info.Mode().IsRegular() {
		return nil, fmt.Errorf("official profile path %q is not a regular file", path)
	}

	raw, err := os.ReadFile(path)
	if err != nil {
		return nil, fmt.Errorf("read official profiles: %w", err)
	}

	var profiles map[string]OfficialProfile
	if err := jsonx.Unmarshal(raw, &profiles); err != nil {
		return nil, fmt.Errorf("decode official profiles: %w", err)
	}

	keys := make([]string, 0, len(profiles))
	for key := range profiles {
		keys = append(keys, key)
	}

	sort.Strings(keys)

	docs := make([]ProfileDocument, 0, len(keys))
	for _, key := range keys {
		profile := profiles[key]

		doc, ok := buildProfileDocument(key, &profile)
		if !ok {
			continue
		}

		docs = append(docs, doc)
	}

	return docs, nil
}

func buildProfileDocument(slug string, profile *OfficialProfile) (ProfileDocument, bool) {
	resolvedProfile := OfficialProfile{}

	if profile != nil {
		resolvedProfile = *profile
	}

	slug = strings.TrimSpace(slug)

	title := strings.TrimSpace(resolvedProfile.DisplayName)
	summary := strings.TrimSpace(resolvedProfile.Summary)
	catchphrase := strings.TrimSpace(resolvedProfile.Catchphrase)

	if title == "" {
		title = slug
	}

	if title == "" {
		return ProfileDocument{}, false
	}

	if summary == "" {
		summary = catchphrase
	}

	if summary == "" {
		return ProfileDocument{}, false
	}

	body := buildProfileBody(&resolvedProfile, summary, catchphrase)
	if body == "" {
		body = summary
	}

	return ProfileDocument{
		Slug:       slug,
		Title:      title,
		Summary:    summary,
		Body:       body,
		Tags:       []string{"hololive", "official_profile", slug},
		Importance: defaultProfileImportance,
	}, true
}

func buildProfileBody(profile *OfficialProfile, fallbackSummary, catchphrase string) string {
	if profile == nil {
		return fallbackSummary
	}

	lines := make([]string, 0, 2+len(profile.Highlights)+len(profile.Data))

	if catchphrase != "" {
		lines = append(lines, "캐치프레이즈: "+catchphrase)
	}

	highlights := normalizeProfileValues(profile.Highlights)
	if len(highlights) > 0 {
		lines = append(lines, "하이라이트: "+strings.Join(highlights, " / "))
	}

	for _, item := range profile.Data {
		label := strings.TrimSpace(item.Label)

		value := strings.TrimSpace(item.Value)
		if label == "" || value == "" {
			continue
		}

		lines = append(lines, label+": "+value)
	}

	body := strings.TrimSpace(strings.Join(lines, "\n"))
	if body != "" {
		return body
	}

	return fallbackSummary
}

func normalizeProfileValues(values []string) []string {
	if len(values) == 0 {
		return nil
	}

	out := make([]string, 0, len(values))
	for _, value := range values {
		value = strings.TrimSpace(value)
		if value == "" {
			continue
		}

		out = append(out, value)
	}

	return out
}
