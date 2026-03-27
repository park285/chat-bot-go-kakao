package com.kakao.talk.db.model.chatlog;

import com.kakao.talk.core.exception.NonCrashLogException;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChatLogBlobTooBigExceptionLogger.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/db/model/chatlog/ChatLogBlobTooBigException;", "Lcom/kakao/talk/core/exception/NonCrashLogException;", "message", "", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChatLogBlobTooBigException extends NonCrashLogException {
    public ChatLogBlobTooBigException(String str) {
        super(str);
    }
}
