package memory

import (
	"os"
	"strings"
	"testing"
)

func TestMemoryStoreDoesNotImportGORM(t *testing.T) {
	t.Parallel()

	data, err := os.ReadFile("store.go")
	if err != nil {
		t.Fatalf("read store.go: %v", err)
	}

	if strings.Contains(string(data), "\"gorm.io/") {
		t.Fatal("store.go still imports gorm; want native SQL implementation")
	}
}
