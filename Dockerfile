# --- Lint tool provider ---
FROM golangci/golangci-lint:v2.11.3 AS golangci-lint

# --- Build stage ---
FROM golang:1.26 AS build
WORKDIR /src

COPY --from=golangci-lint /usr/bin/golangci-lint /usr/local/bin/golangci-lint

ENV GOPRIVATE=github.com/park285/iris-client-go

# 1) 의존성 레이어 (go.mod/go.sum 변경 시에만 무효화)
COPY go.mod go.sum ./
RUN --mount=type=secret,id=modules_token,required=true \
    --mount=type=cache,target=/go/pkg/mod \
    MODULES_TOKEN="$(tr -d '\r\n' < /run/secrets/modules_token)" && \
    git config --global url."https://x-access-token:${MODULES_TOKEN}@github.com/".insteadOf "https://github.com/" && \
    go mod download && \
    rm -f ~/.gitconfig

# 2) 소스 레이어 (빌드에 필요한 디렉토리만 선택적 복사)
COPY .golangci.yml ./
COPY cmd/ ./cmd/
COPY internal/ ./internal/

# 3) Lint (SKIP_LINT=true 로 생략 가능)
ARG SKIP_LINT=false
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    if [ "$SKIP_LINT" != "true" ]; then \
      go vet ./... && golangci-lint run; \
    fi

# 4) 바이너리 빌드 (-trimpath -s -w 로 디버그 심볼/경로 제거)
RUN --mount=type=cache,target=/go/pkg/mod \
    --mount=type=cache,target=/root/.cache/go-build \
    CGO_ENABLED=0 GOOS=linux GOARCH=amd64 \
      go build -trimpath -ldflags="-s -w" -o /out/bot ./cmd/bot && \
    CGO_ENABLED=0 GOOS=linux GOARCH=amd64 \
      go build -trimpath -ldflags="-s -w" -o /out/memory-service ./cmd/memory-service

# --- Runtime: bot ---
FROM gcr.io/distroless/static-debian12:nonroot@sha256:a9329520abc449e3b14d5bc3a6ffae065bdde0f02667fa10880c49b35c109fd1 AS bot
WORKDIR /app
COPY --from=build /out/bot /app/chat-bot
COPY configs/ /app/configs/
EXPOSE 30001 31001
ENTRYPOINT ["/app/chat-bot"]

# --- Runtime: memory-service ---
FROM gcr.io/distroless/static-debian12:nonroot@sha256:a9329520abc449e3b14d5bc3a6ffae065bdde0f02667fa10880c49b35c109fd1 AS memory-service
WORKDIR /app
COPY --from=build /out/memory-service /app/memory-service
COPY configs/ /app/configs/
EXPOSE 30002
ENTRYPOINT ["/app/memory-service"]
