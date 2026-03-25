package com.kakao.talk.drawer.error;

import com.kakao.talk.core.exception.NonCrashLogException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerNonCrashException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bB\u001d\b\u0016\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakao/talk/drawer/error/DrawerNonCrashException;", "Lcom/kakao/talk/core/exception/NonCrashLogException;", "e", "", "<init>", "(Ljava/lang/Throwable;)V", "message", "", "(Ljava/lang/String;)V", "throwable", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class DrawerNonCrashException extends NonCrashLogException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerNonCrashException(Throwable th) {
        super(th);
        Intrinsics.j(th, "e");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerNonCrashException(String str) {
        super(str);
        Intrinsics.j(str, "message");
    }

    public DrawerNonCrashException(String str, Throwable th) {
        super(str, th);
    }
}
