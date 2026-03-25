package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.InterfaceC1590c;
import ty0.a;
import uy0.B;
import uy0.I;
import uy0.g;
import uy0.i;

/* JADX INFO: renamed from: aq.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoInspection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000bR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0014¨\u0006\u0016"}, d2 = {"Laq/a;", "Laq/c;", "Laq/b;", "<init>", "()V", "", "method", "", "timestamp", "", "c", "(Ljava/lang/String;J)V", "reason", "b", "Luy0/B;", "Laq/c$a;", "a", "Luy0/B;", "_logs", "Luy0/g;", "()Luy0/g;", "logs", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1588a implements InterfaceC1590c, InterfaceC1589b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final B<InterfaceC1590c.a> _logs = I.a(0, 64, a.DROP_OLDEST);

    @Override // ry0.InterfaceC1590c
    public g<InterfaceC1590c.a> a() {
        return i.c(this._logs);
    }

    @Override // ry0.InterfaceC1589b
    public void b(String reason, long timestamp) {
        Intrinsics.j(reason, "reason");
        this._logs.d(new InterfaceC1590c.a.FailureOnBoarding(reason, timestamp));
    }

    @Override // ry0.InterfaceC1589b
    public void c(String method, long timestamp) {
        Intrinsics.j(method, "method");
        this._logs.d(new InterfaceC1590c.a.IgnoredPushMethod(method, timestamp));
    }
}
