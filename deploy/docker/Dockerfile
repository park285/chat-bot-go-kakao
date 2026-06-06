# syntax=docker/dockerfile:1.7
# bin/* 바이너리는 scripts/build-go-binaries.sh가 CGO_ENABLED=0 -tags timetzdata로
# 빌드한 정적 바이너리다. tzdata가 임베드돼 있어 distroless(zoneinfo 없음)에서도
# time.LoadLocation("Asia/Seoul")가 동작한다.
FROM gcr.io/distroless/static-debian12@sha256:20bc6c0bc4d625a22a8fde3e55f6515709b32055ef8fb9cfbddaa06d1760f838 AS bot

ARG VERSION=dev
LABEL org.opencontainers.image.title="chat-bot-go-kakao" \
      org.opencontainers.image.source="https://github.com/park285/chat-bot-go-kakao" \
      org.opencontainers.image.version="${VERSION}"

ENV TZ=Asia/Seoul
WORKDIR /app

COPY --chown=65532:65532 --link bin/bot /app/chat-bot
COPY --chown=65532:65532 --link bin/db-migrate /app/db-migrate
COPY --chown=65532:65532 --link bin/healthcheck /app/healthcheck
COPY --chown=65532:65532 --link configs/ /app/configs/

EXPOSE 30001 31001
USER 65532:65532
ENTRYPOINT ["/app/chat-bot"]
