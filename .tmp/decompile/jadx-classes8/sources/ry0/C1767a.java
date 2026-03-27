package ry0;

import G0.c;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.M0;
import androidx.compose.foundation.layout.N0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import j2.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: bu.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C1767a {
    public static final C1767a a = new C1767a();
    public static Function3<c, l, Integer, Unit> b = j1.c.c(-867948090, false, C0218a.C);
    public static Function3<c, l, Integer, Unit> c = j1.c.c(-1309430969, false, b.C);

    /* JADX INFO: renamed from: bu.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0218a implements Function3<c, l, Integer, Unit> {
        public static final C0218a C = new C0218a();

        public final void a(c cVar, l lVar, int i) {
            Intrinsics.j(cVar, "$this$item");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-867948090, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ComposableSingletons$ExpiringMediaAlarmLogScreenKt.lambda-1.<anonymous> (ExpiringMediaAlarmLogScreen.kt:161)");
            }
            A0.a(y0.i(d.z0, h.g(15)), lVar, 6);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((c) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: bu.a$b */
    /* JADX INFO: compiled from: ExpiringMediaAlarmLogScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function3<c, l, Integer, Unit> {
        public static final b C = new b();

        public final void a(c cVar, l lVar, int i) {
            Intrinsics.j(cVar, "$this$item");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1309430969, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ComposableSingletons$ExpiringMediaAlarmLogScreenKt.lambda-2.<anonymous> (ExpiringMediaAlarmLogScreen.kt:164)");
            }
            A0.a(M0.a(d.z0, N0.g(G0.a, lVar, 6)), lVar, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((c) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public final Function3<c, l, Integer, Unit> a() {
        return b;
    }

    public final Function3<c, l, Integer, Unit> b() {
        return c;
    }
}
