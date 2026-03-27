package kotlin;

import K1.I;
import M1.g;
import Nf0.r;
import Nf0.t;
import R1.i;
import U0.l1;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import bg0.q;
import g2.k;
import j2.h;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import ry0.C0761g;

/* JADX INFO: compiled from: SameCiTextWithBadge.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "", "text", "", "b", "(Landroidx/compose/ui/d;Ljava/lang/String;Landroidx/compose/runtime/l;II)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class l {
    public static final void b(d dVar, final String str, androidx.compose.runtime.l lVar, final int i, final int i2) {
        final d dVar2;
        int i3;
        Intrinsics.j(str, "text");
        androidx.compose.runtime.l lVarA = lVar.A(-1017881930);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            dVar2 = dVar;
        } else if ((i & 6) == 0) {
            dVar2 = dVar;
            i3 = i | (lVarA.r(dVar2) ? 4 : 2);
        } else {
            dVar2 = dVar;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.r(str) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && lVarA.c()) {
            lVarA.m();
        } else {
            d dVar3 = i4 != 0 ? d.z0 : dVar2;
            if (o.L()) {
                o.U(-1017881930, i3, -1, "com.kakaopay.account.sameci.component.SameCiTextWithBadge (SameCiTextWithBadge.kt:25)");
            }
            d dVarH = y0.h(i0.k(dVar3, 0.0f, h.g(16), 1, (Object) null), 0.0f, 1, (Object) null);
            I iB = t0.b(f.a.g(), c.a.i(), lVarA, 48);
            int iA = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarH);
            g.a aVar = g.c0;
            Function0 function0A = aVar.a();
            if (lVarA.B() == null) {
                j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            androidx.compose.runtime.l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iB, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            w0 w0Var = w0.a;
            d.a aVar2 = d.z0;
            d dVarA = w0Var.a(aVar2, 1.0f, false);
            q qVar = q.a;
            int i5 = q.b;
            d dVar4 = dVar3;
            l1.b(str, dVarA, qVar.a(lVarA, i5).m(), 0L, (z) null, E.D.e(), (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVarA, i5).a(), lVarA, ((i3 >> 3) & 14) | 196608, 0, 65496);
            lVarA = lVarA;
            r.v(i.a(C0761g.s0, lVarA, 0), Nf0.c.GREY, y0.D(i0.m(aVar2, h.g(4), 0.0f, 0.0f, 0.0f, 14, (Object) null), (c) null, false, 3, (Object) null), true, t.SMALL, (Nf0.d) null, 0L, 0.0f, lVarA, 28080, 224);
            lVarA.i();
            if (o.L()) {
                o.T();
            }
            dVar2 = dVar4;
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: K80.k
                public final Object invoke(Object obj, Object obj2) {
                    return l.c(dVar2, str, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(d dVar, String str, int i, int i2, androidx.compose.runtime.l lVar, int i3) {
        b(dVar, str, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }
}
