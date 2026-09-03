# syntax=docker/dockerfile:1.7
# 이미지는 host bin/*가 아니라 Docker build context의 Go source에서 직접 바이너리를 만든다.
# timetzdata가 임베드돼 있어 distroless(zoneinfo 없음)에서도 time.LoadLocation("Asia/Seoul")가 동작한다.
FROM --platform=$BUILDPLATFORM golang:1.27.1-trixie@sha256:9baa6b4187bbb98d240372a8a235ac0bb6b5ddd52bba1431dc2f7c0705862728 AS build-base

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
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/bot ./cmd/bot && \
    go version -m /out/bot > /out/build-modules.txt && \
    grep -q -- '-pgo=' /out/build-modules.txt && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/db-migrate ./cmd/db-migrate && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/healthcheck ./cmd/healthcheck

FROM build-base AS workspace-build

COPY --from=shared_go_workspace go.mod go.sum /workspace/shared-go/
COPY --from=iris_client_go_workspace go.mod go.sum /workspace/iris-client-go/
RUN go mod edit -replace github.com/park285/shared-go/v2=/workspace/shared-go && \
    go mod edit -replace github.com/park285/iris-client-go/v2=/workspace/iris-client-go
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
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/bot ./cmd/bot && \
    go version -m /out/bot > /out/build-modules.txt && \
    grep -q -- '-pgo=' /out/build-modules.txt && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/db-migrate ./cmd/db-migrate && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -buildvcs=false -ldflags="-s -w -buildid=" -o /out/healthcheck ./cmd/healthcheck

FROM gcr.io/distroless/static-debian13@sha256:9197324ba51d9cd071af8505989365c006adf9d6d2067eada25aef00abbb5278 AS runtime-base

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

COPY --chown=1000:1000 --link configs/ /app/configs/

EXPOSE 30001/tcp 31001/tcp 31001/udp 31091/tcp 31061/tcp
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
