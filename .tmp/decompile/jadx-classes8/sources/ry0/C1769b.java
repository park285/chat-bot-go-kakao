package ry0;

import androidx.compose.foundation.layout.s;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: bu.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaProfileInfoContainer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C1769b {
    public static final C1769b a = new C1769b();
    public static Function3<s, l, Integer, Unit> b = c.c(1828310219, false, a.C);

    /* JADX INFO: renamed from: bu.b$a */
    /* JADX INFO: compiled from: ExpiringMediaProfileInfoContainer.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function3<s, l, Integer, Unit> {
        public static final a C = new a();

        public final void a(s sVar, l lVar, int i) {
            Intrinsics.j(sVar, "<this>");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1828310219, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ComposableSingletons$ExpiringMediaProfileInfoContainerKt.lambda-1.<anonymous> (ExpiringMediaProfileInfoContainer.kt:67)");
            }
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public final Function3<s, l, Integer, Unit> a() {
        return b;
    }
}
