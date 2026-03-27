package cu;

import K1.I;
import M1.g;
import R1.i;
import V1.V;
import a1.E0;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import eu.Preview;
import eu.Summary;
import g2.k;
import iq.EnumC2825b;
import j2.h;
import j2.w;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C1818z;
import v1.C2981v0;
import v1.InterfaceC2983w0;
import v1.x0;

/* JADX INFO: compiled from: ExpiringMediaAlarmItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a_\u0010\r\u001a\u00020\b2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0014\u0010\f\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b\u0018\u00010\u000bH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a%\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0003¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"", "Leu/a;", "previews", "Leu/b;", "summary", "", "portrait", "Lkotlin/Function0;", "", "onClickButton", "onClickThumbnail", "Lkotlin/Function1;", "onDeleteAllMediaInChatRoomForDebug", "g", "(Ljava/util/List;Leu/b;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;I)V", "onActionButtonClick", "m", "(Leu/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g {
    public static final void g(final List<Preview> list, final Summary summary, final boolean z, final Function0<Unit> function0, final Function0<Unit> function02, final Function1<? super Preview, Unit> function1, l lVar, final int i) {
        int i2;
        Function1<? super Preview, Unit> function12;
        Intrinsics.j(list, "previews");
        Intrinsics.j(summary, "summary");
        Intrinsics.j(function0, "onClickButton");
        Intrinsics.j(function02, "onClickThumbnail");
        l lVarA = lVar.A(-1442035371);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(list) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.r(summary) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.u(z) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= lVarA.P(function02) ? Op.c.DELETED_ALL_CHAT_TYPE : 8192;
        }
        if ((196608 & i) == 0) {
            function12 = function1;
            i2 |= lVarA.P(function12) ? 131072 : 65536;
        } else {
            function12 = function1;
        }
        int i3 = i2;
        if ((74899 & i3) == 74898 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(-1442035371, i3, -1, "com.kakao.talk.drawer.expiring.ui.compose.abtest.ExpiringMediaAlarmItem (ExpiringMediaAlarmItem.kt:37)");
            }
            androidx.compose.ui.d dVarC = androidx.compose.foundation.a.c(y0.z(y0.D(androidx.compose.ui.d.z0, (o1.c) null, false, 3, (Object) null), 0.0f, h.g(240), 1, (Object) null), a1.e.a.c(lVarA, a1.e.b).F(), L0.g.c(h.g(16)));
            I iA = q.a(androidx.compose.foundation.layout.f.a.h(), o1.c.a.k(), lVarA, 0);
            int iA2 = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVarC);
            g.a aVar = M1.g.c0;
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
            l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iA, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA2))) {
                lVarA2.H(Integer.valueOf(iA2));
                lVarA2.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            t tVar = t.a;
            if (z && list.size() == 3) {
                lVarA.s(1893988586);
                lVarA.s(-2017112235);
                int i4 = 57344 & i3;
                boolean z2 = i4 == 16384;
                Object objN = lVarA.N();
                if (z2 || objN == l.a.a()) {
                    objN = new Function1() { // from class: cu.a
                        public final Object invoke(Object obj) {
                            return g.h(function02, (Preview) obj);
                        }
                    };
                    lVarA.H(objN);
                }
                Function1 function13 = (Function1) objN;
                lVarA.p();
                lVarA.s(-2017110379);
                boolean z3 = i4 == 16384;
                Object objN2 = lVarA.N();
                if (z3 || objN2 == l.a.a()) {
                    objN2 = new Function0() { // from class: cu.b
                        public final Object invoke() {
                            return g.i(function02);
                        }
                    };
                    lVarA.H(objN2);
                }
                lVarA.p();
                C1818z.J(function13, (Function0) objN2, list, function12, lVarA, ((i3 << 6) & 896) | ((i3 >> 6) & 7168));
                lVarA.p();
            } else {
                lVarA.s(1894273290);
                lVarA.s(-2017103051);
                int i5 = 57344 & i3;
                boolean z4 = i5 == 16384;
                Object objN3 = lVarA.N();
                if (z4 || objN3 == l.a.a()) {
                    objN3 = new Function1() { // from class: cu.c
                        public final Object invoke(Object obj) {
                            return g.j(function02, (Preview) obj);
                        }
                    };
                    lVarA.H(objN3);
                }
                Function1 function14 = (Function1) objN3;
                lVarA.p();
                lVarA.s(-2017101195);
                boolean z5 = i5 == 16384;
                Object objN4 = lVarA.N();
                if (z5 || objN4 == l.a.a()) {
                    objN4 = new Function0() { // from class: cu.d
                        public final Object invoke() {
                            return g.k(function02);
                        }
                    };
                    lVarA.H(objN4);
                }
                lVarA.p();
                C1818z.V(function14, (Function0) objN4, list, function1, lVarA, ((i3 << 6) & 896) | ((i3 >> 6) & 7168));
                lVarA.p();
            }
            m(summary, function0, lVarA, ((i3 >> 3) & 14) | ((i3 >> 6) & 112));
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: cu.e
                public final Object invoke(Object obj, Object obj2) {
                    return g.l(list, summary, z, function0, function02, function1, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit h(Function0 function0, Preview preview) {
        Intrinsics.j(preview, "it");
        function0.invoke();
        return Unit.a;
    }

    public static final Unit i(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    public static final Unit j(Function0 function0, Preview preview) {
        Intrinsics.j(preview, "it");
        function0.invoke();
        return Unit.a;
    }

    public static final Unit k(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    public static final Unit l(List list, Summary summary, boolean z, Function0 function0, Function0 function02, Function1 function1, int i, l lVar, int i2) {
        g(list, summary, z, function0, function02, function1, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final void m(final Summary summary, final Function0<Unit> function0, l lVar, final int i) {
        int i2;
        l lVarA = lVar.A(837610995);
        if ((i & 6) == 0) {
            i2 = (lVarA.r(summary) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(function0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(837610995, i2, -1, "com.kakao.talk.drawer.expiring.ui.compose.abtest.InfoItem (ExpiringMediaAlarmItem.kt:74)");
            }
            d.a aVar = androidx.compose.ui.d.z0;
            androidx.compose.ui.d dVarK = i0.k(y0.h(aVar, 0.0f, 1, (Object) null), h.g(11), 0.0f, 2, (Object) null);
            I iA = q.a(androidx.compose.foundation.layout.f.a.h(), o1.c.a.k(), lVarA, 0);
            int iA2 = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVarK);
            g.a aVar2 = M1.g.c0;
            Function0 function0A = aVar2.a();
            if (lVarA.B() == null) {
                j.c();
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
            A0.a(y0.i(aVar, h.g(13)), lVarA, 6);
            E0.b(i.b(2132019518, new Object[]{Integer.valueOf(summary.getTotalCount())}, lVarA, 6), (androidx.compose.ui.d) null, a1.e.a.c(lVarA, a1.e.b).y(), w.h(18), (z) null, E.D.i(), (p) null, 0L, (k) null, (g2.j) null, 0L, g2.t.a.b(), false, 1, 0, (Function1) null, (V) null, lVarA, 199680, 3120, 120786);
            A0.a(y0.i(aVar, h.g(4)), lVarA, 6);
            C1818z.z(null, summary.getMediaTotalSize(), summary.getFileTotalSize(), lVarA, 0, 1);
            C2981v0.b(null, i.a(2132019519, lVarA, 6), InterfaceC2983w0.b.a, x0.f.a, i0.k(y0.h(aVar, 0.0f, 1, (Object) null), 0.0f, h.g(6), 1, (Object) null), false, null, false, function0, lVarA, ((i2 << 21) & 234881024) | 1600896, 161);
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: cu.f
                public final Object invoke(Object obj, Object obj2) {
                    return g.n(summary, function0, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n(Summary summary, Function0 function0, int i, l lVar, int i2) {
        m(summary, function0, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
