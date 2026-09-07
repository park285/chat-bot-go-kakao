# LaTeX·Markdown 보완 검증

`DEC-20260907-latex-markdown-semantic-preservation`에 따른 로컬 구현·검증 기록입니다. 이전 [적대적 리뷰](2026-09-07-latex-markdown-adversarial-review.md)의 재현 사례를 기준으로 수정했습니다.

실행 기록은 `PLN-20260907-latex-markdown-remediation`이 소유합니다.

## 변경 내용

- `RenderMath`와 `RenderMarkdown`을 독립 단계로 유지하고 `RenderKakao`에서만 조합합니다. 일반 답변은 수식 단계만 거친 뒤 기존 방별 전송 방식을 따릅니다. 세션에는 생성 원문을 저장합니다.
- 코드 fence와 code span, 들여쓰기 코드, 링크 목적지, URL, 이스케이프된 달러 기호를 보호합니다. 중첩 목록과 인용문 표시도 기존 회귀로 확인했습니다.
- LaTeX는 단일 커서로 명령 전체와 인자를 읽습니다. 접두사 치환과 반복적인 전체 문자열 재구성을 제거했습니다. 대소문자·첨자·분모 묶음·분수 전체의 지수·집합 구분자를 보존합니다.
- `align`은 입력에 있는 관계 연산자만 출력합니다. 잘못된 중복 등호를 기대하던 fixture도 수정했습니다.
- 미지원·불완전·재귀 해석 깊이 제한 초과 수식은 구분자를 포함한 원문을 반환합니다. 일반 괄호 안의 설명 문장은 명시적인 LaTeX 명령만 변환합니다.
- shared-go `pkg/kakaoformat`도 URL의 균형 괄호를 인식하고, 링크 목적지가 강조문 처리로 바뀌지 않게 보호합니다. 공개 API나 의존성 버전은 변경하지 않았습니다.

## 결과

| 항목 | 결과 |
| --- | --- |
| 최초 적대적 재현 24개 | 모두 통과. 회귀는 `internal/platform/plaintext/adversarial_test.go`가 소유합니다. |
| 수식·Markdown 기존 테스트 및 추가 의미 보존 테스트 | 통과 |
| 오픈채팅·일반채팅 전송 및 저장 원문 테스트 | 통과 |
| bot 변환기 `go test -race ./internal/platform/plaintext/... -count=1 -timeout=60s` | 통과 |
| shared-go `go test -race ./pkg/kakaoformat -count=1` | 통과 |
| LaTeX 퍼징 10초, worker 2개 | 32,726회 실행, 실패 없음 |
| 최종 코드 보존 퍼징 10초, worker 2개 | 155,710회 실행, 실패 없음 |
| 변경 패키지 golangci-lint | bot 변환기·app·bot(격리 복사본), shared-go 모두 0 issues |
| 전체 pre-commit 검사 | 최종 변경을 반영한 격리 복사본에서 통과 |
| 결정 카탈로그 검사 | 통과, 미분류 결정 제목 0개 |

재현·검증 명령은 다음과 같습니다.

```bash
# chat-bot-go-kakao
go test ./internal/platform/plaintext/... -count=1
go test ./internal/app ./internal/bot -run 'TestAnswerMath|TestRoomAware|TestBuildReplyRuntime|TestServiceRendersMath|TestServiceAppliesPlaintextRenderer' -count=1
go test -race ./internal/platform/plaintext/... -count=1 -timeout=60s
go test ./internal/platform/plaintext/latex -run '^$' -fuzz '^FuzzRenderLaTeX$' -fuzztime=10s -parallel=2
go test ./internal/platform/plaintext -run '^$' -fuzz '^FuzzRenderMathCodePreservation$' -fuzztime=10s -parallel=2
golangci-lint run ./internal/platform/plaintext/... ./internal/app ./internal/bot
uv run --offline --no-sync bash ./scripts/pre-commit-go-checks.sh

# shared-go
go test -race ./pkg/kakaoformat -count=1
golangci-lint run ./pkg/kakaoformat
```

공유 작업 트리의 전체 검사는 별도로 수정 중인 세션 테스트의 함수명 변경에 따른 생성 테스트 목록 불일치, `thread_question_isolation_test.go`의 서식 차이로 실패했습니다. 해당 파일을 수정하지 않고 HEAD에 이번 작업의 코드만 적용한 별도 복사본으로 검사 범위를 분리했습니다. 원래 작업 트리에서는 변환기·호출 경로와 shared-go를 함께 검증했습니다.

격리 복사본에서는 구조 검사, modern Go 검사, formatter diff, go fix drift, 전체 go vet, 로그 개인정보 검사가 통과했습니다. 스테이징한 변경이 없어 pre-commit의 staged patch lint는 생략됐으며, 변환기·app·bot 패키지 lint를 별도로 실행해 0 issues를 확인했습니다.

## 큰 입력

같은 `\frac{1}{2}+` 반복 입력을 처리한 로컬 단일 측정입니다. 출력 전체가 기대값과 같음을 검사했으며 프로세스 테스트 제한은 30초입니다.

| 분수 수 | 입력 바이트 수 | 수정 후 관측 시간 |
| --- | --- | --- |
| 4,096 | 49,152 | 약 9 ms |
| 8,192 | 98,304 | 약 18 ms |
| 16,384 | 196,608 | 약 30 ms |
| 32,768 | 393,216 | 약 61 ms |
| 87,381 | 1,048,572 | 약 165 ms |

32,768개 입력의 이전 관측은 약 1.37초였습니다. 이는 환경에 의존하는 로컬 관측이며 운영 응답 시간 보장은 아닙니다. 과도하게 깊은 중첩 식은 원문 보존을 별도로 검증했습니다.

## 범위

이 결과는 재현 사례, 기존 계약, 추가 회귀 및 제한된 퍼징에 대한 검증입니다. TeX·CommonMark 전체 문법의 적합성 증명은 아닙니다. 운영 전송이나 실제 KakaoTalk 앱 렌더링을 검증한 것은 아닙니다.

커밋·라이브러리 릴리스·의존성 버전 갱신·배포는 수행하지 않았습니다. shared-go 수정은 워크스페이스 소스 검증에 포함됐으며 운영 반영에는 해당 라이브러리 변경을 릴리스하고 소비 버전을 반영해야 합니다.
