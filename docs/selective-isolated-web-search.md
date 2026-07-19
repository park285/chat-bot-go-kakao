# Native web search migration

이 문서는 이전 `selective_isolated` 설정의 검색 경로를 설명하던 파일입니다. 현재 지원 계약은 [`native-web-search.md`](native-web-search.md)이며 `WEB_SEARCH_MODE=selective_isolated`, `WEB_SEARCH_DECISION_TIMEOUT`, `WEB_SEARCH_RESEARCH_TIMEOUT`은 더 이상 현재 설정이 아닙니다.

현재 일반 답변은 `WEB_SEARCH_MODE=native`일 때 OpenAI Responses 호환 provider의 native `web_search`를 한 completion 안에서 `auto`로 사용할 수 있습니다. 별도 decision, research, synthesis, audit 호출은 실행하지 않습니다.
