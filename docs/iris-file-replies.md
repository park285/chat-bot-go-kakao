# Iris generic file replies

ChatBotGo exposes Iris `type=file` as an optional reply capability without changing the existing
text/image `replier` contract. The production `irisreply.Sender` implements the capability because
its `iris.H2CClient` uses `iris-client-go v1.1.0`.

This change does not add a speculative chat command. A feature that actually produces a generic
file can call the package-level service API below. Existing image and draw paths continue to use
Kakao image replies because image replies and generic file replies have different user-visible
behavior.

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

The path variant delegates to `iris-client-go`'s `SendFilePath`. The SDK opens one regular file and
closes its descriptor on every return path. An empty content type is inferred from the extension;
an unknown extension becomes `application/octet-stream`.

The functions remain package-level rather than adding methods to `bot.Service`. `Service` is already
at the repository's responsibility-gate method ceiling, so the capability accepts the service as an
explicit dependency and preserves that structural invariant.

## Required contracts

- `ClientRequestID` is mandatory in ChatBotGo's file reply adapter. It must be deterministic for the
  same semantic file reply and satisfy Iris's 8..160 byte ASCII contract.
- ChatBotGo does not add another send retry loop. `iris-client-go` owns bounded HTTP 429 retries and
  transport retries that are safe only when `ClientRequestID` is present.
- The same `threadId` and `threadScope` rules used by text and image replies apply to files.
- Queued replies are confirmed through `/reply-status`; a missing accepted response is an error, not
  a successful no-op.
- Absence of `iris.FileSender` or `SendFilePath` capability returns an explicit error. Existing
  `iris.Sender` mocks remain source-compatible.
- File name, MIME type, size, digest, short source, context cancellation, multipart envelope and
  deterministic retry-body validation remain owned by `iris-client-go`.
- The Iris limits are one file, 30 MiB maximum file size, 31 MiB maximum multipart body, 64 KiB
  metadata, 255 UTF-8 bytes for the file name and 127 bytes for the MIME type.
