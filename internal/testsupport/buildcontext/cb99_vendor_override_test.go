package buildcontext

import (
	"strings"
	"testing"
)

func TestCB99BuildUsesModuleVerifiedNotVendor_f11aaf70(t *testing.T) {
	t.Parallel()

	script := readRepoFile(t, "scripts/build-go-binaries.sh")

	if !strings.Contains(script, "-mod=readonly") {
		t.Fatal("build-go-binaries.sh must force -mod=readonly so an untracked vendor/ tree cannot override the checksum-verified module cache")
	}
}

func TestCB99DockerContextExcludesVendorTree_f11aaf70(t *testing.T) {
	t.Parallel()

	dockerignore := readRepoFile(t, ".dockerignore")

	excluded := false

	for line := range strings.SplitSeq(dockerignore, "\n") {
		switch strings.TrimSpace(line) {
		case "vendor", "vendor/", "/vendor", "/vendor/":
			excluded = true
		}
	}

	if !excluded {
		t.Fatal(".dockerignore must exclude vendor/ so an untracked vendor tree is never copied into the build context")
	}
}
