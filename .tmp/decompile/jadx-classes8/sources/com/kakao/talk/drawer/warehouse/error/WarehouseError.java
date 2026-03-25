package com.kakao.talk.drawer.warehouse.error;

import Zv.p;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WarehouseError.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0007\b\u0007\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u001b\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0005\u0010\tB%\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0005\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakao/talk/drawer/warehouse/error/WarehouseError;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "LZv/p;", "errorType", "<init>", "(LZv/p;)V", "", "message", "(LZv/p;Ljava/lang/String;)V", "", "cause", "(LZv/p;Ljava/lang/String;Ljava/lang/Throwable;)V", "C", "LZv/p;", "c", "()LZv/p;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WarehouseError extends Exception {

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public final p errorType;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WarehouseError(p pVar) {
        this(pVar, null, null);
        Intrinsics.j(pVar, "errorType");
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final p getErrorType() {
        return this.errorType;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WarehouseError(p pVar, String str) {
        this(pVar, str, null);
        Intrinsics.j(pVar, "errorType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WarehouseError(p pVar, String str, Throwable th) {
        super(str, th);
        Intrinsics.j(pVar, "errorType");
        this.errorType = pVar;
    }
}
