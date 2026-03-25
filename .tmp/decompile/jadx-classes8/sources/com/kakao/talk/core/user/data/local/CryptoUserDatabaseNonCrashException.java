package com.kakao.talk.core.user.data.local;

import com.kakao.talk.core.exception.NonCrashLogException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: CryptoUserDatabase.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/core/user/data/local/CryptoUserDatabaseNonCrashException;", "Lcom/kakao/talk/core/exception/NonCrashLogException;", "message", "", "throwable", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CryptoUserDatabaseNonCrashException extends NonCrashLogException {
    public /* synthetic */ CryptoUserDatabaseNonCrashException(String str, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : th);
    }

    public CryptoUserDatabaseNonCrashException(String str, Throwable th) {
        super(str, th);
    }
}
