FROM golang:1.26-alpine AS builder
WORKDIR /src
COPY go.mod go.sum ./
COPY vendor/ ./vendor/
COPY . .
RUN CGO_ENABLED=0 GOOS=linux GOARCH=amd64 go build -mod=vendor -trimpath -ldflags="-s -w" -o /out/bot ./cmd/bot
RUN CGO_ENABLED=0 GOOS=linux GOARCH=amd64 go build -mod=vendor -trimpath -ldflags="-s -w" -o /out/memory-migrate ./cmd/memory-migrate
RUN CGO_ENABLED=0 GOOS=linux GOARCH=amd64 go build -mod=vendor -trimpath -ldflags="-s -w" -o /out/memory-service ./cmd/memory-service

FROM alpine:3.23 AS bot
RUN apk add --no-cache tzdata && \
    cp /usr/share/zoneinfo/Asia/Seoul /etc/localtime && \
    echo "Asia/Seoul" > /etc/timezone && \
    apk del tzdata
WORKDIR /app
COPY --from=builder /out/bot /app/chat-bot
COPY configs/ /app/configs/
EXPOSE 30001 31001
ENTRYPOINT ["/app/chat-bot"]

FROM alpine:3.23 AS memory-service
RUN apk add --no-cache tzdata && \
    cp /usr/share/zoneinfo/Asia/Seoul /etc/localtime && \
    echo "Asia/Seoul" > /etc/timezone && \
    apk del tzdata
WORKDIR /app
COPY --from=builder /out/memory-migrate /app/memory-migrate
COPY --from=builder /out/memory-service /app/memory-service
COPY configs/ /app/configs/
EXPOSE 30002
ENTRYPOINT ["/app/memory-service"]
