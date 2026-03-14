FROM golangci/golangci-lint:v2.11.3 AS golangci-lint

FROM golang:1.26 AS build
WORKDIR /src
COPY --from=golangci-lint /usr/bin/golangci-lint /usr/local/bin/golangci-lint
COPY go.mod go.sum ./
RUN go mod download
COPY . .
RUN BUILD_OUTPUT_DIR=/out CGO_ENABLED=0 GOOS=linux GOARCH=amd64 bash ./scripts/build-go-binaries.sh

FROM gcr.io/distroless/base-debian12
WORKDIR /app
COPY --from=build /out/bot /app/chat-bot
COPY --from=build /out/memory-service /app/memory-service
COPY configs /app/configs
EXPOSE 30001
EXPOSE 31001
EXPOSE 30002
ENTRYPOINT ["/app/chat-bot"]
