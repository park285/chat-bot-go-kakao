FROM golang:1.26 AS build
WORKDIR /src
COPY go.mod go.sum ./
RUN go mod download
COPY . .
RUN CGO_ENABLED=0 GOOS=linux GOARCH=amd64 go build -o /out/chat-bot ./cmd/bot && \
    CGO_ENABLED=0 GOOS=linux GOARCH=amd64 go build -o /out/memory-service ./cmd/memory-service

FROM gcr.io/distroless/base-debian12
WORKDIR /app
COPY --from=build /out/chat-bot /app/chat-bot
COPY --from=build /out/memory-service /app/memory-service
COPY configs /app/configs
EXPOSE 30001
EXPOSE 31001
EXPOSE 30002
ENTRYPOINT ["/app/chat-bot"]
