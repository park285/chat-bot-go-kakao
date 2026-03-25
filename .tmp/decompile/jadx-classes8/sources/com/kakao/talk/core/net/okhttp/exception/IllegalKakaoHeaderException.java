package com.kakao.talk.core.net.okhttp.exception;

import kotlin.Metadata;

/* JADX INFO: compiled from: IllegalKakaoHeaderException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/kakao/talk/core/net/okhttp/exception/IllegalKakaoHeaderException;", "Lcom/kakao/talk/core/net/okhttp/exception/TalkServiceException;", "<init>", "()V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IllegalKakaoHeaderException extends TalkServiceException {
    public IllegalKakaoHeaderException() {
        super("illegal header kakao/talk");
    }
}
