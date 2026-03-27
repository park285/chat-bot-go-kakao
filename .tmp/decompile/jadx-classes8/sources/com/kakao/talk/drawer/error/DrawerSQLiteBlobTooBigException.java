package com.kakao.talk.drawer.error;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerSQLiteBlobTooBigException.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/kakao/talk/drawer/error/DrawerSQLiteBlobTooBigException;", "Lcom/kakao/talk/drawer/error/DrawerNonCrashException;", "", "message", "<init>", "(Ljava/lang/String;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DrawerSQLiteBlobTooBigException extends DrawerNonCrashException {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerSQLiteBlobTooBigException(String str) {
        super(str);
        Intrinsics.j(str, "message");
    }
}
