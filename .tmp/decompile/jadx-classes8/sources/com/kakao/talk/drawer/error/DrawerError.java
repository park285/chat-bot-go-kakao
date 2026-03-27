package com.kakao.talk.drawer.error;

import Tt.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerError.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\r\b\u0017\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\fB%\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/talk/drawer/error/DrawerError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "LTt/k;", "errorType", "<init>", "(LTt/k;)V", "", "message", "(LTt/k;Ljava/lang/String;)V", "", "cause", "(LTt/k;Ljava/lang/Throwable;)V", "(LTt/k;Ljava/lang/String;Ljava/lang/Throwable;)V", "C", "LTt/k;", "c", "()LTt/k;", "D", "Ljava/lang/Throwable;", "d", "()Ljava/lang/Throwable;", "throwable", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class DrawerError extends Exception {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final k errorType;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public final Throwable throwable;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawerError(k kVar) {
        this(kVar, null, null);
        Intrinsics.j(kVar, "errorType");
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final k getErrorType() {
        return this.errorType;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final Throwable getThrowable() {
        return this.throwable;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawerError(k kVar, String str) {
        this(kVar, str, null);
        Intrinsics.j(kVar, "errorType");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DrawerError(k kVar, Throwable th) {
        this(kVar, null, th);
        Intrinsics.j(kVar, "errorType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawerError(k kVar, String str, Throwable th) {
        super(str, th);
        Intrinsics.j(kVar, "errorType");
        this.errorType = kVar;
        this.throwable = th;
    }
}
