package com.kakao.talk.core;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ServiceNotFoundException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\t\b\u0016¢\u0006\u0004\b\u0003\u0010\u0004B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0003\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/ServiceNotFoundException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "<init>", "()V", "", "message", "(Ljava/lang/String;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ServiceNotFoundException extends RuntimeException {
    public ServiceNotFoundException() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceNotFoundException(String str) {
        super(str);
        Intrinsics.j(str, "message");
    }
}
