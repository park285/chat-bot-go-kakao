package com.kakao.talk.connection.exception;

import com.kakao.talk.application.App;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ConnectValidationException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\b\u0016\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tJ\u000f\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0006¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/connection/exception/ConnectValidationException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "", "errorStringResId", "<init>", "(I)V", "", "message", "(Ljava/lang/String;)V", "c", "()Ljava/lang/String;", "C", "I", "getErrorStringResId", "()I", "setErrorStringResId", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConnectValidationException extends Exception {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public int errorStringResId;

    public ConnectValidationException(int i) {
        this.errorStringResId = i;
    }

    public final String c() {
        return this.errorStringResId != -1 ? App.I.a().getString(this.errorStringResId) : getMessage();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConnectValidationException(String str) {
        super(str);
        Intrinsics.j(str, "message");
        this.errorStringResId = -1;
    }
}
