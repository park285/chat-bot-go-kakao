package ry0;

import F0.m;
import F0.n;
import T1.i;
import V1.V;
import a1.E0;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.b;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import g2.j;
import g2.k;
import j1.c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ug0.e;
import ug0.x;
import z0.I;

/* JADX INFO: compiled from: PayAccountSwitchingTooltipContent.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"", "text", "", "c", "(Ljava/lang/String;Landroidx/compose/runtime/l;I)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class h1 {

    /* JADX INFO: compiled from: PayAccountSwitchingTooltipContent.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ String C;

        public a(String str) {
            this.C = str;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1458844400, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingTooltipContent.<anonymous> (PayAccountSwitchingTooltipContent.kt:20)");
            }
            E0.b(this.C, (d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (V) null, lVar, 0, 0, 131070);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void c(final String str, l lVar, final int i) {
        int i2;
        l lVar2;
        Intrinsics.j(str, "text");
        l lVarA = lVar.A(-1441616668);
        if ((i & 6) == 0) {
            i2 = (lVarA.r(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(-1441616668, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingTooltipContent (PayAccountSwitchingTooltipContent.kt:13)");
            }
            d.a aVar = d.z0;
            lVarA.s(1041105015);
            Object objN = lVarA.N();
            l.a aVar2 = l.a;
            if (objN == aVar2.a()) {
                objN = m.a();
                lVarA.H(objN);
            }
            n nVar = (n) objN;
            lVarA.p();
            lVarA.s(1041107987);
            Object objN2 = lVarA.N();
            if (objN2 == aVar2.a()) {
                objN2 = new Function0() { // from class: X80.f1
                    public final Object invoke() {
                        return h1.d();
                    }
                };
                lVarA.H(objN2);
            }
            lVarA.p();
            lVar2 = lVarA;
            x.I(c.e(-1458844400, true, new a(str), lVar2, 54), b.b(aVar, nVar, (I) null, false, (String) null, (i) null, (Function0) objN2, 28, (Object) null), (Function2) null, (Function2) null, (Function2) null, e.a.b(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, lVar2, 0, e.e, 1023), j.b.a(), 0, lVar2, 390, 152);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: X80.g1
                public final Object invoke(Object obj, Object obj2) {
                    return h1.e(str, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit d() {
        return Unit.a;
    }

    public static final Unit e(String str, int i, l lVar, int i2) {
        c(str, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
