package config

import (
	"maps"
	"slices"
	"strconv"
	"strings"
	"testing"

	"github.com/park285/shared-go/pkg/envutil"
)

func TestListOrSecretFileMatchesEnvutilListSemanticsFromFile(t *testing.T) {
	const key = "CHATBOTGO_LIST_FILE_PARITY_PROBE"

	dir := t.TempDir()

	for i, sample := range envCollectionParsingSamples() {
		if strings.TrimSpace(sample) == "" {
			continue
		}

		t.Setenv(key, sample)
		t.Setenv(key+"_FILE", "")

		want := envutil.List(key)

		path := writeSecretFile(t, dir, "sample-"+strconv.Itoa(i), sample, 0o600)
		t.Setenv(key, "")
		t.Setenv(key+"_FILE", path)

		got, err := listOrSecretFile(key, "")
		if err != nil {
			t.Fatalf("listOrSecretFile(file %q) error = %v", sample, err)
		}

		if !slices.Equal(got, want) {
			t.Fatalf("listOrSecretFile(file %q) = %#v, want inline parity %#v", sample, got, want)
		}
	}
}

func TestMapOrSecretFileMatchesEnvutilMapSemanticsFromFile(t *testing.T) {
	const key = "CHATBOTGO_MAP_FILE_PARITY_PROBE"

	dir := t.TempDir()

	for i, sample := range envCollectionParsingSamples() {
		if strings.TrimSpace(sample) == "" {
			continue
		}

		t.Setenv(key, sample)
		t.Setenv(key+"_FILE", "")

		want := envutil.Map(key)

		path := writeSecretFile(t, dir, "map-sample-"+strconv.Itoa(i), sample, 0o600)
		t.Setenv(key, "")
		t.Setenv(key+"_FILE", path)

		got, err := mapOrSecretFile(key)
		if err != nil {
			t.Fatalf("mapOrSecretFile(file %q) error = %v", sample, err)
		}

		if !maps.Equal(got, want) {
			t.Fatalf("mapOrSecretFile(file %q) = %#v, want inline parity %#v", sample, got, want)
		}
	}
}
