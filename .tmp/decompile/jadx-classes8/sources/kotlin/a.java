package kotlin;

import U0.a0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import bg0.q;
import dg0.V0;
import dg0.e0;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: SameCiTopBar.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();
    public static Function2<l, Integer, Unit> b = c.c(-757416969, false, C0069a.C);
    public static Function2<l, Integer, Unit> c = c.c(396846357, false, b.C);

    /* JADX INFO: renamed from: K80.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SameCiTopBar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0069a implements Function2<l, Integer, Unit> {
        public static final C0069a C = new C0069a();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-757416969, i, -1, "com.kakaopay.account.sameci.component.ComposableSingletons$SameCiTopBarKt.lambda-1.<anonymous> (SameCiTopBar.kt:55)");
            }
            a0.a(V0.a(dg0.a.a), "back", (d) null, q.a.a(lVar, q.b).m(), lVar, 48, 4);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: SameCiTopBar.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public static final b C = new b();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(396846357, i, -1, "com.kakaopay.account.sameci.component.ComposableSingletons$SameCiTopBarKt.lambda-2.<anonymous> (SameCiTopBar.kt:38)");
            }
            a0.a(e0.a(dg0.a.a), (String) null, (d) null, q.a.a(lVar, q.b).m(), lVar, 48, 4);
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

    public final Function2<l, Integer, Unit> b() {
        return c;
    }
}
