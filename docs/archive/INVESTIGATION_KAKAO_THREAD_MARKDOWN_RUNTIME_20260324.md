# Investigation: Kakao Thread Markdown Runtime Path

- 작성일: 2026-03-24
- 조사 범위: `/home/kapu/gemini/Iris`, remote host `root@100.100.1.4`, device `127.0.0.1:5555`, Kakao runtime/decompile, live `/reply/thread-markdown` 재현
- 목적: `thread + markdown`를 카카오에서 재현하려다 어디까지 성공했고, 무엇이 실패했고, 어떤 실험이 위험했는지 다음 세션에서 그대로 이어갈 수 있게 정리

## 요약

현재까지 확인된 결론은 아래와 같습니다.

1. `root markdown`는 안전한 실험 경로로 재현 가능하다.
   - `Iris /reply/text-share`
   - DB `attachment.markdown=true` 확인

2. `thread + markdown`는 Kakao 내부 send path까지는 상당 부분 내려갔다.
   - `ChatSendingLog`
   - `scope=2`
   - `threadId=<thread root>`
   - `ChatSendingLogRequest`
   - `Loco` / `TalkX` / OAuth runtime

3. 하지만 현재 방식으로는 아직 안전한 운영 경로가 아니다.
   - `root privileged app_process`는 WebView/privileged 제약에 막힘
   - `com.kakao.talk` app UID(`10087`)로 직접 띄운 실험은 Kakao 계정 저장소를 다시 써서 로그인 상태를 풀 가능성이 높다

즉 현재 상태는:

- `thread + markdown`의 내부 원리는 많이 확보
- 운영 경로는 아직 미확정

## 실험 환경

### 로컬 기준 경로

- canonical source/build workspace:
  - `/home/kapu/gemini/Iris`
- docs/adapter workspace:
  - `/home/kapu/gemini/chat-bot-go-kakao`

### 원격 기준 경로

- host:
  - `root@100.100.1.4`
- remote staging:
  - `/root/work/Iris`
- watchdog/runtime scripts:
  - `/root/work/arm-iris-runtime/scripts/iris-watchdog.sh`
  - `/root/work/arm-iris-runtime/scripts/iris-init.sh`

### device / room / thread

- adb serial:
  - `127.0.0.1:5555`
- test room:
  - `18478615493603057`
- test thread root:
  - `3802867075122876418`

### 핵심 로그 파일

- root/runtime debug:
  - `/data/local/tmp/iris-thread-markdown-debug.txt`
- root/runtime app log:
  - `/data/local/tmp/iris.log`
- app uid runtime app log:
  - `/data/local/tmp/iris-appuid.log`

### 민감 저장소

실험 중 직접/간접으로 영향을 준 Kakao 계정 저장소:

- `/data/user/0/com.kakao.talk/files/datastore/LocalUser_DataStore.pref.preferences_pb`
- `/data/user/0/com.kakao.talk/files/datastore/encrypted_app.preferences_pb`
- `/data/user/0/com.kakao.talk/shared_prefs/KakaoTalk.hw.perferences.xml`

## 관련 소스

주 실험 코드는 아래 파일에 들어 있습니다.

- [ThreadMarkdownReflection.kt](/home/kapu/gemini/Iris/app/src/main/java/party/qwer/iris/ThreadMarkdownReflection.kt)
- [ReplyService.kt](/home/kapu/gemini/Iris/app/src/main/java/party/qwer/iris/ReplyService.kt)
- [IrisServer.kt](/home/kapu/gemini/Iris/app/src/main/java/party/qwer/iris/IrisServer.kt)
- [ThreadMarkdownReplyTest.kt](/home/kapu/gemini/Iris/app/src/test/java/party/qwer/iris/ThreadMarkdownReplyTest.kt)

## 이미 성공한 것

### 1. 일반 markdown text-share

이건 안전한 경로로 성공했습니다.

- 경로:
  - `POST /reply/text-share`
- 결과:
  - bot row에 `attachment={"callingPkg":"com.kakao.talk","markdown":true}` 저장
- 관련 문서:
  - `docs/archive/KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md`
  - `docs/archive/INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`

### 2. thread markdown용 sending log 생성

reflection 경로에서 아래까지는 성공했습니다.

- `ChatSendingLog.b(...)`
- `builder.n(threadScope)`
- `builder.p(threadId)`
- `builder.c(markdown attachment)`
- `builder.j(text)`
- `ChatSendingLogRequest companion u(...)`
- `requestLookup -> s() -> v() -> a0()`

즉 “thread metadata + markdown metadata를 가진 send request 객체를 만드는 것” 자체는 성공했습니다.

### 3. shared Loco / TalkX 진입

최신 실험 기준 다음까지는 성공했습니다.

- `O40.f` TalkX context 채움
- `yP.d / yP.g / yP.a / ar.b` OAuth bypass 진입
- `LocalUser_DataStore.pref.preferences_pb` fallback으로 encrypted auth token 확보
- `decryptedPrefsTokenLength=197`
- `accessTokenLength=65`
- `Xp.d` singleton 진입
- explicit `d0(...).e(...)` 호출

즉 OAuth blank 문제와 TalkX context null 문제는 해소했습니다.

## 부분 성공

### 1. 사용자가 UI에서 thread markdown 성공을 봤다고 보고한 케이스

사용자 보고:

- marker:
  - `READY_SINGLETON_THREAD_MD_20260324_011500`
- 사용자 설명:
  - “마크다운형태로 쓰레드에 들어갔어”

이건 중요한 관찰입니다.

다만 주의:

- 같은 marker를 `chat_logs` exact/LIKE 쿼리로 다시 잡았을 때는 확인되지 않았습니다.
- 따라서 현재 문서에서는 이를
  - `사용자 관찰상 성공`
  - `DB 재확인 미완료`
로 분리해서 기록합니다.

즉 “성공 가능성이 높다”는 강한 단서이지만, 아직 제가 DB 증거까지 붙여 확정하지는 못했습니다.

### 2. explicit shared ready 이후 `Connected`까지 간 케이스

일부 root runtime 실험에서 debug상:

- `sharedLocoReady.onConnected response=eq.V0`
- `sharedLocoReady.afterExplicit connected=true state=Connected`

까지 간 케이스가 있었습니다.

하지만 그 이후 final send는 여전히 실패했습니다.

즉 `Loco connect` 일부 성공과 `final chatlog write 성공`은 아직 분리된 상태입니다.

## 실패한 것

### 1. root privileged app_process 경로의 최종 실패

가장 큰 failure는 이것입니다.

증상:

- `ChatSendingLogRequest.a0()` 내부에서 `ChatLogCreationException`
- root privileged process라 WebView가 막힘

핵심 stack:

- `com.kakao.talk.util.i.<clinit>`
- `DefaultWebViewCookieJar`
- `UnsupportedOperationException: For security reasons, WebView is not allowed in privileged processes`

의미:

- root `app_process`로 Kakao 내부 send path를 끝까지 타면
- WebView 기반 lazy init에 걸리며 최종 chatlog 생성이 실패

즉 root privileged process는 `thread + markdown` 최종 send 경로에 부적합합니다.

### 2. app UID(`10087`) + writable APK 경로의 실패

가장 먼저 걸린 건 이것입니다.

- `Writable dex file '/data/local/tmp/Iris.apk' is not allowed.`

즉 app UID로 띄우려면 APK가 writable이면 안 됩니다.

그래서 이후 실험은:

- `/data/local/tmp/Iris-ro.apk`
- `chmod 444`
- `chown 10087:10087`

로 바꿔 진행했습니다.

### 3. app UID runtime의 network package identity 실패

`uid 10087` + read-only APK에서 다음 실패를 확인했습니다.

- `SecurityException: Package android does not belong to 10087`
- 위치:
  - `ConnectivityManager.getNetworkCapabilities`
  - `h50.b.c(NetworkUtils.kt:11)`
  - `com.kakao.talk.core.loco.d.G1`

즉 단순히 app uid로 띄운다고 끝나는 게 아니라,
runtime context의 package/op package identity까지 `com.kakao.talk`로 정규화되어야 합니다.

이걸 위해 `ContextImpl`의 package 관련 필드를 강제로 맞추는 실험을 추가했습니다.

## 가장 위험했던 실험

### app UID(`10087`)로 Iris를 직접 실행한 실험

이 실험이 로그인 상태를 풀리게 했을 가능성이 가장 높습니다.

강한 근거:

- 실험 전:
  - `LocalUser_DataStore.pref.preferences_pb`에
    - `encrypted_auth_token`
    - `encrypted_auth_token_v2`
    - `old_encrypted_auth_token`
    - `kakaoAccountAccessToken`
  - 값 길이 `280` 확인

- 실험 후:
  - `LocalUser_DataStore.pref.preferences_pb` 크기: `56B`
  - `encrypted_app.preferences_pb` 크기: `86B`
  - 수정 시각:
    - `2026-03-23 16:23 UTC`
  - 남은 문자열:
    - `old_user_id`
    - `authentication_at_install`
    - `client_user_id`
  - 토큰 계열은 사실상 사라짐

즉 app uid runtime이 Kakao datastore를 다시 써버렸고,
그 결과 로그인이 풀린 정황이 매우 강합니다.

해당 로그인이 풀린 원인을 반드시 찾아야함
해결야여야 사용가능해짐

## 현재 안전 상태

문서 작성 시점 기준 안전 상태는 아래입니다.

- watchdog:
  - `iris-watchdog.service` 다시 `active`
- root runtime:
  - watchdog가 띄우는 기본 경로 사용

다음 세션에서는 시작 전에 반드시 아래를 확인:

1. `systemctl is-active iris-watchdog.service`
2. `adb -s 127.0.0.1:5555 shell ps -ef | grep party.qwer.iris.Main | grep -v grep`
3. KakaoTalk가 로그인된 상태인지 육안 확인

## 재현 절차

### A. 안전한 기준선 확인

1. watchdog 상태 확인
2. 현재 Iris pid 확인
3. KakaoTalk 로그인 상태 확인
4. auth datastore 크기 확인

권장 명령:

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 \
  'systemctl is-active iris-watchdog.service; \
   adb -s 127.0.0.1:5555 shell ps -ef | grep party.qwer.iris.Main | grep -v grep || true; \
   adb -s 127.0.0.1:5555 shell pidof com.kakao.talk || true'
```

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 \
  'adb -s 127.0.0.1:5555 shell "su 0 sh -c \
   \"stat /data/user/0/com.kakao.talk/files/datastore/LocalUser_DataStore.pref.preferences_pb \
          /data/user/0/com.kakao.talk/files/datastore/encrypted_app.preferences_pb 2>/dev/null\""'
```

### B. 최신 APK 배포

중요:
- `Iris.apk`에 직접 `adb push`하지 말고
- unique filename으로 push 후 device 내부 `cp`로 교체

예시:

```bash
scp -i /home/kapu/gemini/hololive-bot/KR.key \
  /home/kapu/gemini/Iris/output/Iris-release.apk \
  root@100.100.1.4:/root/work/Iris/output/Iris-release.apk
```

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 '
  adb -s 127.0.0.1:5555 shell rm -f /data/local/tmp/Iris-<tag>.apk
  adb -s 127.0.0.1:5555 push /root/work/Iris/output/Iris-release.apk /data/local/tmp/Iris-<tag>.apk >/dev/null
  adb -s 127.0.0.1:5555 shell "su 0 sh -c \"cp /data/local/tmp/Iris-<tag>.apk /data/local/tmp/Iris.apk && chmod 666 /data/local/tmp/Iris.apk\""
  adb -s 127.0.0.1:5555 pull /data/local/tmp/Iris.apk /tmp/device-Iris-<tag>.apk >/dev/null
  sha256sum /root/work/Iris/output/Iris-release.apk /tmp/device-Iris-<tag>.apk
'
```

해시가 같아야 다음 단계로 넘어갑니다.

### C. root runtime 재기동

```bash
ssh -i /home/kapu/gemini/hololive-bot/KR.key root@100.100.1.4 '
  pid=$(adb -s 127.0.0.1:5555 shell ps -ef | grep party.qwer.iris.Main | grep -v grep | awk "{print \$2}" | head -n1 | tr -d "\r")
  if [ -n "$pid" ]; then
    adb -s 127.0.0.1:5555 shell "su 0 sh -c \"kill -TERM $pid\""
  fi
  sleep 4
  adb -s 127.0.0.1:5555 shell "su 0 sh -c \"rm -f /data/local/tmp/iris.log; IRIS_CONFIG_PATH=/data/local/tmp/config.json IRIS_WEBHOOK_TOKEN=<from env> IRIS_BOT_TOKEN=<from env> IRIS_LOG_LEVEL=DEBUG CLASSPATH=/data/local/tmp/Iris.apk app_process / party.qwer.iris.Main > /data/local/tmp/iris.log 2>&1 &\""
  sleep 3
  curl -fsS http://127.0.0.1:3400/health
'
```

### D. thread-markdown 실사

room/thread는 고정:

- room: `18478615493603057`
- thread root: `3802867075122876418`

요청 예시:

```bash
curl -sS -D - \
  -H "X-Bot-Token: <IRIS_BOT_TOKEN>" \
  -H "Content-Type: application/json" \
  --data-binary '{"type":"text","room":"18478615493603057","data":"**MARKER**","threadId":"3802867075122876418","threadScope":2}' \
  http://127.0.0.1:3400/reply/thread-markdown
```

### E. 확인해야 할 로그

```bash
adb -s 127.0.0.1:5555 shell "su 0 sh -c 'tail -n 220 /data/local/tmp/iris.log'"
```

```bash
adb -s 127.0.0.1:5555 shell "su 0 sh -c 'tail -n 220 /data/local/tmp/iris-thread-markdown-debug.txt'"
```

### F. DB 확인

```sql
SELECT _id, id, thread_id, scope, message, attachment
FROM chat_logs
WHERE chat_id = 18478615493603057
  AND message LIKE '%MARKER%'
ORDER BY _id DESC
LIMIT 10;

SELECT _id, id, thread_id, scope, message, attachment
FROM chat_sending_logs
WHERE chat_id = 18478615493603057
  AND message LIKE '%MARKER%'
ORDER BY _id DESC
LIMIT 10;
```

## 현재까지의 최신 root cause 체인

### root privileged runtime

1. `thread + markdown` reflection send 진입
2. `sharedLocoReady` explicit connect 성공 가능
3. final `ChatSendingLogRequest.a0()`
4. `ChatLogCreationException`
5. 내부 원인:
   - `com.kakao.talk.util.i`
   - `WebViewFactory`
   - `UnsupportedOperationException: WebView is not allowed in privileged processes`

### app uid runtime

1. writable APK면 실행 자체가 거부
   - `Writable dex file ... is not allowed`
2. read-only APK면 실행은 됨
3. 하지만 그 경로는 Kakao 계정 datastore를 다시 쓰는 위험이 있음
4. 그리고 auth/network package identity가 맞지 않으면
   - `Package android does not belong to 10087`
   같은 SecurityException으로 실패

## 다음 세션에서 하지 말 것

1. live account 상태에서 `uid 10087` runtime을 장시간 다시 돌리지 말 것
2. `/data/local/tmp/Iris.apk`에 직접 `adb push`하지 말 것
3. watchdog를 켠 상태에서 app uid runtime을 중복 실행하지 말 것

## 다음 세션 추천 시작점

다음 세션에서는 이 순서로 시작하면 됩니다.

1. 현재 auth datastore 크기와 로그인 상태 확인
2. watchdog active / root runtime 정상 여부 확인
3. `thread-markdown`는 root runtime 기준으로만 재현

## 관련 문서

- `docs/archive/KAKAO_MARKDOWN_REPLY_GUIDE_20260323.md`
- `docs/archive/INVESTIGATION_KAKAO_MARKDOWN_TEXT_SHARE_20260323.md`
