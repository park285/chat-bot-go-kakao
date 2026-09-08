# 일반톡 Markdown 변환 확대 조사

조사 범위는 `shared-go/pkg/kakaoformat`, ChatBotGo의 `internal/platform/plaintext`, 일반톡·오픈채팅 전송 어댑터와 Hololive의 공용 렌더러 호출부입니다. 기존 `DEC-20260907-latex-markdown-semantic-preservation`의 원문·의미 보존 요구를 적용했습니다. Goldmark v1.8.5 추가와 교체안 적용을 묻는 질문에 사용자가 `ㄱㄱ`로 승인하여, 아래 변경을 실제 작업 트리에 적용했습니다.

## 재현 결과

| 범위 | 확인한 문제 | 수정 위치 |
| --- | --- | --- |
| 강조 경계 | `**988원**이었다는`에서 닫는 별표를 놓쳐 뒤 강조까지 묶음 | shared-go 문법 구조 해석·평문 표시 |
| 강조 중첩 | `**굵게 *기울임***`의 괄호가 교차하고, 영어 굵게·기울임이 합쳐지지 않음 | shared-go 강조 표시 |
| 문단·목록·표 셀 | 별도 문단이나 셀의 별표가 서로 연결되어 본문·열 제목·행 번호까지 강조됨 | shared-go 문단·셀별 표시 |
| 링크 | 중첩된 링크 제목과 참조형 링크를 처리하지 못하고, tooltip 제목·목적지의 꺾쇠를 실제 주소에 붙임 | shared-go 링크 표시 |
| 제목·목록 | 들여쓴 제목, 닫는 `#`, Setext 제목, 인용 안 목록, `+ [x]`, `1)` 처리 누락 | shared-go 블록 표시 |
| 표 | 바깥 파이프 없는 표 미인식, 빈 제목 열 및 한도 초과 행·열 누락, 잘못된 구분 행 오인식 | shared-go 표 표시·원문 보존 |
| 코드 블록 | 넓은 fence 내부의 코드 블록을 찾으면서 그 앞뒤 본문과 끝의 빈 줄을 제거함 | shared-go와 ChatBotGo 작업 트리 수정 |
| 잘못된 입력 | 잘못된 UTF-8을 일부 치환하면서 원래 바이트가 달라짐 | shared-go와 ChatBotGo 작업 트리 수정 |

문법 판단에는 [CommonMark 0.31.2](https://spec.commonmark.org/0.31.2/)와 [GFM의 표·작업 목록 규칙](https://github.github.com/gfm/)을 사용했습니다. 코드 원문, URL 안 별표·밑줄, 한글 강조 괄호와 유니코드 영문·숫자 표시에는 저장소의 기존 계약과 회귀 테스트를 우선했습니다.

## 현재 작업 트리에 적용한 내용

- 겹친 코드 fence를 벗기는 기존 동작을 본문 전체가 하나의 fence인 경우로 제한했습니다.
- 코드 끝의 줄 구분자 하나만 정리하여 본문 내부의 빈 줄을 보존했습니다.
- `Render`와 `RenderMarkdown`은 NUL과 잘못된 UTF-8 입력을 그대로 반환합니다.
- 코드 보존·잘못된 입력 회귀와 수식에서 나온 `&amp;`, `0)`, `0.`의 문자 보존 회귀를 추가했습니다.

## 적용한 렌더러

Goldmark v1.8.5가 문법 구조를 해석하고 공용 렌더러가 그 구조를 카카오 표시용 평문으로 바꿉니다. 이 버전은 작업공간 `tools/decisions/go.mod`에서 이미 사용 중이며, 캐시의 `go.mod`와 `LICENSE`에서 추가 전이 의존성이 없는 MIT 라이브러리임을 확인했습니다. 승인한 버전 하나만 `shared-go/go.mod`와 `go.sum`에 추가했습니다.

- 문법 구조·표시: `shared-go/pkg/kakaoformat/parsed.go`
- URL 리터럴: `shared-go/pkg/kakaoformat/url_parser.go`
- 회귀: `shared-go/pkg/kakaoformat/parsed_test.go`, `emphasis_test.go`, `structure_test.go`

기존 순차 치환 경로는 제거하고, 중첩 강조는 구조와 상속된 글꼴을 기준으로 처리합니다. 문단과 표 셀은 각각 변환하여 강조가 경계를 넘지 않게 합니다. 링크 제목과 목적지를 분리하고 URL 자체는 글꼴 변환에서 제외합니다.

표는 기존 32열·200행 및 메시지당 4,000줄의 표 표시 확장 예산을 유지합니다. 한도를 넘거나 헤더보다 많은 셀에 데이터가 있으면 해당 표 원문 전체를 남깁니다. 빈 헤더는 `열 1`과 같은 열 번호로 표시해 내용을 누락하지 않습니다. 최종 검토에서 재현한 마지막 빈 행·닫히지 않은 백틱 뒤 추가 셀의 누락과 인용 안 표의 오인식도 보완했습니다.

Fallback delta: 표 한도 초과·추가 셀 데이터에서 해당 표 원문 전체를 반환합니다. 행·열을 조용히 버리던 동작을 변경했으며 `TestOversizedTablesPreserveAllData`, `TestTableBudgetPreservesLaterTables`, `TestOversizedTableKeepsEmptyLastRow` 및 구조 회귀로 검증했습니다. 이 경로는 kakaoformat이 소유하며, 예산 안에서 모든 데이터를 표시하는 계약을 변경할 때 재검토합니다. 재시도·전송 대체 경로는 추가하지 않았습니다.

## 실제 검증

작업 트리에서 다음 검사가 통과했습니다.

- shared-go `go test ./pkg/kakaoformat -count=1`, `GOWORK=off go test -race ./pkg/kakaoformat -count=1` 및 해당 패키지 lint.
- shared-go `GOWORK=off go mod tidy -diff`. 새 checksum 두 줄의 순서만 정리했습니다.
- shared-go `govulncheck ./pkg/kakaoformat`: 알려진 취약점이 보고되지 않았습니다.
- ChatBotGo 수식·Markdown 패키지와 일반톡·오픈채팅 전송 경로 테스트.
- Hololive alarm-worker의 `IrisMessageSender`와 API의 Markdown 전송·방 분기 테스트.
- ChatBotGo `scripts/pre-commit-go-checks.sh`와 `internal/platform/plaintext`, `internal/app`의 별도 lint. 스테이징하지 않아 생략되는 patch lint는 별도 패키지 lint로 보완했습니다.
- 두 저장소의 `git diff --check`.

기존·추가 회귀 테스트와 별도로 Markdown 입력 퍼징과 코드 구간 밖 한 줄 이스케이프 입력의 퍼징을 수행했습니다. 후자의 검증 중 빈 순서 목록 `0)`에 필요한 이스케이프 누락을 찾아 수정했습니다. 공백만 있는 입력은 기존의 원문 반환 계약을 따르며, 들여쓰기 코드 문서는 코드 밖 삽입이라는 이스케이프 계약의 검증 대상에서 제외합니다.

이 절은 최초 로컬 검증 기록이며, 소비자 검증에는 `go.work`로 연결한 수정 shared-go를 사용했습니다. 이후 승인된 정식 모듈 발행·서명 검증, 소비자 전체 검사와 운영 반영은 iris-stack의 `docs/agent-workflows/evidence/2026-09-09-markdown-renderer-release-deploy.md`에 별도로 기록합니다. 실제 카카오톡 앱 화면은 로컬 검사로 확인한 범위에 포함하지 않습니다.
