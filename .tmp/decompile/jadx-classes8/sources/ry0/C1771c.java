package ry0;

import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: renamed from: bu.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class C1771c {
    public static final C1771c a = new C1771c();
    public static Function2<l, Integer, Unit> b = c.c(414428774, false, a.C);

    /* JADX INFO: renamed from: bu.c$a */
    /* JADX INFO: compiled from: ExpiringMediaScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function2<l, Integer, Unit> {
        public static final a C = new a();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(414428774, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ComposableSingletons$ExpiringMediaScreenKt.lambda-1.<anonymous> (ExpiringMediaScreen.kt:120)");
            }
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public final Function2<l, Integer, Unit> a() {
        return b;
    }
}
