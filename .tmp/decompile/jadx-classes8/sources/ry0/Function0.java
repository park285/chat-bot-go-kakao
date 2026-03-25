package ry0;

import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: bu.P, reason: from Kotlin metadata */
/* JADX INFO: compiled from: ExpiringMediaForDebug.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aK\u0010\t\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000f²\u0006\u000e\u0010\u000b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\f\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "onDismissRequest", "", "d", "e", "Lkotlin/Function2;", "", "onConfirm", "c", "(Lkotlin/jvm/functions/Function0;IILkotlin/jvm/functions/Function2;Landroidx/compose/runtime/l;II)V", "text1", "text2", "", "canConfirm", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class Function0 {
    public static final void c(final kotlin.jvm.functions.Function0<Unit> function0, final int i, final int i2, final Function2<? super String, ? super String, Unit> function2, l lVar, final int i3, final int i4) {
        int i5;
        Intrinsics.j(function0, "onDismissRequest");
        Intrinsics.j(function2, "onConfirm");
        l lVarA = lVar.A(-1063731332);
        if ((i4 & 1) != 0) {
            i5 = i3 | 6;
        } else if ((i3 & 6) == 0) {
            i5 = (lVarA.P(function0) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        int i6 = i4 & 2;
        if (i6 != 0) {
            i5 |= 48;
        } else if ((i3 & 48) == 0) {
            i5 |= lVarA.w(i) ? 32 : 16;
        }
        int i7 = i4 & 4;
        if (i7 != 0) {
            i5 |= 384;
        } else if ((i3 & 384) == 0) {
            i5 |= lVarA.w(i2) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i4 & 8) != 0) {
            i5 |= 3072;
        } else if ((i3 & 3072) == 0) {
            i5 |= lVarA.P(function2) ? 2048 : 1024;
        }
        if ((i5 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            S0 s0C = lVarA.C();
            if (s0C != null) {
                s0C.a(new Function2() { // from class: bu.O
                    public final Object invoke(Object obj, Object obj2) {
                        return Function0.e(function0, i, i2, function2, i3, i4, (l) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        int i8 = i;
        if (i6 != 0) {
            i8 = 0;
        }
        int i9 = i7 != 0 ? 0 : i2;
        if (o.L()) {
            o.U(-1063731332, i5, -1, "com.kakao.talk.drawer.expiring.ui.compose.ChangeExpiringMediaAlarmConfigDialogForDebug (ExpiringMediaForDebug.kt:40)");
        }
        if (o.L()) {
            o.T();
        }
        S0 s0C2 = lVarA.C();
        if (s0C2 != null) {
            final int i10 = i8;
            final int i11 = i9;
            s0C2.a(new Function2() { // from class: bu.N
                public final Object invoke(Object obj, Object obj2) {
                    return Function0.d(function0, i10, i11, function2, i3, i4, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit d(kotlin.jvm.functions.Function0 function0, int i, int i2, Function2 function2, int i3, int i4, l lVar, int i5) {
        c(function0, i, i2, function2, lVar, G0.a(i3 | 1), i4);
        return Unit.a;
    }

    public static final Unit e(kotlin.jvm.functions.Function0 function0, int i, int i2, Function2 function2, int i3, int i4, l lVar, int i5) {
        c(function0, i, i2, function2, lVar, G0.a(i3 | 1), i4);
        return Unit.a;
    }
}
