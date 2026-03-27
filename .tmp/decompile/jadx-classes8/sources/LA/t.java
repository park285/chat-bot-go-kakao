package LA;

import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FloatingMetricsService.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\bJ\u0015\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\nH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011¨\u0006\u0013"}, d2 = {"LLA/t;", "LLA/r;", "<init>", "()V", "LLA/q;", "floatingMetricsOwner", "", "b", "(LLA/q;)V", "c", "", "a", "()Ljava/util/List;", "LLA/e;", "LLA/e;", "metricsPositionAligner", "", "Ljava/util/List;", "owners", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class t implements r {
    public static final t a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final e metricsPositionAligner;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final List<q> owners;
    public static final int d;

    static {
        t tVar = new t();
        a = tVar;
        metricsPositionAligner = new e(tVar);
        owners = new ArrayList();
        d = 8;
    }

    @Override // LA.r
    public synchronized List<q> a() {
        return owners;
    }

    public final synchronized void b(q floatingMetricsOwner) {
        Intrinsics.j(floatingMetricsOwner, "floatingMetricsOwner");
        floatingMetricsOwner.f(metricsPositionAligner);
        owners.add(floatingMetricsOwner);
    }

    public final synchronized void c(q floatingMetricsOwner) {
        Intrinsics.j(floatingMetricsOwner, "floatingMetricsOwner");
        owners.remove(floatingMetricsOwner);
    }
}
