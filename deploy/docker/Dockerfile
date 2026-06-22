# syntax=docker/dockerfile:1.7
# 이미지는 host bin/*가 아니라 Docker build context의 Go source에서 직접 바이너리를 만든다.
# timetzdata가 임베드돼 있어 distroless(zoneinfo 없음)에서도 time.LoadLocation("Asia/Seoul")가 동작한다.
FROM --platform=$BUILDPLATFORM golang:1.26.4-bookworm@sha256:5f68ec6805843bd3981a951ffada82a26a0bd2631045c8f7dba483fa868f5ec5 AS source-build

WORKDIR /src
ENV CGO_ENABLED=0 \
    GOFLAGS=-mod=readonly \
    GOTOOLCHAIN=local
ARG TARGETOS=linux
ARG TARGETARCH=amd64
ARG GOAMD64=v1

COPY --link go.mod go.sum ./
RUN --mount=type=cache,target=/go/pkg/mod \
    go mod download

COPY --link . .
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -ldflags="-s -w" -o /out/bot ./cmd/bot && \
    go version -m /out/bot | grep -q -- '-pgo=' && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -ldflags="-s -w" -o /out/db-migrate ./cmd/db-migrate && \
    GOOS="$TARGETOS" GOARCH="$TARGETARCH" GOAMD64="$GOAMD64" go build -tags timetzdata -trimpath -ldflags="-s -w" -o /out/healthcheck ./cmd/healthcheck

FROM gcr.io/distroless/static-debian12@sha256:20bc6c0bc4d625a22a8fde3e55f6515709b32055ef8fb9cfbddaa06d1760f838 AS bot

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

COPY --from=source-build --chown=65532:65532 --link /out/bot /app/chat-bot
COPY --from=source-build --chown=65532:65532 --link /out/db-migrate /app/db-migrate
COPY --from=source-build --chown=65532:65532 --link /out/healthcheck /app/healthcheck
COPY --chown=65532:65532 --link configs/ /app/configs/

EXPOSE 30001 31001
USER 65532:65532
ENTRYPOINT ["/app/chat-bot"]
