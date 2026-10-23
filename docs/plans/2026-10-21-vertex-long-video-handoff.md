# Vertex 긴 YouTube 영상 진단 역사 기록

기준: 2026-10-21 23:50 KST 진단 결과. 아래 실측·운영 상태·추론·검토안은 당시 기록이며 현재 작업 지시가 아니다. 현재 계약은 [영상 입력 정책](../native-web-search.md#youtube-영상-입력)을 따른다.

## 현재 결정 — 2026-10-23

사용자는 **현재 영상 정책 유지·미배포 full-static 초안 폐기**를 선택했다. 후속 7,823초 추정 방송이 운영 변경 없이 기존 agentic으로 생성·전송에 성공했다는 사용자 관찰을 유지하며, 이를 확인하려고 다시 유료 호출하지 않았다. 직접 API 전환 당시 `ae2c571956b1be9951b5e1e06a7aaa5c1d135ee9`·`f07ca6c7d54e20f90084aca9548f01acfcdadd9b`의 모델·길이별 agentic 선택, 구간 static, 생성 전 static 프레임 상한·admission 전환, 생성 재시도 금지를 그대로 둔다. 초안의 오프라인 요청 구성 결과는 해당 영상의 실제 static 생성 성공 증거가 아니다.

실패 안내 문구와 nil `Runtime` 진행 알림을 막는 테스트 fixture 정리는 전체 게시 게이트·실제 메시지 로더 스모크를 거쳐 2026-10-23 13:29 KST에 `a4efff5edf9cffe9722a9a04a2b36f9d1f3c7a75`로 운영 반영했다. H3 준비 상태·인증 경계·기존 프로필 일치를 확인했으며 새 유료 영상 생성이나 Kakao 발송은 하지 않았다([배포 기록](../../deploy/README.md)).

## 당시 조사 목표

2시간이 넘는 YouTube 영상 질문의 Vertex 실패 원인을 조사하고, 처리 방식(agentic/static)과 fps 선택 규칙의 수정안을 비교했다. 사용자에게 보이는 실패 문구가 원인을 오해하게 만드는 문제도 검토 대상이었다. 아래 선택지는 당시 후보이지 승인된 구현 계획이 아니다.

## 당시 확인한 계약과 조사 범위

- 영상 요청은 SDK 재시도 없이 생성 completion을 한 번만 보낸다([video.go](../../internal/bot/answer/generation/video.go), [native-web-search.md](../native-web-search.md)). 생성 실패 뒤 자동 fallback·재시도는 도입하지 않았다. 생성 전 admission에서 agentic을 static으로 전환하는 기존 동작과 구별한다.
- 처리 증거가 없으면 실패로 끝낸다: static은 양수 VIDEO prompt 사용량, agentic은 탐색 도구 입력 사용량([response.go](../../internal/vertexai/response.go)).
- 사전 집계가 입력 허용 한도(Argon 1,030,480)를 넘으면 생성하지 않는다. 한도 증액이나 검사 생략은 해법으로 채택하지 않았다.
- 진단 실측 프롬프트는 구간 요약 형태였으며, 영상 대사 전문을 생성·번역하는 유료 테스트는 하지 않았다.

## 2026-10-21 당시 운영 상태 (확인한 사실)

- kt032 `chat-bot-go-kakao-chatbotgo-bot-chatbotgo-1`, revision `613157860`, 2026-10-21 18:42 KST 기동.
- `CHAT_PROVIDER=vertex`, `CHAT_MODEL=gemini-4-argon`, `GOOGLE_CLOUD_LOCATION=global`, `VERTEX_THINKING_LEVEL=low`, `WEB_SEARCH_MODE=native`.
- 당시 18:42 배포부터 5분 이상 영상은 agentic, 5분 미만은 static이었다. 그 전에는 모든 영상이 static이었다. 위 revision과 기동 시각은 현재 배포 상태가 아니다.

## 사용량 제한 의심에 대한 결론 (확인한 사실)

- 2026-10-01~10-21 봇 파일 로그에 Vertex `HTTP 429`·`RESOURCE_EXHAUSTED`는 23:22의 1건뿐이다. `rate_limited` 로그 4건은 `stock_cards_failed`로 무관하다.
- GCP Monitoring(`chatbotgo-vertex-4e4e89`) 30일간 quota 초과 이벤트 0건. Argon 호출은 `request_type=shared`이고, 생성 토큰 quota 사용 기록이 없다.
- `global_generate_content_input_tokens_per_minute_per_base_model`의 5,000,000/분·500,000,000/일 한도는 base model `gemini-4-argon-qcd` 전용이다. `gemini-4-argon`의 기본 bucket은 `-1`(프로젝트 한도 없음)이다. 관리자 override도 허용되지 않는다. quota 증설은 해법이 아니다.
- 23:22의 429와 22:59의 500은 stream 도중 오류다. Monitoring은 두 요청 모두 HTTP 200으로 기록했다.
- Gemini API 키(`/home/kapu/work/iris-stack/gemini.env`, `key=` 한 줄, 값 비공개)는 `project-8be48f1e-3c5e-4f0a-ae3`의 새 키라 과거 요청 이력 비교는 의미가 없다. 그 프로젝트의 Argon 한도는 Tier 1 입력 2,000,000/분, Tier 2 8,000,000/분, Tier 3 20,000,000/분이며 실제 tier는 확인하지 못했다.

## 실패·성공 실측 (확인한 사실)

대상 영상: `https://www.youtube.com/watch?v=mxO8GECgCas`(공개 라이브 방송 아카이브, 9,579초 추정). 1fps LOW countTokens는 957,900 tokens(VIDEO 668,780, AUDIO 289,120)로 반복 3회 동일하다.

| 시각 (KST) | 경로 | 요청 | 결과 |
|---|---|---|---|
| 22:42 운영 | 길이 추정 countTokens | 대화 전체 번역 | HTTP 200인데 토큰 0 → `vertex ai response is invalid`([vertexai/video.go](../../internal/vertexai/video.go)). 재현 3회는 모두 정상 |
| 22:58 운영 | agentic | 대화 전체 번역 | 사전 집계 959,942, 60초 뒤 stream 중 `HTTP 500 INTERNAL` |
| 23:02 API 실측 | Vertex agentic | 5구간 요약 | 50.1초 성공, 도구 입력 28,097(VIDEO 27,569), 추론 42,381 |
| 23:03 API 실측 | Gemini API agentic | 5구간 요약 | 47.4초 성공, 도구 입력 26,882, 추론 41,290 |
| 23:20 운영 | agentic | 대화 전체 번역 | 104초 뒤 stream 중 `HTTP 429 RESOURCE_EXHAUSTED` |
| 23:26 API 실측 | Vertex static 1fps | 15분 구간 요약 | 384초 뒤 HTTP 200·`STOP`이지만 입력이 TEXT 76뿐, 영상 누락 |
| 23:34 API 실측 | Vertex static 0.3fps | 15분 구간 요약 | 215초 성공, 입력 503,441(VIDEO 479,287, TEXT 24,154) |

다른 영상의 운영·검증 기록:

| 출처 | 경로 | 규모 | 결과 |
|---|---|---|---|
| 운영 10-21 22:17~22:31 | agentic | 73분(4,396초) | 3/3 성공, 95~207초 |
| 운영 10-20 08:23 | static 1fps | 798,114 tokens(약 7,981초) | 성공 132초 |
| 운영 10-21 00:58~02:21 | static 1fps | 623,930 tokens(약 6,240초) | 2건 성공, 2건 `HTTP 500`(그중 1건은 같은 크기 요청과 동시 진행) |
| live smoke 10-21 (문서 기록) | static | 약 5시간 영상 2개, 0.31·0.29fps | 성공, 994,555·995,635 tokens |
| 후속 운영 10-22 21:13 | agentic | 7,823초 추정 방송(`bB5HkHSQWkI`), 사전 집계 784,378 tokens | 입력 허용 한도 안이었으나 생성 stream HTTP 500 |
| 후속 사용자 관찰 (시각 미기록) | 변경 없는 기존 agentic 운영 경로 | 위 7,823초 추정 방송 | 생성·전송 성공; full-static 초안 보류 후 폐기의 근거 |

후속 방송은 위 10-21 진단 대상(`mxO8GECgCas`, 9,579초 추정)과 별개다. 7,823초 방송의 static 0.69fps 초안은 오프라인 요청 구성만 확인했으며 실제 static 생성 성공 기록은 없다.

## 당시 해석 (추론, 원인 확정 아님)

- 당시에는 사용량 제한보다 Vertex가 약 2시간 40분 영상을 1fps 전체로 처리하지 못하는 문제가 의심되었다. static 영상 누락과 agentic 전 구간 요청의 stream 500·429가 근거였지만, 모든 긴 영상 요청이 실패한다는 결론은 아니다. 이후 같은 영상이 변경 없는 agentic 운영 경로에서 성공했다는 사용자 관찰 때문에 이 실패만으로 full-static 전환을 정당화하지 않는다.
- 프레임 수가 한계를 가른다는 가설이었다. 성공 사례는 2,874·약 5,400·5,580·7,981장, 실패는 9,579장이다. 6,240장에서 500이 두 번 난 기록도 있어 확정되지 않았다.
- 0.3fps 응답의 VIDEO 479,287은 0.3×668,780+289,120=489,754와 근접해 오디오가 VIDEO에 합산된 것으로 본다. 대화 번역 품질 관점에서 오디오 반영은 직접 확인하지 않았다.
- 2시간 40분 대화 전문 번역은 처리에 성공해도 출력 한도 때문에 한 답변에 담기 어려울 수 있다.

## 당시 코드상 빈틈과 후속 상태

- **해소됨:** 당시 fps는 사전 집계가 입력 허용 한도를 넘을 때만 낮췄고 959,942처럼 한도 아래는 1fps 그대로였다. 현재는 모든 영상이 static일 때 총 추정 길이로 생성 전 프레임 상한을 적용한다.
- **해소됨:** 당시 `InputVideoFPS`가 이미 양수면 한도 맞춤을 건너뛰었다. 현재는 미리 정한 fps에서 시작해 필요하면 더 낮춘다([video.go](../../internal/bot/answer/generation/video.go)).
- **현재도 유지하는 제약:** fps는 요청 전체 값 하나로 모든 static 영상 part에 적용되므로 여러 영상의 총 길이로 프레임 상한을 정한다([request.go](../../internal/vertexai/request.go)).
- **해소됨:** 당시 일반 실패 문구만 사용했으나 이후 영상 전용 실패 안내가 도입되었다. 문단·재질문·선택적 구간 예시의 가독성 개선도 2026-10-23 운영 반영했으며, 길이를 실패 원인으로 단정하거나 영상 정책을 바꾸지 않는다([messages.ko.yml](../../configs/messages.ko.yml)).
- **해소됨:** 당시 영상 요청의 실제 사용량은 analytics recorder로만 갔다. 현재 `generation_succeeded`·`generation_failed` 단계 로그에도 입력·도구 입력·추론·출력 tokens를 남긴다.

## 당시 검토 선택지 (현재 실행 계획 아님)

당시 권장은 A와 작은 변경 후보였지만, A·B를 현재 정책으로 채택했다는 뜻은 아니다. 현재 결정은 위 절에 명시했으며 아래 표는 비교 근거 보존용이다.

| 안 | 내용 | 장점 | 단점·위험 |
|---|---|---|---|
| A | 5분 미만 static 1fps, 5분~90분 agentic, 90분 이상 static으로 보내고 총 프레임 5,400장 이하가 되게 fps를 미리 정한다. 이후 기존 한도 맞춤 유지 | 확인된 세 실패 경로를 피하고 단일 요청 계약 유지 | 2시간 40분 기준 약 $1.3로 agentic($0.5)보다 비싸고 200초대로 느림. 90분·5,400장 기준의 근거가 적음 |
| B | agentic 먼저, stream 중 429·500이나 증거 실패면 static 낮은 fps로 한 번 재시도 | 요약 같은 가벼운 요청은 싸고 빠름 | 단일 completion 계약 변경, 실패 시 지연·비용 두 배, 600초 생성 제한 근접 |
| C | 구조 유지, 영상 실패 문구만 분리 | 변경 최소 | 당시에는 2시간 넘는 전 구간 요청의 실패가 계속될 것으로 우려했으나 이후 같은 영상의 agentic 성공 관찰로 일반화할 수 없음 |

당시 작은 변경 후보와 현재 처분:

1. 영상 실패를 전용 문구로 분리하는 기능은 반영되었다. 길이를 원인으로 단정하자는 예시는 채택하지 않았고, 독립된 가독성 개선도 2026-10-23 운영 반영했다.
2. 영상 요청의 prompt·도구 입력·추론 토큰을 `generation_succeeded`·`generation_failed` 로그에 남기는 기능은 반영되었다. 여기서 관측 기능을 새로 추가하지 않는다.
3. 길이 추정 countTokens가 0이면 한 번 더 세자는 안은 채택하지 않았다. 추정 실패 시 생성하지 않는 계약과 생성 재시도 금지를 유지한다.

## 당시 미해결 질문 (추가 실측 지시 아님)

- 프레임 수와 총 토큰 수 중 무엇이 한계를 가르는가. 5시간 영상은 약 995k tokens로 성공했고, 이 영상은 1fps 958k tokens로 실패했다.
- 90분~2시간 구간의 agentic 전 구간 요청 안정성은 당시 기록만으로 판정하지 못했다. 이후 성공 관찰도 모든 요청의 안정성을 보장하지는 않는다.
- Gemini API에서 같은 영상의 static 1fps가 실패하는가는 확인되지 않았다.
- A안의 0.56fps(5,400장) 1회 비용은 약 $1.3로 추정했을 뿐, 이 기록이나 이번 정리가 그 호출 또는 성공을 입증하지 않는다. full-static 초안은 폐기했으며 이 질문은 실행 대기 항목이 아니다.

## 당시 재현·조회 경로 (역사 기록, 현재 실행 절차 아님)

- 당시 gcloud는 `~/google-cloud-sdk`(589.0.0), `~/.local/bin/gcloud` 링크와 사용자 계정 로그인을 사용했다. ADC·운영 secret은 쓰지 않았다. 현재 도구 버전·로그인 상태를 뜻하지 않는다.
- 인증 토큰과 Gemini API 키는 argv나 출력에 남기지 않고 header 파일로 전달했다.
- Monitoring의 `monitoring.googleapis.com/v3/projects/chatbotgo-vertex-4e4e89/timeSeries`에서 `serviceruntime.googleapis.com/api/request_count`(response_code·method), `serviceruntime.googleapis.com/quota/exceeded`, `aiplatform.googleapis.com/publisher/online_serving/token_count`를 조회했다.
- quota 조회 경로는 `serviceusage.googleapis.com/v1beta1/projects/<project>/services/aiplatform.googleapis.com/consumerQuotaMetrics`였다.
- 당시 생성 실측은 Vertex `v1`(static) 또는 `v1beta1`(agentic) `publishers/google/models/gemini-4-argon:streamGenerateContent?alt=sse`를 썼다. part의 `mediaProcessing:"AGENTIC"` 또는 `videoMetadata:{fps:<값>}`, `generationConfig`의 `mediaResolution:"MEDIA_RESOLUTION_LOW"`와 `thinkingConfig.thinkingLevel:"LOW"`를 사용했다. 답변 본문 대신 usage·finishReason·stream 오류만 기록했다.
- 당시 운영 로그 경로는 kt032 `/opt/iris-stack/cbgk/chat-bot-go-kakao/logs/bot-chatbotgo.log`(아카이브 `archive/`)였다. `answer_pipeline_stage`의 `video_processing_selected`·`input_tokens_preflight_counted`·`generation_failed`를 room·user 필드 없이 조회했다. 이 문서는 현재 운영 조회나 재현 실행을 승인하지 않는다.

## 2026-10-21 조사 세션의 비용과 승인 범위

- 유료 생성 실측 4회(agentic 2회, static 1fps 1회, static 0.3fps 1회), 추정 합계 약 $2.0. 1fps static은 영상이 빠져 거의 과금되지 않았다.
- 당시 승인은 해당 세션의 실측 4회에만 해당했다. 이후 작업의 유료 실측·운영 변경 승인을 이 기록에서 유추할 수 없다.
- 당시 조사 세션은 코드를 변경하지 않고 이 인계 초안만 추가했으며 커밋하지 않았다. 이번 정리는 그 역사 기록을 보존하고 현재 처분을 명시한 것이지 당시 실측을 다시 수행한 것이 아니다.
