package config

import (
	"maps"
	"slices"
	"strconv"
	"strings"
	"testing"

	"github.com/park285/shared-go/v2/pkg/envutil"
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

		want, wantErr := envutil.List(key)
		if wantErr != nil {
			t.Fatalf("envutil.List(%q) error = %v", sample, wantErr)
		}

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

func TestOrderedMapEntriesOrSecretFileStrictParsingFromFile(t *testing.T) {
	const key = "CHATBOTGO_MAP_FILE_PARITY_PROBE"

	dir := t.TempDir()

	for i, sample := range envMapParsingSamples() {
		if strings.TrimSpace(sample.raw) == "" {
			continue
		}

		t.Run(sample.raw, func(t *testing.T) {
			t.Setenv(key, sample.raw)
			t.Setenv(key+"_FILE", "")

			want, wantErr := envutil.Map(key)
			if wantErr != nil && len(sample.wantErr) == 0 {
				t.Fatalf("envutil.Map(%q) error = %v", sample.raw, wantErr)
			}

			path := writeSecretFile(t, dir, "map-sample-"+strconv.Itoa(i), sample.raw, 0o600)
			t.Setenv(key, "")
			t.Setenv(key+"_FILE", path)

			got, err := orderedMapEntriesOrSecretFile(key)

			if len(sample.wantErr) != 0 {
				assertErrorContainsAll(t, err, append([]string{"parse " + key}, sample.wantErr...)...)

				return
			}

			if err != nil {
				t.Fatalf("orderedMapEntriesOrSecretFile(file %q) error = %v", sample.raw, err)
			}

			if !maps.Equal(envMapEntriesToMap(got), want) {
				t.Fatalf("orderedMapEntriesOrSecretFile(file %q) = %#v, want inline parity %#v", sample.raw, got, want)
			}
		})
	}
}
