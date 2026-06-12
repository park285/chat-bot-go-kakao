package memoryv2

import (
	"hash/fnv"
	"strconv"
	"sync"
	"testing"
	"time"
)

func TestKeyedMutexSerializesSameKey(t *testing.T) {
	var mu keyedMutex

	const key = "sid-1"

	mu.Lock(key)

	acquired := make(chan struct{})
	release := make(chan struct{})
	done := make(chan struct{})

	go func() {
		mu.Lock(key)
		close(acquired)
		<-release
		mu.Unlock(key)
		close(done)
	}()

	select {
	case <-acquired:
		t.Fatal("Lock() acquired same key while it was already locked")
	case <-time.After(20 * time.Millisecond):
	}

	mu.Unlock(key)

	select {
	case <-acquired:
	case <-time.After(time.Second):
		t.Fatal("Lock() did not acquire same key after Unlock()")
	}

	close(release)

	select {
	case <-done:
	case <-time.After(time.Second):
		t.Fatal("goroutine did not release same-key lock")
	}
}

func TestKeyedMutexAllowsDifferentShardKeys(t *testing.T) {
	var mu keyedMutex

	const heldKey = "sid-1"

	otherKey := keyOnDifferentTestShard(t, heldKey)

	mu.Lock(heldKey)
	defer mu.Unlock(heldKey)

	acquired := make(chan struct{})

	go func() {
		mu.Lock(otherKey)
		mu.Unlock(otherKey)
		close(acquired)
	}()

	select {
	case <-acquired:
	case <-time.After(time.Second):
		t.Fatalf("Lock(%q) blocked behind different-shard Lock(%q)", otherKey, heldKey)
	}
}

func TestKeyedMutexRaceSafety(t *testing.T) {
	var (
		mu       keyedMutex
		counters [4]int
	)

	keys := [4]string{"sid-1", "sid-2", "sid-3", "sid-4"}

	const (
		goroutines = 32
		iterations = 1000
	)

	var wg sync.WaitGroup

	wg.Add(goroutines)

	for worker := range goroutines {
		go func() {
			defer wg.Done()

			for i := range iterations {
				index := (worker + i) % len(keys)
				mu.Lock(keys[index])

				counters[index]++
				mu.Unlock(keys[index])
			}
		}()
	}

	wg.Wait()

	wantTotal := goroutines * iterations

	var gotTotal int

	for _, got := range counters {
		gotTotal += got
	}

	if gotTotal != wantTotal {
		t.Fatalf("guarded increments = %d, want %d", gotTotal, wantTotal)
	}
}

func keyOnDifferentTestShard(t *testing.T, key string) string {
	t.Helper()

	shard := testFNVShard(key)

	for i := range 1024 {
		candidate := key + "-other-" + strconv.Itoa(i)
		if testFNVShard(candidate) != shard {
			return candidate
		}
	}

	t.Fatalf("could not find test key on a different shard than %q", key)

	return ""
}

func testFNVShard(key string) uint8 {
	h := fnv.New32a()

	_, _ = h.Write([]byte(key))

	return uint8(h.Sum32())
}
