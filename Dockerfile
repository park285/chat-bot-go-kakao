FROM golang:1.26 AS build
WORKDIR /src
COPY go.mod go.sum ./
RUN go mod download
COPY . .
RUN CGO_ENABLED=0 GOOS=linux GOARCH=amd64 go build -o /out/chat-bot ./cmd/bot

FROM gcr.io/distroless/base-debian12
WORKDIR /app
COPY --from=build /out/chat-bot /app/chat-bot
EXPOSE 30001
ENTRYPOINT ["/app/chat-bot"]
