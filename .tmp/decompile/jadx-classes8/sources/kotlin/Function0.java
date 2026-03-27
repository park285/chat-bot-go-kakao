package kotlin;

import Qt0.a;
import Qt0.f;
import St0.h;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K80.j, reason: from Kotlin metadata */
/* JADX INFO: compiled from: SameCiScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lkotlin/Function0;", "", "block", "b", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/l;I)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class Function0 {
    public static final void b(final Function2<? super l, ? super Integer, Unit> function2, l lVar, final int i) {
        int i2;
        Intrinsics.j(function2, "block");
        l lVarA = lVar.A(608698257);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(function2) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(608698257, i2, -1, "com.kakaopay.account.sameci.component.SameCiScreen (SameCiScreen.kt:8)");
            }
            function2.invoke(lVarA, Integer.valueOf(i2 & 14));
            h.k((a) null, (f) null, (Boolean) null, (Function2) null, lVarA, 0, 15);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: K80.i
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.c(function2, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(Function2 function2, int i, l lVar, int i2) {
        b(function2, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
