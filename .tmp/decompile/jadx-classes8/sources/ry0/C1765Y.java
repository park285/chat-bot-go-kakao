package ry0;

import IZ.V;
import L00.z0;
import M1.g;
import a1.E0;
import a1.e;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import com.kakao.talk.widget.compose.viewinterop.ProfileKt;
import eu.ExpiringMediaAlarmItemUiState;
import eu.Profile;
import g2.j;
import g2.k;
import iq.EnumC2825b;
import j2.h;
import j2.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import v1.I;

/* JADX INFO: renamed from: bu.Y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ExpiringMediaProfileInfoContainer.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\u001aN\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aR\u0010\f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\bH\u0003¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u000f\u0010\u0014\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a!\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Leu/d;", "item", "Leu/g;", "profile", "Lkotlin/Function1;", "", "onChangeExpiringMediaAlarmConfigForDebug", "Landroidx/compose/foundation/layout/s;", "Lkotlin/ExtensionFunctionType;", "content", "q", "(Leu/d;Leu/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/l;I)V", "l", "(Leu/d;Leu/g;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/l;II)V", "", "text", "", "iconResId", "j", "(Ljava/lang/String;ILandroidx/compose/runtime/l;II)V", "o", "(Landroidx/compose/runtime/l;I)V", "s", "(Leu/g;Landroidx/compose/runtime/l;I)V", "Landroidx/compose/ui/d;", "modifier", "", "createdAt", "h", "(Landroidx/compose/ui/d;JLandroidx/compose/runtime/l;II)V", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1765Y {
    public static final void h(d dVar, final long j, l lVar, final int i, final int i2) {
        d dVar2;
        int i3;
        l lVar2;
        l lVarA = lVar.A(519774241);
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
            i3 |= lVarA.x(j) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (i4 != 0) {
                dVar2 = d.z0;
            }
            if (o.L()) {
                o.U(519774241, i3, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaAlarmCreatedAtText (ExpiringMediaProfileInfoContainer.kt:149)");
            }
            lVar2 = lVarA;
            E0.b(z0.h((int) (j / 1000), V.a.I()), dVar2, I.o(e.a.c(lVarA, e.b).z(), 0.6f, 0.0f, 0.0f, 0.0f, 14, (Object) null), w.h(10), (z) null, E.D.f(), (p) null, 0L, (k) null, (j) null, 0L, 0, false, 1, 0, (Function1) null, (V1.V) null, lVar2, ((i3 << 3) & 112) | 199680, 3072, 122832);
            if (o.L()) {
                o.T();
            }
        }
        final d dVar3 = dVar2;
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.W
                public final Object invoke(Object obj, Object obj2) {
                    return C1765Y.i(dVar3, j, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i(d dVar, long j, int i, int i2, l lVar, int i3) {
        h(dVar, j, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(final java.lang.String r26, int r27, androidx.compose.runtime.l r28, final int r29, final int r30) {
        /*
            Method dump skipped, instruction units count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1765Y.j(java.lang.String, int, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit k(String str, int i, int i2, int i3, l lVar, int i4) {
        j(str, i, lVar, G0.a(i2 | 1), i3);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0246  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void l(final eu.ExpiringMediaAlarmItemUiState r19, final eu.Profile r20, kotlin.jvm.functions.Function1<? super eu.ExpiringMediaAlarmItemUiState, kotlin.Unit> r21, kotlin.jvm.functions.Function3<? super androidx.compose.foundation.layout.s, ? super androidx.compose.runtime.l, ? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.l r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 606
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1765Y.l(eu.d, eu.g, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function3, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit m(Function1 function1, ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState) {
        if (function1 != null) {
            function1.invoke(expiringMediaAlarmItemUiState);
        }
        return Unit.a;
    }

    public static final Unit n(ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState, Profile profile, Function1 function1, Function3 function3, int i, int i2, l lVar, int i3) {
        l(expiringMediaAlarmItemUiState, profile, function1, function3, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void o(l lVar, final int i) {
        l lVarA = lVar.A(2133597666);
        if (i == 0 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(2133597666, i, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaProfile (ExpiringMediaProfileInfoContainer.kt:131)");
            }
            ProfileKt.Profile(2131231953, y0.s(d.z0, h.g(38)), lVarA, 54, 0);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.X
                public final Object invoke(Object obj, Object obj2) {
                    return C1765Y.p(i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit p(int i, l lVar, int i2) {
        o(lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final void q(final ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState, final Profile profile, final Function1<? super ExpiringMediaAlarmItemUiState, Unit> function1, final Function3<? super s, ? super l, ? super Integer, Unit> function3, l lVar, final int i) {
        int i2;
        Function1<? super ExpiringMediaAlarmItemUiState, Unit> function12;
        l lVar2;
        Intrinsics.j(expiringMediaAlarmItemUiState, "item");
        Intrinsics.j(profile, "profile");
        Intrinsics.j(function3, "content");
        l lVarA = lVar.A(1891328724);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(expiringMediaAlarmItemUiState) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.r(profile) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            function12 = function1;
            i2 |= lVarA.P(function12) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        } else {
            function12 = function1;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function3) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(1891328724, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.ExpiringMediaProfileInfoContainer (ExpiringMediaProfileInfoContainer.kt:42)");
            }
            d.a aVar = d.z0;
            d dVarH = y0.h(aVar, 0.0f, 1, (Object) null);
            K1.I iA = q.a(f.a.h(), c.a.k(), lVarA, 0);
            int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarH);
            g.a aVar2 = g.c0;
            Function0 function0A = aVar2.a();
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
            z1.c(lVarA2, iA, aVar2.c());
            z1.c(lVarA2, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA2))) {
                lVarA2.H(Integer.valueOf(iA2));
                lVarA2.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA2, dVarE, aVar2.d());
            t tVar = t.a;
            j(z0.H(z0.p((int) (expiringMediaAlarmItemUiState.getAlarmLogCreatedAt() / 1000))), 2131232908, lVarA, 48, 0);
            A0.a(y0.i(aVar, h.g(8)), lVarA, 6);
            lVar2 = lVarA;
            l(expiringMediaAlarmItemUiState, profile, function12, function3, lVar2, i2 & 8190, 0);
            A0.a(y0.i(aVar, h.g(30)), lVar2, 6);
            lVar2.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.Q
                public final Object invoke(Object obj, Object obj2) {
                    return C1765Y.r(expiringMediaAlarmItemUiState, profile, function1, function3, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit r(ExpiringMediaAlarmItemUiState expiringMediaAlarmItemUiState, Profile profile, Function1 function1, Function3 function3, int i, l lVar, int i2) {
        q(expiringMediaAlarmItemUiState, profile, function1, function3, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final void s(final Profile profile, l lVar, final int i) {
        int i2;
        l lVar2;
        l lVarA = lVar.A(-845944108);
        if ((i & 6) == 0) {
            i2 = (lVarA.r(profile) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(-845944108, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.ProfileName (ExpiringMediaProfileInfoContainer.kt:136)");
            }
            lVar2 = lVarA;
            E0.b(profile.getName(), (d) null, e.a.c(lVarA, e.b).y(), w.h(12), (z) null, E.D.f(), (p) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, (V1.V) null, lVar2, 199680, 0, 131026);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: bu.V
                public final Object invoke(Object obj, Object obj2) {
                    return C1765Y.t(profile, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit t(Profile profile, int i, l lVar, int i2) {
        s(profile, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
