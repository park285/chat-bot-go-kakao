# syntax=docker/dockerfile:1.28.0@sha256:bb22d9815c728170f72750f4e5b0d672e06176142e1d602c7e66c050100b7e5b
# 이미지는 host bin/*가 아니라 Docker build context의 Go source에서 직접 바이너리를 만든다.
# timetzdata가 임베드돼 있어 distroless(zoneinfo 없음)에서도 time.LoadLocation("Asia/Seoul")가 동작한다.
FROM --platform=$BUILDPLATFORM docker.io/library/golang:1.27.4-trixie@sha256:b54b2639de8c1bfe538ec5ffc45f29b1932235ac5f6d63c059853646677112d9 AS build-base

WORKDIR /src
ENV CGO_ENABLED=0 \
    GOFLAGS=-mod=readonly \
    GOTOOLCHAIN=local
ARG TARGETOS=linux
ARG TARGETARCH=amd64
ARG GOAMD64=v1

COPY --link go.mod go.sum ./
RUN printf 'app:x:1000:1000:app:/tmp:/sbin/nologin\n' > /tmp/passwd && \
    printf 'app:x:1000:\n' > /tmp/group

FROM build-base AS production-build

RUN --mount=type=cache,target=/go/pkg/mod \
    go mod download

COPY --link cmd ./cmd
COPY --link internal ./internal
COPY --link scripts/migrations ./scripts/migrations
# 패키지 단위 이미지 취약점 검증에 필요한 Go 심볼은 보존하고 DWARF만 제거합니다.
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-w -buildid=" -o /out/bot ./cmd/bot && \
    go version -m /out/bot > /out/build-modules.txt && \
    grep -q -- '-pgo=' /out/build-modules.txt && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-w -buildid=" -o /out/db-migrate ./cmd/db-migrate && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-w -buildid=" -o /out/healthcheck ./cmd/healthcheck

FROM build-base AS workspace-build

COPY --from=shared_go_workspace go.mod go.sum /workspace/shared-go/
COPY --from=shared_go_workspace core/go.mod core/go.sum /workspace/shared-go/core/
COPY --from=shared_go_workspace postgres/go.mod postgres/go.sum /workspace/shared-go/postgres/
COPY --from=shared_go_workspace transport/go.mod transport/go.sum /workspace/shared-go/transport/
COPY --from=shared_go_workspace openai/go.mod openai/go.sum /workspace/shared-go/openai/
COPY --from=iris_client_go_workspace go.mod go.sum /workspace/iris-client-go/
COPY --from=iris_client_go_workspace adapters/valkeydedup/go.mod adapters/valkeydedup/go.sum /workspace/iris-client-go/adapters/valkeydedup/
RUN go mod edit \
    -replace=github.com/park285/shared-go/v2=/workspace/shared-go \
    -replace=github.com/park285/shared-go/core=/workspace/shared-go/core \
    -replace=github.com/park285/shared-go/postgres=/workspace/shared-go/postgres \
    -replace=github.com/park285/shared-go/transport=/workspace/shared-go/transport \
    -replace=github.com/park285/shared-go/openai=/workspace/shared-go/openai \
    -replace=github.com/park285/iris-client-go/adapters/valkeydedup=/workspace/iris-client-go/adapters/valkeydedup \
    -replace=github.com/park285/iris-client-go/v5=/workspace/iris-client-go
RUN --mount=type=cache,target=/go/pkg/mod \
    go mod download

COPY --from=shared_go_workspace pkg /workspace/shared-go/pkg
COPY --from=shared_go_workspace core /workspace/shared-go/core
COPY --from=shared_go_workspace postgres /workspace/shared-go/postgres
COPY --from=shared_go_workspace transport /workspace/shared-go/transport
COPY --from=shared_go_workspace openai /workspace/shared-go/openai
COPY --from=iris_client_go_workspace iris /workspace/iris-client-go/iris
COPY --from=iris_client_go_workspace internal /workspace/iris-client-go/internal
COPY --from=iris_client_go_workspace webhook /workspace/iris-client-go/webhook
COPY --from=iris_client_go_workspace webhooksign /workspace/iris-client-go/webhooksign
COPY --from=iris_client_go_workspace adapters/valkeydedup /workspace/iris-client-go/adapters/valkeydedup
COPY --link cmd ./cmd
COPY --link internal ./internal
COPY --link scripts/migrations ./scripts/migrations
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-w -buildid=" -o /out/bot ./cmd/bot && \
    go version -m /out/bot > /out/build-modules.txt && \
    grep -q -- '-pgo=' /out/build-modules.txt && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-w -buildid=" -o /out/db-migrate ./cmd/db-migrate && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-w -buildid=" -o /out/healthcheck ./cmd/healthcheck

FROM build-base AS config-assets

COPY --link configs/ /out/configs/
RUN find /out/configs -type d -exec chmod 0755 {} + && \
    find /out/configs -type f -exec chmod 0644 {} +

FROM gcr.io/distroless/static-debian13@sha256:15f8637509792e05b97d83451b0b6ccfa4abd548f997e406ac1e72c87fe1fa78 AS runtime-base

ARG VERSION=dev
ARG REVISION=unknown
ARG CREATED=unknown
LABEL org.opencontainers.image.title="chat-bot-go-kakao" \
      org.opencontainers.image.source="https://github.com/park285/chat-bot-go-kakao" \
      org.opencontainers.image.version="${VERSION}" \
      org.opencontainers.image.revision="${REVISION}" \
      org.opencontainers.image.created="${CREATED}"

ENV TZ=Asia/Seoul
WORKDIR /app

COPY --from=config-assets --chown=1000:1000 --link /out/configs/ /app/configs/

EXPOSE 31001/tcp 31001/udp 31091/tcp 31061/tcp
USER 1000:1000

FROM runtime-base AS bot

COPY --from=production-build --link /tmp/passwd /etc/passwd
COPY --from=production-build --link /tmp/group /etc/group
COPY --from=production-build --chown=1000:1000 --link /out/bot /app/chat-bot
COPY --from=production-build --chown=1000:1000 --link /out/db-migrate /app/db-migrate
COPY --from=production-build --chown=1000:1000 --link /out/healthcheck /app/healthcheck
COPY --from=production-build --chown=1000:1000 --link /out/build-modules.txt /app/build-modules.txt
ENTRYPOINT ["/app/chat-bot"]

FROM runtime-base AS bot-workspace

COPY --from=workspace-build --link /tmp/passwd /etc/passwd
COPY --from=workspace-build --link /tmp/group /etc/group
COPY --from=workspace-build --chown=1000:1000 --link /out/bot /app/chat-bot
COPY --from=workspace-build --chown=1000:1000 --link /out/db-migrate /app/db-migrate
COPY --from=workspace-build --chown=1000:1000 --link /out/healthcheck /app/healthcheck
COPY --from=workspace-build --chown=1000:1000 --link /out/build-modules.txt /app/build-modules.txt
ENTRYPOINT ["/app/chat-bot"]
