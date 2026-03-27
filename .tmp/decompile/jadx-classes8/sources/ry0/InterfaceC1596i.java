package ry0;

import kotlin.Metadata;

/* JADX INFO: renamed from: aq.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LocoInspection.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Laq/i;", "", "a", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface InterfaceC1596i {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.c;

    /* JADX INFO: renamed from: aq.i$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LocoInspection.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0007\u001a\u00020\u00048\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u000b\u001a\u00020\b8\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Laq/i$a;", "Laq/i;", "<init>", "()V", "Laq/h;", "b", "()Laq/h;", "connectionMonitor", "Laq/c;", "a", "()Laq/c;", "abnormalMonitor", "loco_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion implements InterfaceC1596i {
        public static final /* synthetic */ Companion c = new Companion();
        public final /* synthetic */ C1597j b = C1600m.c();

        public InterfaceC1590c a() {
            return this.b.getAbnormalMonitor();
        }

        public InterfaceC1595h b() {
            return this.b.getConnectionMonitor();
        }
    }
}
