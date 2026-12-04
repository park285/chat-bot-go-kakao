# 메시지 서식 변환

사용자가 보낸 Markdown과 수식을 일반 답변과 같은 전송 경로로 표시한다.

## 하위 기능

변환 사용법, 내용 변환, 일반 채팅과 오픈채팅 전송 형식.

## 사용자 경로

`!변환` 또는 `!변환 <텍스트>`. [처리기](../../chatbot/src/bot/service/commands/convert.rs)는 LLM을 호출하지 않고 `plaintext.RenderMathMarkdown`으로 수식만 변환한다. 나머지 Markdown과 코드 원문은 유지하며, 오픈채팅은 Iris RichText로, 일반채팅과 방 유형이 확인되지 않은 방은 일반 텍스트로 전송한다.

## verify 스크립트로 구동

```bash
scripts/verify/chatbotgo-runtime.sh message '!변환 원문' '원문'
```

일반방에서 보존되어야 할 원문을 넣고 답장 `type`과 `data`를 확인한다. 여러 줄 입력은 하나의 셸 인자로 인용한다.

## 함정

일반채팅의 평문 표현은 고정한 `shared-go` 버전의 `kakaoformat.Render`를 따른다. 수식의 지수·집합·행렬 표기는 유지한다. 이 예의 무서식 원문 왕복은 전체 수식·서식 변환이나 카카오 화면 배치를 검증하지 않는다. 코드와 링크 목적지에 들어 있는 수식 문법은 변환하지 않는다.
