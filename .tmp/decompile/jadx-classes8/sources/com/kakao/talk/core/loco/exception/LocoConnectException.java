package com.kakao.talk.core.loco.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoConnectException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0010\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/core/loco/exception/LocoConnectException;", "Lcom/kakao/talk/core/loco/exception/LocoException;", "", "host", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "C", "Ljava/lang/String;", "c", "()Ljava/lang/String;", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class LocoConnectException extends LocoException {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final String host;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocoConnectException(String str, Exception exc) {
        super(exc);
        Intrinsics.j(str, "host");
        Intrinsics.j(exc, "cause");
        this.host = str;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getHost() {
        return this.host;
    }
}
