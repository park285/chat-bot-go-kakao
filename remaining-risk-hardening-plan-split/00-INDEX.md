# 분할 번들 인덱스

이 번들은 기존 `remaining-risk-hardening-plan.md`를 LLM이 읽기 쉬운 작은 문서 단위로 나눈 것이다.

기본 원칙은 세 가지다.

1. 각 파일은 하나의 관심사만 다룬다.
2. 각 파일은 선행 의존 문서를 명시한다.
3. 코드 블록은 원문을 유지하되, 읽는 순서를 고정한다.

## 권장 읽기 순서

- `01-OVERVIEW.md`: 문서 전체의 목적과 이번 hardening의 핵심 축을 짧게 설명한다.
- `10-SESSION-BOUNDARY.md`: session 계층의 public contract와 simulation 호환 레이어를 다룬다.
- `20-CLIPROXY-AND-PATCH-ADAPTER.md`: CompletionResult에 actual model을 실어 나르고, memory patch adapter가 structured output과 usage를 제대로 전달하도록 만든다.
- `30-ANSWER-PIPELINE.md`: 사용자에게 보여줄 답변과 세션에 저장할 답변을 분리하고, actual model과 usage가 ask 경로를 통해 보존되게 만든다.
- `40-LAW-PATH.md`: law 경로가 일반 ask 경로와 같은 managed-session lane을 보도록 맞춘다.
- `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md`: usage/model 저장, async compaction 진입, dynamic context window 결정을 한 묶음으로 다룬다.
- `60-MEMORYV2-VALIDATION-MERGE-BRIEF.md`: patch 검증 강화를 하고, ID 생성과 brief 렌더링을 안정화한다.
- `70-MEMORYV2-STORAGE-SCRIPTS.md`: append Lua를 single source로 맞추고, repo append contract와 메타 정합성을 강화한다.
- `80-SESSION-MODEL-ALIAS.md`: user-facing model alias normalization과 collision 방어를 다룬다.
- `90-TESTS-AND-ROLLOUT.md`: 추가 테스트 목록과 안전한 적용 순서를 정리한다.

## LLM에 줄 때 권장 방식

작업 범위가 좁으면 전체 번들을 넣지 말고, 아래처럼 필요한 파일만 넣는 편이 좋다.

- 세션 저장/계층 계약 수정: `01`, `10`, `30`, `50`
- cliproxy / structured output / patch generator: `01`, `20`, `30`, `50`
- law 경로 수정: `01`, `30`, `40`
- memoryv2 validator / merge / Lua: `01`, `50`, `60`, `70`
- session model alias UX: `01`, `80`, `90`

## 파일 의존 그래프

- `01-OVERVIEW.md` ← 없음
- `10-SESSION-BOUNDARY.md` ← `01-OVERVIEW.md`
- `20-CLIPROXY-AND-PATCH-ADAPTER.md` ← `01-OVERVIEW.md`, `10-SESSION-BOUNDARY.md`
- `30-ANSWER-PIPELINE.md` ← `01-OVERVIEW.md`, `10-SESSION-BOUNDARY.md`, `20-CLIPROXY-AND-PATCH-ADAPTER.md`
- `40-LAW-PATH.md` ← `30-ANSWER-PIPELINE.md`
- `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md` ← `10-SESSION-BOUNDARY.md`, `20-CLIPROXY-AND-PATCH-ADAPTER.md`, `30-ANSWER-PIPELINE.md`
- `60-MEMORYV2-VALIDATION-MERGE-BRIEF.md` ← `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md`
- `70-MEMORYV2-STORAGE-SCRIPTS.md` ← `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md`, `60-MEMORYV2-VALIDATION-MERGE-BRIEF.md`
- `80-SESSION-MODEL-ALIAS.md` ← `30-ANSWER-PIPELINE.md`
- `90-TESTS-AND-ROLLOUT.md` ← `10-SESSION-BOUNDARY.md`, `20-CLIPROXY-AND-PATCH-ADAPTER.md`, `30-ANSWER-PIPELINE.md`, `40-LAW-PATH.md`, `50-MEMORYV2-STORE-TRIGGER-CONTEXT.md`, `60-MEMORYV2-VALIDATION-MERGE-BRIEF.md`, `70-MEMORYV2-STORAGE-SCRIPTS.md`, `80-SESSION-MODEL-ALIAS.md`