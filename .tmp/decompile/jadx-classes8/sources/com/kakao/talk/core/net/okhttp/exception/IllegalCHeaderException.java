package com.kakao.talk.core.net.okhttp.exception;

import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: compiled from: IllegalCHeaderException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakao/talk/core/net/okhttp/exception/IllegalCHeaderException;", "Lcom/kakao/talk/core/net/okhttp/exception/TalkServiceException;", "requestKey", "", "responseKey", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IllegalCHeaderException extends TalkServiceException {
    /* JADX WARN: Illegal instructions before constructor call */
    public IllegalCHeaderException(String str, String str2) {
        Intrinsics.j(str, "requestKey");
        Intrinsics.j(str2, "responseKey");
        StringCompanionObject stringCompanionObject = StringCompanionObject.a;
        String str3 = String.format(Locale.US, "Mismatched request key %s with %s", Arrays.copyOf(new Object[]{str, str2}, 2));
        Intrinsics.i(str3, "format(...)");
        super(str3);
    }
}
