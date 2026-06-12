package memoryv2

import "sync"

const keyedMutexShardCount = 256

type keyedMutex struct {
	shards [keyedMutexShardCount]sync.Mutex
}

type SessionLocker struct {
	locks keyedMutex
}

var defaultSessionLocker = &SessionLocker{}

func DefaultSessionLocker() *SessionLocker {
	return defaultSessionLocker
}

func (l *SessionLocker) Lock(sid string) {
	if l == nil {
		defaultSessionLocker.Lock(sid)

		return
	}

	l.locks.Lock(sid)
}

func (l *SessionLocker) Unlock(sid string) {
	if l == nil {
		defaultSessionLocker.Unlock(sid)

		return
	}

	l.locks.Unlock(sid)
}

func (m *keyedMutex) Lock(key string) {
	m.shards[keyedMutexShard(key)].Lock()
}

func (m *keyedMutex) Unlock(key string) {
	m.shards[keyedMutexShard(key)].Unlock()
}

func keyedMutexShard(key string) uint8 {
	const (
		offset32 = 2166136261
		prime32  = 16777619
	)

	hash := uint32(offset32)

	for i := range len(key) {
		hash ^= uint32(key[i])

		hash *= prime32
	}

	return uint8(hash)
}
