package Cy0;

import K1.I;
import M1.g;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.m;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o2.s;

/* JADX INFO: compiled from: PayOAuthClientActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class a {
    public static final a a = new a();
    public static Function2<l, Integer, Unit> b = j1.c.c(-750990089, false, C0220a.C);
    public static Function2<l, Integer, Unit> c = j1.c.c(286947988, false, b.C);
    public static Function2<l, Integer, Unit> d = j1.c.c(1692758234, false, c.C);

    /* JADX INFO: renamed from: c90.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0220a implements Function2<l, Integer, Unit> {
        public static final C0220a C = new C0220a();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-750990089, i, -1, "com.kakaopay.account.sdk.client.ComposableSingletons$PayOAuthClientActivityKt.lambda-1.<anonymous> (PayOAuthClientActivity.kt:191)");
            }
            d dVarF = y0.f(d.z0, 0.0f, 1, (Object) null);
            I iH = j.h(o1.c.a.e(), false);
            int iA = androidx.compose.runtime.j.a(lVar, 0);
            x xVarF = lVar.f();
            d dVarE = androidx.compose.ui.c.e(lVar, dVarF);
            g.a aVar = g.c0;
            Function0 function0A = aVar.a();
            if (lVar.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVar.k();
            if (lVar.z()) {
                lVar.T(function0A);
            } else {
                lVar.g();
            }
            l lVarA = z1.a(lVar);
            z1.c(lVarA, iH, aVar.c());
            z1.c(lVarA, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                lVarA.H(Integer.valueOf(iA));
                lVarA.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA, dVarE, aVar.d());
            m mVar = m.a;
            pg0.c.c((d) null, 0.0f, 0.0f, false, false, lVar, 0, 31);
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public static final b C = new b();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(286947988, i, -1, "com.kakaopay.account.sdk.client.ComposableSingletons$PayOAuthClientActivityKt.lambda-2.<anonymous> (PayOAuthClientActivity.kt:190)");
            }
            o2.c.c((o1.c) null, 0L, (Function0) null, (s) null, a.a.a(), lVar, 24576, 15);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayOAuthClientActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class c implements Function2<l, Integer, Unit> {
        public static final c C = new c();

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1692758234, i, -1, "com.kakaopay.account.sdk.client.ComposableSingletons$PayOAuthClientActivityKt.lambda-3.<anonymous> (PayOAuthClientActivity.kt:188)");
            }
            vg0.m.b(false, a.a.b(), lVar, 48, 1);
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

    public final Function2<l, Integer, Unit> c() {
        return d;
    }
}
