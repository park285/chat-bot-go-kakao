package com.kakao.talk.core.exception;

import kotlin.Metadata;

/* JADX INFO: compiled from: NonCrashLogException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0013\b\u0016\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0003\u0010\u0007B\u0013\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0003\u0010\nB\u001d\b\u0016\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0003\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/kakao/talk/core/exception/NonCrashLogException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "throwable", "", "(Ljava/lang/Throwable;)V", "message", "", "(Ljava/lang/String;)V", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class NonCrashLogException extends Exception {
    public NonCrashLogException() {
    }

    public NonCrashLogException(Throwable th) {
        super(th);
    }

    public NonCrashLogException(String str) {
        super(str);
    }

    public NonCrashLogException(String str, Throwable th) {
        super(str, th);
    }
}
