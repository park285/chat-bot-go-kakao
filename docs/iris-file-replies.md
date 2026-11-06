# Iris generic file replies

ChatBotGo exposes Iris `type=file` as an optional reply capability without changing the existing
text/image `replier` contract. The production `irisreply.Sender` implements the capability because
its configured `iris.APIClient` provides the additive `iris.FileSender` contract.

Existing image and draw paths continue to use Kakao image replies because image replies and generic
file replies have different user-visible behavior. Callers that already own a file can use the
package-level service API below. The normal model answer path can also produce the bounded text
artifacts described later in this document.

## Random-access source

```go
payload := []byte("report body")
err := bot.SendFileReply(ctx, service, bot.FileReplyCommand{
    RoomID:          roomID,
    FileName:        "report.txt",
    ContentType:     "text/plain",
    ByteLength:      int64(len(payload)),
    ReaderAt:        bytes.NewReader(payload),
    ClientRequestID: "chatbotgo:file:" + canonicalMessageID + ":report-v1",
    ThreadID:        threadID,
    ThreadScope:     threadScope,
})
```

`ReaderAt` remains caller-owned. ChatBotGo and `iris-client-go` do not close it. Its content and
length must remain unchanged until `SendFileReply` returns. `bytes.NewReader` does not copy the
input slice, so the slice must not be modified or reused during the call.

## File path

```go
err := bot.SendFilePathReply(ctx, service, bot.FilePathReplyCommand{
    RoomID:          roomID,
    Path:            "/var/lib/chatbot/report.pdf",
    ContentType:     "application/pdf",
    ClientRequestID: "chatbotgo:file:" + canonicalMessageID + ":report-v1",
    ThreadID:        threadID,
    ThreadScope:     threadScope,
})
```

The path variant opens and stats one regular file, copies one bounded in-memory snapshot of at most
30 MiB, and closes the descriptor before the application retry begins. Every
admission/confirmation attempt reuses the same application-owned snapshot, file name, content type,
size, and `ClientRequestID`. Replacing the path or mutating the same inode after the snapshot
therefore does not change a later attempt's semantic payload. An empty content type is inferred from
the original path extension; an unknown extension becomes `application/octet-stream`.

The functions remain package-level rather than adding methods to `bot.Service`. `Service` is already
at the repository's responsibility-gate method ceiling, so the capability accepts the service as an
explicit dependency and preserves that structural invariant.

## Required contracts

- `ClientRequestID` is mandatory in ChatBotGo's file reply adapter. It must be deterministic for the
  same semantic file reply and satisfy Iris's 8..160 byte ASCII contract.
- ChatBotGo가 Iris admission과 queued-delivery 확인을 묶은 파일 답변의 유한 앱 재시도를 소유합니다.
  `iris-client-go/v5 v5.0.0`의 일반 admission 시도는 앱 시도당 한 번이며,
  `401 AUTH_EPOCH_MISMATCH`에 한해서만 같은 논리 호출 안에서 epoch를 다시 조회하고 최대 한 번 재서명합니다.
  epoch 조회·재서명은 원래 context/deadline 안에서 수행하고, bootstrap 실패 시 보호 요청은 보내지 않습니다.
  모든 재전송은 같은 `ClientRequestID`·파일 metadata·바이트를 유지하며 multipart boundary만 달라질 수 있습니다.
  `ReaderAt`의 호출자 소유권·불변 수명과 경로 snapshot, 기존 결과 불명 처리는 바꾸지 않습니다.
- A valid numeric `threadId` is preserved for file replies, but the outbound `threadScope` is always
  normalized to Kakao's file-reply scope `2`. Inbound scope `3` must never leak into the multipart
  metadata. Invalid or missing thread IDs continue to downgrade to the room root without a scope.
- Queued replies are confirmed through `/reply-status`; a missing accepted response is an error, not
  a successful no-op.
- Absence of `iris.FileSender` capability returns an explicit error. Existing `iris.Sender` mocks
  remain source-compatible.
- `iris-client-go` validates file name, MIME type, size, digest, short source, multipart envelope,
  per-attempt body, and admission cancellation. ChatBotGo separately owns the path snapshot's size
  bound and cancellation checks before admission begins.
- The Iris limits are one file, 30 MiB maximum file size, 31 MiB maximum multipart body, 64 KiB
  metadata, 255 UTF-8 bytes for the file name and 127 bytes for the MIME type.

## Model-generated artifacts

When strict structured outputs are available, the normal `!질문` path can select
`response_mode: artifact`. Supported formats are `html`, `txt`, `csv`, and `code`; PDF and binary
generation are not supported. Short code remains a normal Markdown answer unless the user asks for
a downloadable file or the source is materially less usable in chat.

The model returns UTF-8 source, a base file name, and an allowlisted format. It cannot provide a
filesystem path, URL, MIME type, or executable action. The application owns the remaining contract:

- source is limited to 128 KiB and one artifact per answer;
- HTML is parsed as a fragment, active/resource-loading subtrees and attributes are removed, and a
  static document with a restrictive CSP is produced;
- CSV is parsed and reserialized, with spreadsheet formula-leading cells escaped;
- code languages and extensions are mapped by a fixed allowlist, and code is never executed;
- file names reject path separators, controls, and mismatched extensions;
- exact sanitized bytes are atomically staged with usage in `question_reply_outbox` before delivery;
- `ClientRequestID` is derived from the canonical message identity and artifact digest;
- confirmed fresh/duplicate/conflict delivery uses the same outbox state machine as text answers;
- finalized, blocked, and session-deletion transitions scrub artifact bytes immediately, while retention
  removes terminal tombstones on the existing schedule.

If strict structured outputs, durable outbox persistence, or confirmed Iris file delivery is
unavailable, artifact delivery fails closed. Providers without strict structured output support keep
the existing text answer behavior and are not told that artifact generation is available.
