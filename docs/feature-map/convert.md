# 메시지 서식 변환

사용자가 보낸 Markdown을 카카오에서 읽기 좋은 본문으로 바꾼다.

## 하위 기능

변환 사용법, 내용 변환, 일반 채팅과 오픈채팅 전송 형식.

## 사용자 경로

`!변환` 또는 `!변환 <텍스트>`. [처리기](../../internal/bot/convert_handler.go)는 LLM 대신 `plaintext.RenderKakao`를 사용한다.

## verify 스크립트로 구동

```bash
scripts/verify/chatbotgo-runtime.sh message '!변환 원문' '원문'
```

일반방에서 보존되어야 할 원문을 넣고 답장 `type`과 `data`를 확인한다. 여러 줄 입력은 하나의 셸 인자로 인용한다.

## 함정

일반방의 굵은 숫자와 기호가 입력 Markdown의 바이트열과 다를 수 있다. 이 예의 무서식 원문 왕복은 전체 수식·서식 변환이나 카카오 화면 배치를 검증하지 않는다.
