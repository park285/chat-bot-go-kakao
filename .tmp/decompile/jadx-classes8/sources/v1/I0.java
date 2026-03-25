package v1;

import K1.I;
import M1.g;
import a1.X;
import a1.e;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.m;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;

/* JADX INFO: compiled from: TdlCircularIndeterminateProgress.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "", "b", "(Landroidx/compose/ui/d;Landroidx/compose/runtime/l;II)V", "core_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class I0 {
    @Deprecated
    public static final void b(final d dVar, l lVar, final int i, final int i2) {
        int i3;
        l lVarA = lVar.A(309647578);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (lVarA.r(dVar) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i3 & 3) == 2 && lVarA.c()) {
            lVarA.m();
        } else {
            if (i4 != 0) {
                dVar = d.z0;
            }
            if (o.L()) {
                o.U(309647578, i3, -1, "com.kakao.talk.core.ui.compose.widget.TdlCircularIndeterminateProgress (TdlCircularIndeterminateProgress.kt:26)");
            }
            I iH = j.h(c.a.e(), false);
            int iA = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVar);
            g.a aVar = g.c0;
            Function0 function0A = aVar.a();
            if (lVarA.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iH, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            m mVar = m.a;
            X.c((d) null, e.a.c(lVarA, e.b).y(), 0.0f, 0L, 0, lVarA, 0, 29);
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: mr.H0
                public final Object invoke(Object obj, Object obj2) {
                    return I0.c(dVar, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(d dVar, int i, int i2, l lVar, int i3) {
        b(dVar, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }
}
