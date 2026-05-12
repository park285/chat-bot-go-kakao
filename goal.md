 chat-bot-go-kakao

  1. 멘션 이름 해석을 offset-first로 재정리
     현재 internal/bot/incoming_mentions.go:43에서 attachment의 At/Len을 보존하지만, 실제 prompt 이름 추출은 internal/bot/incoming_mentions.go:112입니다. 다중
     멘션, 이모지, 한글 조합, attachment 순서 불일치에서 표시명이 틀릴 수 있습니다.
     권장: At offset 우선, 실패 시 ordinal fallback. 테스트는 다중 멘션/이모지/잘못된 offset 케이스 추가.
  2. 채팅 통계 도메인 분리
     internal/bot/chat_stats.go:49에 command handling, pagination fetch, payload decode, timestamp 단위 추론, event type 분류, nickname fallback이 한 파일에
     묶여 있습니다. 특히 internal/bot/chat_stats.go:153, internal/bot/chat_stats.go:204, internal/bot/chat_stats.go:302이 독립 책임입니다.
     권장: chat_stats_events.go, chat_stats_aggregate.go, chat_stats_history.go로 분리.
  3. nickname history formatter 공통화
     internal/bot/chat_stats_render.go:112가 who_handler.go 쪽 helper인 nicknameHistoryDisplayValue에 의존합니다. 기능상 동작은 맞지만 command 간 숨은 결합입
     니다.
     권장: nickname_history_format.go 같은 공통 파일로 이동.
  4. modern gate 규칙 단일 출처화
     AST checker 규칙은 internal/moderncheck/checker.go:93에 있고, grep gate는 scripts/check-go-modernization-gates.sh:50에 따로 있습니다. 지금은 작지만 규칙
     이 늘면 drift가 납니다.
     권장: 규칙 목록을 문서/fixture 또는 Go 쪽 정의에서 생성하도록 정리.
  5. 큰 테스트 파일 분할
     internal/bot/image_handler_test.go 1419줄, internal/bot/summary_handler_test.go 1211줄입니다. 기능별 회귀 추적이 어려워질 수 있습니다.
     권장: command path, attachment/image, chat summary cursor, chat stats로 파일 분리.

  hololive-bot

  1. config loading 모놀리스 분리
     /root/work/hololive-bot/hololive/hololive-shared/pkg/config/config.go:93의 buildConfig가 서버, Iris, Kakao, scraper, webhook, LLM, CORS를 한 번에 조립합
     니다. 이미 일부 loader는 /root/work/hololive-bot/hololive/hololive-shared/pkg/config/config_env_loaders.go:36에 있지만 server/scraper/webhook은 아직 본문
     에 큽니다.
     권장: loadServerConfig, loadScraperConfig, loadWebhookConfig, loadNotificationConfig 추출. 가장 효과 큽니다.
  2. summarizer cache key error 처리
     /root/work/hololive-bot/hololive/hololive-llm-sched/internal/service/majorevent/summarizer/summarizer_cache_key.go:47에서 marshal 실패 시 "marshal-error"
     문자열을 hash처럼 반환합니다. 실제 실패 가능성은 낮지만, 실패가 캐시 키 충돌로 숨습니다. 호출부는 /root/work/hololive-bot/hololive/hololive-llm-sched/
     internal/service/majorevent/summarizer/summarizer.go:122입니다.
     권장: buildSummaryCacheKey(...)(string, error)로 바꾸고 실패 시 cache bypass 또는 empty result로 명시 처리.
  3. alarm key namespace 판별 규칙 객체화
     /root/work/hololive-bot/hololive/hololive-shared/pkg/service/alarm/cache_warm.go:144의 isRoomAlarmCacheKey가 많은 special key exclude 목록을 직접 가집니
     다. 새 alarm namespace가 늘 때 누락 위험이 큽니다.
     권장: alarm/keys 패키지에 IsReservedAlarmKey, IsRoomAlarmKey를 두고 테스트를 그쪽으로 모으기.
  4. Valkey batch helper 공통화
     DelMany chunking은 /root/work/hololive-bot/hololive/hololive-shared/pkg/service/cache/service.go:260에 들어갔고, member name batch는 /root/work/hololive-
     bot/hololive/hololive-shared/pkg/service/notification/alarm_cache.go:271에 있습니다. batch 패턴이 늘고 있습니다.
     권장: cache.BatchHGet, cache.DelMany 정책/크기 테스트를 cache package 책임으로 더 모으기.
  5. YouTube poll target refresher 상태 머신 분리
     /root/work/hololive-bot/hololive/hololive-stream-ingester/internal/runtime/youtube_poll_target_refresh.go:19의 refresher가 operational channel fallback,
     alarm registry version, cache-only grace, scheduler sync를 한 구조체에서 처리합니다.
     권장: registryVersionSource, targetResolver, schedulerSyncer로 분리하면 recovery/캐시 정책 테스트가 쉬워집니다.
  6. Stellive/Chzzk merge orchestration 분리
     /root/work/hololive-bot/hololive/hololive-kakao-bot-go/internal/service/streamfeed/service.go:52와 /root/work/hololive-bot/hololive/hololive-kakao-bot-
     go/internal/service/streamfeed/service.go:85에 org stream 조회, Stellive 판별, Chzzk 조회, cache, merge가 섞여 있습니다.
     권장: stelliveMergeSource 또는 chzzkScheduleMerger로 추출.
  7. YouTube outbox dispatcher 파일 축소
     /root/work/hololive-bot/hololive/hololive-shared/pkg/service/youtube/outbox/dispatcher_send.go:85에 grouping, payload validation, delivery send
     orchestration이 함께 있습니다. 파일도 965줄입니다.
     권장: dispatcher_grouping.go, dispatcher_payload_validation.go, dispatcher_send_flow.go로 분리.

  우선순위는 제가 보기엔 이 순서입니다.

  1. chat-bot-go-kakao mention offset-first resolver
  2. hololive-bot config loader 분리
  3. hololive-bot summarizer cache key error 반환
  4. chat-bot-go-kakao chat stats 분리
  5. hololive-bot alarm key namespace 판별 공통화
  6. hololive-bot YouTube poll target refresher 상태 머신 분리
  7. 테스트 파일/dispatcher 파일 분할 작업들