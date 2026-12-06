# ChatBotRs 스킬 확장

ChatBotRs 스킬은 `!질문` 답변에만 적용되는, 저장소 소유의 정적 developer 지침입니다. 사용자가 스킬을 선택하거나 변경하는 채팅 명령은 제공하지 않습니다.

## 자산 형식

기본 경로는 `SKILLS_DIR=configs/skills`입니다. 스킬 하나는 다음 구조를 가집니다.

```text
configs/skills/
└── hololive/
    └── SKILL.md
```

`SKILL.md`는 `name`과 `description`만 가진 YAML frontmatter 및 비어 있지 않은 본문으로 구성합니다.

```markdown
---
name: hololive
description: Hololive 멤버, 방송 일정, 진행 중인 방송과 공식 발표를 조회하고 설명합니다.
---
시간에 따라 바뀌는 사실은 native web_search로 확인합니다.
공식 Hololive 채널과 공식 공지를 우선 근거로 사용합니다.
```

`name`은 디렉터리명과 같아야 하며 소문자 영문, 숫자, 단일 하이픈만 사용할 수 있습니다. 앱은 부팅 시 모든 스킬을 읽어 UTF-8, frontmatter field, 이름, 본문, 크기와 symlink 경계를 검증합니다. 잘못된 자산이 하나라도 있으면 해당 설정으로 부팅하지 않습니다.

## 실행 계약

- 설치된 스킬은 이름순으로 하나의 고정 developer prompt가 되어 일반 `!질문`과 이미지가 포함된 `!질문`에 주입됩니다.
- 답변 모델은 각 `description`이 최신 사용자 요청과 명확히 맞을 때만 해당 본문을 적용합니다. 맞지 않는 스킬은 무시합니다.
- system 및 공통 developer 지침은 모든 스킬보다 우선합니다.
- 기존 세션, 페르소나, structured output, 사용량 ledger, durable reply outbox와 native `web_search` 경로를 그대로 사용합니다.
- 별도 스킬 선택 모델 호출은 하지 않으므로 일반 질문의 단일 completion 계약을 유지합니다.
- registry는 프로세스 시작 시 고정됩니다. 자산을 바꾼 뒤 적용하려면 승인된 운영 절차로 서비스를 다시 시작해야 합니다.

`SKILL.md` 자체는 코드를 실행하거나 임의 API를 호출하는 도구가 아닙니다. 현재 스킬이 사용할 수 있는 외부 조회 수단은 일반 질문에 이미 연결된 native `web_search`입니다. 추후 Hololive 전용 API처럼 결정적 조회가 필요하면 별도의 코드 기반 provider를 구현하고 이 registry와 연결해야 합니다.

## 제한

- 설치 스킬: 최대 16개
- `SKILL.md`: 파일당 최대 16 KiB
- 스킬 본문: 최대 12 KiB
- 합성된 전체 스킬 developer prompt: 최대 64 KiB

기본 이미지에는 빈 `configs/skills` 디렉터리가 포함되어 있어, 스킬이 없는 상태에서도 기존 `!질문` 동작은 바뀌지 않습니다. 스킬 주입을 끄려면 설정된 디렉터리를 비워 둡니다.
