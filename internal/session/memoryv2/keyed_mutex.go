package memoryv2

import "github.com/park285/shared-go/v2/pkg/lockutil"

type SessionLocker struct {
	locks lockutil.KeyedMutex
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
