# 세션 모델 alias UX hardening

목적: user-facing model alias normalization과 collision 방어를 다룬다.

선행 문서: `30-ANSWER-PIPELINE.md`
## 19) `internal/bot/session_handler.go`

### 변경 목적
- user-facing alias 충돌을 startup 시점에 차단한다.
- 표시 목록도 dedupe해서 보여준다.

### helper 추가/치환

```go
func userFacingModelName(model string) string {
    trimmed := strings.TrimSpace(model)
    if len(trimmed) == 0 {
        return trimmed
    }

    if strings.HasPrefix(strings.ToLower(trimmed), "gemini-") {
        return trimmed[len("gemini-"):]
    }

    return trimmed
}

func userFacingModelNames(models []string) []string {
    seen := map[string]struct{}{}
    out := make([]string, 0, len(models))

    for _, model := range models {
        display := userFacingModelName(model)
        key := strings.ToLower(strings.TrimSpace(display))
        if key == "" {
            continue
        }

        if _, ok := seen[key]; ok {
            continue
        }

        seen[key] = struct{}{}
        out = append(out, display)
    }

    return out
}

func normalizeUserFacingModelName(model string) string {
    return strings.ToLower(strings.TrimSpace(userFacingModelName(model)))
}

func validateUserFacingModelAliases(models []string) error {
    seen := map[string]string{}

    for _, model := range models {
        canonical := strings.TrimSpace(model)
        if canonical == "" {
            continue
        }

        display := normalizeUserFacingModelName(canonical)
        if display == "" {
            continue
        }

        if prev, ok := seen[display]; ok && !strings.EqualFold(prev, canonical) {
            return fmt.Errorf("ambiguous user-facing model alias %q: %q vs %q", display, prev, canonical)
        }

        seen[display] = canonical
    }

    return nil
}

func (s *Service) canonicalModel(input string) (string, bool) {
    normalizedInput := normalizeUserFacingModelName(input)

    for _, allowed := range s.sessionAllowedModels {
        if strings.EqualFold(allowed, input) || strings.EqualFold(normalizeUserFacingModelName(allowed), normalizedInput) {
            return allowed, true
        }
    }

    return "", false
}
```

### 표시부 치환 포인트

```go
model := metas[0].Model
if model == "" {
    model = s.messages.Get("bot.session.model_default_label")
} else {
    model = userFacingModelName(model)
}

...
messageprovider.P("Models", strings.Join(userFacingModelNames(s.sessionAllowedModels), ", "))
```

### set 응답 치환 포인트

```go
s.messages.Get("bot.session.model_set", messageprovider.P("Model", userFacingModelName(canonical)))
```

---
