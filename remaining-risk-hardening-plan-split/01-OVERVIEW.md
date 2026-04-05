# 개요와 핵심 목표

목적: 문서 전체의 목적과 이번 hardening의 핵심 축을 짧게 설명한다.

선행 문서: 없음
# Remaining-risk hardening patch set

이 문서는 2026-04-05 change log가 이미 반영되어 있다는 전제에서, 그 위에 **남아 있는 리스크만** 반영하는 업데이트 코드 수정안이다.

중점은 다섯 가지다.

1. `structured output`를 실제로 `memory patch` 경계까지 전달한다.
2. 사용자에게 보여주는 답변과 세션/메모리에 저장하는 답변을 분리한다.
3. `actual model`을 `cliproxy -> bot -> session memory`까지 보존한다.
4. 법령 경로를 일반 질의와 같은 managed-session lane으로 정렬한다.
5. memoryv2의 trigger / validator / id generation / Lua script 정합성을 강하게 만든다.

아래 코드는 “파일별로 그대로 치환하거나 추가”하는 방식으로 작성했다. 실제 브랜치에서 약간의 import 정리와 gofmt는 필요할 수 있지만, 의도적으로 compile path를 맞춘 형태로 작성했다.

---
