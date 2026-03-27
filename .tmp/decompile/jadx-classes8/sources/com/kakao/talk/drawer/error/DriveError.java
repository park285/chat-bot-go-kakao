package com.kakao.talk.drawer.error;

import Tt.k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerError.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakao/talk/drawer/error/DriveError;", "Lcom/kakao/talk/drawer/error/DrawerError;", "LTt/k;", "errorType", "", "throwable", "<init>", "(LTt/k;Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DriveError extends DrawerError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DriveError(k kVar, Throwable th) {
        super(kVar, th);
        Intrinsics.j(kVar, "errorType");
    }

    public /* synthetic */ DriveError(k kVar, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(kVar, (i & 2) != 0 ? null : th);
    }
}
