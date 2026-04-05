# 세션 경계와 저장 인터페이스

목적: session 계층의 public contract와 simulation 호환 레이어를 다룬다.

선행 문서: `01-OVERVIEW.md`
## 1) `internal/session/store.go`

### 변경 목적
- session 패키지가 `cliproxy.TokenUsage`를 직접 알지 않도록 계층 결합을 끊는다.
- 이후 provider가 바뀌어도 세션 저장 인터페이스가 흔들리지 않게 만든다.

### 코드

```go
package session

import (
    "context"
    "errors"
    "fmt"
    "time"

    "github.com/valkey-io/valkey-go"
)

var errStoreUnavailable = errors.New("session store unavailable")

type Usage struct {
    InputTokens     int `json:"inputTokens,omitempty"`
    OutputTokens    int `json:"outputTokens,omitempty"`
    TotalTokens     int `json:"totalTokens,omitempty"`
    CachedInput     int `json:"cachedInput,omitempty"`
    ReasoningOutput int `json:"reasoningOutput,omitempty"`
}

type Turn struct {
    Role      string    `json:"role"`
    Content   string    `json:"content"`
    CreatedAt time.Time `json:"createdAt"`
}

type Session struct {
    Summary string `json:"summary,omitempty"`
    Turns   []Turn `json:"turns"`
}

type Store struct {
    client    valkey.Client
    ttl       time.Duration
    maxRecent int
    memoryV2  *memoryV2Runtime
}

func NewStore(client valkey.Client, ttl time.Duration, maxRecent int) *Store {
    store := &Store{client: client, ttl: ttl, maxRecent: maxRecent}
    if client != nil {
        store.memoryV2 = newMemoryV2Runtime(client, ttl)
    }

    return store
}

func (s *Store) Load(ctx context.Context, roomID, threadID, userID string) (Session, error) {
    client, err := s.clientOrError()
    if err != nil {
        return Session{}, fmt.Errorf("load session client: %w", err)
    }

    if client == nil {
        return Session{}, nil
    }

    session, err := s.loadMemoryV2(ctx, sessionScopeID(roomID, threadID, userID))
    if err != nil {
        return Session{}, fmt.Errorf("load session: %w", err)
    }

    return session, nil
}

func (s *Store) AppendTurnPair(ctx context.Context, roomID, threadID, userID, prompt, answer string, usage Usage, model string) error {
    client, err := s.clientOrError()
    if err != nil {
        return fmt.Errorf("append turn pair client: %w", err)
    }

    if client == nil {
        return nil
    }

    if err := s.appendMemoryV2(ctx, sessionScopeID(roomID, threadID, userID), roomID, userID, prompt, answer, usage, model); err != nil {
        return fmt.Errorf("append turn pair: %w", err)
    }

    return nil
}

func (s *Store) AppendTurnPairManaged(ctx context.Context, sessionID, roomID, userID, prompt, answer string, usage Usage, model string) error {
    client, err := s.clientOrError()
    if err != nil {
        return fmt.Errorf("append managed turn pair client: %w", err)
    }

    if client == nil {
        return nil
    }

    if err := s.appendMemoryV2(ctx, sessionScopeID(sessionID, "", ""), roomID, userID, prompt, answer, usage, model); err != nil {
        return fmt.Errorf("append managed turn pair: %w", err)
    }

    return nil
}

func (s *Store) Reset(ctx context.Context, roomID, threadID, userID string) error {
    client, err := s.clientOrError()
    if err != nil {
        return fmt.Errorf("reset session client: %w", err)
    }

    if client == nil {
        return nil
    }

    if err := s.memoryV2.repo.DeleteSession(ctx, sessionScopeID(roomID, threadID, userID)); err != nil {
        return fmt.Errorf("reset memoryv2 session: %w", err)
    }

    return nil
}

func (s *Store) clientOrError() (valkey.Client, error) {
    if s == nil {
        return nil, errStoreUnavailable
    }

    if s.client == nil {
        return nil, errStoreUnavailable
    }

    return s.client, nil
}

func sessionKey(roomID, threadID, userID string) string {
    return "chatbot:session:{" + sessionScopeID(roomID, threadID, userID) + "}"
}
```

---

---

## 2) `internal/simstate/session_store.go`

### 변경 목적
- session 인터페이스 시그니처 변경을 수용하되, simulation semantics는 유지한다.

### 치환할 함수

```go
func (s *SessionStore) AppendTurnPair(ctx context.Context, roomID, threadID, userID, promptText, answer string, _ session.Usage, _ string) error {
    client, err := s.clientOrError()
    if err != nil {
        return fmt.Errorf("append simulation session client: %w", err)
    }

    key := sessionKey(roomID, threadID, userID)
    now := time.Now().UTC()
    payloads := make([]string, 0, 2)

    for _, turn := range []session.Turn{
        {Role: "user", Content: promptText, CreatedAt: now},
        {Role: "assistant", Content: answer, CreatedAt: now},
    } {
        raw, err := jsonx.Marshal(turn)
        if err != nil {
            return fmt.Errorf("encode simulation session turn: %w", err)
        }

        payloads = append(payloads, string(raw))
    }

    builder := client.B()

    results := client.DoMulti(ctx,
        builder.Lpush().Key(key).Element(payloads...).Build(),
        builder.Ltrim().Key(key).Start(0).Stop(int64((s.maxRecent*2)-1)).Build(),
        builder.Expire().Key(key).Seconds(int64(s.ttl.Seconds())).Build(),
    )
    for _, result := range results {
        if err := result.Error(); err != nil {
            return fmt.Errorf("append simulation session: %w", err)
        }
    }

    return nil
}

func (s *SessionStore) AppendTurnPairManaged(ctx context.Context, sessionID, _, _, promptText, answer string, usage session.Usage, model string) error {
    return s.AppendTurnPair(ctx, sessionID, "", "", promptText, answer, usage, model)
}
```

---
