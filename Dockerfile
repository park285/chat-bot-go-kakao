FROM alpine:3.23 AS bot
RUN apk add --no-cache tzdata && \
    cp /usr/share/zoneinfo/Asia/Seoul /etc/localtime && \
    echo "Asia/Seoul" > /etc/timezone && \
    apk del tzdata
WORKDIR /app
COPY bin/bot /app/chat-bot
COPY configs/ /app/configs/
EXPOSE 30001 31001
ENTRYPOINT ["/app/chat-bot"]

FROM alpine:3.23 AS memory-service
RUN apk add --no-cache tzdata && \
    cp /usr/share/zoneinfo/Asia/Seoul /etc/localtime && \
    echo "Asia/Seoul" > /etc/timezone && \
    apk del tzdata
WORKDIR /app
COPY bin/memory-migrate /app/memory-migrate
COPY bin/db-migrate /app/db-migrate
COPY bin/memory-service /app/memory-service
COPY configs/ /app/configs/
EXPOSE 30002
ENTRYPOINT ["/app/memory-service"]
