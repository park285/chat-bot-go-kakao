package com.kakao.talk.drawer.error;

import Tt.k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DrawerError.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0004\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\u000bB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0004\u0010\f¨\u0006\r"}, d2 = {"Lcom/kakao/talk/drawer/error/BackupRestoreError;", "Lcom/kakao/talk/drawer/error/DrawerError;", "LTt/k;", "errorType", "<init>", "(LTt/k;)V", "", "message", "(LTt/k;Ljava/lang/String;)V", "", "cause", "(LTt/k;Ljava/lang/Throwable;)V", "(LTt/k;Ljava/lang/String;Ljava/lang/Throwable;)V", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BackupRestoreError extends DrawerError {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupRestoreError(k kVar) {
        super(kVar);
        Intrinsics.j(kVar, "errorType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupRestoreError(k kVar, String str) {
        super(kVar, str);
        Intrinsics.j(kVar, "errorType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupRestoreError(k kVar, Throwable th) {
        super(kVar, th);
        Intrinsics.j(kVar, "errorType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BackupRestoreError(k kVar, String str, Throwable th) {
        super(kVar, str, th);
        Intrinsics.j(kVar, "errorType");
    }
}
