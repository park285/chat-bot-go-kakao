package com.kakao.talk.core.loco.exception;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: LocoConnectTimeoutException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/core/loco/exception/LocoConnectTimeoutException;", "Lcom/kakao/talk/core/loco/exception/LocoConnectException;", "host", "", "cause", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "(Ljava/lang/String;Ljava/lang/Exception;)V", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class LocoConnectTimeoutException extends LocoConnectException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocoConnectTimeoutException(String str, Exception exc) {
        super(str, exc);
        Intrinsics.j(str, "host");
        Intrinsics.j(exc, "cause");
    }
}
