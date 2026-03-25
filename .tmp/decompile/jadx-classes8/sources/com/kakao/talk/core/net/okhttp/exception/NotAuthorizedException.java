package com.kakao.talk.core.net.okhttp.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NotAuthorizedException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/net/okhttp/exception/NotAuthorizedException;", "Lcom/kakao/talk/core/net/okhttp/exception/TalkServiceException;", "<init>", "()V", "", "message", "(Ljava/lang/String;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NotAuthorizedException extends TalkServiceException {
    public NotAuthorizedException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotAuthorizedException(String str) {
        super(str);
        Intrinsics.j(str, "message");
    }
}
