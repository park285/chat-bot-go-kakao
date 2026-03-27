package ry0;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: aq.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoInspection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u000e\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0014\u001a\u00020\u000f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0018\u001a\u00020\u00158\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\u00198\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\n\u0010\u001c¨\u0006\u001e"}, d2 = {"Laq/j;", "Laq/i;", "Laq/n;", "Laq/f;", "connectionImpl", "Laq/a;", "abnormalImpl", "<init>", "(Laq/f;Laq/a;)V", "Laq/h;", "b", "Laq/h;", "d", "()Laq/h;", "connectionMonitor", "Laq/g;", "c", "Laq/g;", "a", "()Laq/g;", "connectionLogger", "Laq/c;", "Laq/c;", "()Laq/c;", "abnormalMonitor", "Laq/b;", "e", "Laq/b;", "()Laq/b;", "abnormalLogger", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class C1597j implements InterfaceC1596i, InterfaceC1601n {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC1595h connectionMonitor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC1594g connectionLogger;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC1590c abnormalMonitor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final InterfaceC1589b abnormalLogger;

    public C1597j(C1593f c1593f, C1588a c1588a) {
        Intrinsics.j(c1593f, "connectionImpl");
        Intrinsics.j(c1588a, "abnormalImpl");
        this.connectionMonitor = c1593f;
        this.connectionLogger = c1593f;
        this.abnormalMonitor = c1588a;
        this.abnormalLogger = c1588a;
    }

    @Override // ry0.InterfaceC1601n
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC1594g getConnectionLogger() {
        return this.connectionLogger;
    }

    @Override // ry0.InterfaceC1601n
    /* JADX INFO: renamed from: b, reason: from getter */
    public InterfaceC1589b getAbnormalLogger() {
        return this.abnormalLogger;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public InterfaceC1590c getAbnormalMonitor() {
        return this.abnormalMonitor;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public InterfaceC1595h getConnectionMonitor() {
        return this.connectionMonitor;
    }
}
