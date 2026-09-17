# LaTeX 렌더러 후속 보완

기준 커밋은 `56f5ffe5b`이며, 기존 aligned 지원 후 재현된 변환 문제를 보완합니다. 소유자는 `internal/platform/plaintext/latex`입니다. 새 런타임 의존성이나 모델 호출, 비밀 설정 변경은 없습니다. Fallback delta: none. 미지원·불완전 수식 전체 원문 보존 계약을 유지합니다.

## 수정 범위

- 행·열 분리보다 먼저 이스케이프를 구분하여 주석을 제거합니다. 주석 안 `&`, `\\`, 환경 종료·중괄호가 내용으로 되살아나지 않습니다. 주석 제거로 제어어와 다음 줄 문자가 다른 명령으로 합쳐지지 않게 합니다.
- `\\*`, `\\[2pt]`, `\\*[-.5em]` 배치 제어를 소비합니다. AMS 환경의 공백 뒤 `[x]`는 수식으로 보존하고 기본 array의 공백 처리 차이도 구분합니다. 알 수 없는 길이 매크로는 추측하지 않고 원문을 보존합니다.
- 이름 있는 함수와 인수의 경계를 유지합니다. `sin x`, `log₂ 8`, `rank A`를 출력하고 `sin(x)`는 유지합니다. `cases`의 텍스트 조건에는 영어 `if`를 새로 붙이지 않습니다.
- 한 행의 여러 정렬 등식 쌍을 세미콜론으로 분리하여 인접 등식이 곱처럼 붙지 않도록 합니다.
- equation/star, split, gathered, multline/star, alignat/star, alignedat, matrix, smallmatrix, Bmatrix, vmatrix, Vmatrix, 기본 array를 지원합니다. alignat의 열 쌍 개수·array의 l/c/r 열 명세를 소비하고 초과 열·잘못된 옵션을 거부합니다.
- tfrac, cfrac 및 l/r 옵션, 누락된 그리스 문자와 꺾쇠 괄호, operatorname의 별표, 연산자의 limits/nolimits/displaylimits를 지원합니다.

## 검증

`latex_followup_test.go`는 오변환, 추가 문법, 중첩, 잘못된 옵션의 정확한 기대값을 검증합니다. `math_followup_test.go`는 실제 `RenderPlain(RenderMathMarkdown(input))` 경로에서 주석·행 제어·조건·함수·중첩 환경·행렬·미지원 원문·코드 블록을 검증합니다. 기존 사용자 aligned 예제 및 위치 옵션 테스트도 유지합니다. 퍼즈 입력에는 주석·행 옵션·alignedat·operator limits·미지원 array 명세를 추가했습니다.

실행 검사: plaintext 전체 race, 패키지 golangci-lint, 제한시간 FuzzRenderLaTeX. 발행에는 저장소의 pre-commit 검사와 전체 pre-push gate를 사용하며, 배포 결과는 별도 운영 증거에 기록합니다. 이 문서만으로 원격 발행·배포 성공을 주장하지 않습니다.

## 유지하는 한계

TeX 전체 엔진은 아닙니다. 복잡한 array 명세(`c|c`, `*{2}{c}`, 삽입 매크로), 사용자 정의 명령, `\\[\baselineskip]` 같은 길이 매크로는 원문을 보존합니다. 외부 카카오톡 메시지를 실제 전송하는 검사는 하지 않습니다.

문법 근거: [AMS amsmath 사용자 매뉴얼](https://mirrors.ibiblio.org/CTAN/macros/latex/required/amsmath/amsldoc.pdf), [AMS 환경 구현](https://github.com/latex3/latex2e/blob/develop/required/amsmath/amsmath.dtx), [LaTeX array 구현](https://github.com/latex3/latex2e/blob/develop/base/lttab.dtx).
