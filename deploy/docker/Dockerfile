# syntax=docker/dockerfile:1.7
# 이미지는 host bin/*가 아니라 Docker build context의 Go source에서 직접 바이너리를 만든다.
# timetzdata가 임베드돼 있어 distroless(zoneinfo 없음)에서도 time.LoadLocation("Asia/Seoul")가 동작한다.
FROM --platform=$BUILDPLATFORM golang:1.26.5-bookworm@sha256:18aedc16aa19b3fd7ded7245fc14b109e054d65d22ed53c355c899582bbb2113 AS source-build

WORKDIR /src
ENV CGO_ENABLED=0 \
    GOFLAGS=-mod=readonly \
    GOTOOLCHAIN=local
ARG TARGETOS=linux
ARG TARGETARCH=amd64
ARG GOAMD64=v1

COPY --link go.mod go.sum ./
COPY --from=shared_go_workspace go.mod go.sum /workspace/shared-go/
COPY --from=iris_client_go_workspace go.mod go.sum /workspace/iris-client-go/
RUN go mod edit -replace github.com/park285/shared-go=/workspace/shared-go && \
    go mod edit -replace github.com/park285/iris-client-go=/workspace/iris-client-go
RUN --mount=type=cache,target=/go/pkg/mod \
    go mod download

COPY --from=shared_go_workspace pkg /workspace/shared-go/pkg
COPY --from=iris_client_go_workspace iris /workspace/iris-client-go/iris
COPY --from=iris_client_go_workspace internal /workspace/iris-client-go/internal
COPY --from=iris_client_go_workspace webhook /workspace/iris-client-go/webhook
COPY --from=iris_client_go_workspace valkeydedup /workspace/iris-client-go/valkeydedup
COPY --link cmd ./cmd
COPY --link internal ./internal
COPY --link scripts/migrations ./scripts/migrations
RUN printf 'app:x:1000:1000:app:/tmp:/sbin/nologin\n' > /tmp/passwd && \
    printf 'app:x:1000:\n' > /tmp/group
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/bot ./cmd/bot && \
    go version -m /out/bot | grep -q -- '-pgo=' && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/db-migrate ./cmd/db-migrate && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/healthcheck ./cmd/healthcheck

FROM gcr.io/distroless/static-debian12@sha256:20bc6c0bc4d625a22a8fde3e55f6515709b32055ef8fb9cfbddaa06d1760f838 AS bot

ARG VERSION=dev
ARG REVISION=unknown
ARG CREATED=unknown
ARG SHARED_GO_REVISION=unknown
ARG IRIS_CLIENT_GO_REVISION=unknown
LABEL org.opencontainers.image.title="chat-bot-go-kakao" \
      org.opencontainers.image.source="https://github.com/park285/chat-bot-go-kakao" \
      org.opencontainers.image.version="${VERSION}" \
      org.opencontainers.image.revision="${REVISION}" \
      org.opencontainers.image.created="${CREATED}" \
      io.kapu.shared-go.revision="${SHARED_GO_REVISION}" \
      io.kapu.iris-client-go.revision="${IRIS_CLIENT_GO_REVISION}"

ENV TZ=Asia/Seoul
WORKDIR /app

COPY --from=source-build --link /tmp/passwd /etc/passwd
COPY --from=source-build --link /tmp/group /etc/group
COPY --from=source-build --chown=1000:1000 --link /out/bot /app/chat-bot
COPY --from=source-build --chown=1000:1000 --link /out/db-migrate /app/db-migrate
COPY --from=source-build --chown=1000:1000 --link /out/healthcheck /app/healthcheck
COPY --chown=1000:1000 --link configs/ /app/configs/

EXPOSE 30001/tcp 31001/tcp 31001/udp 31091/tcp 31061/tcp
USER 1000:1000
ENTRYPOINT ["/app/chat-bot"]
