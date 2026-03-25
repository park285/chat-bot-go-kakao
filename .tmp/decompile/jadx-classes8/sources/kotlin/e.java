package kotlin;

import F0.n;
import L0.g;
import M1.g;
import Qf0.t;
import R1.i;
import U0.l1;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.l;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import bg0.q;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeItemEntity;
import g2.j;
import g2.k;
import iq.EnumC2825b;
import j2.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import ry0.C0761g;
import z0.I;

/* JADX INFO: compiled from: NonMaskingRowItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a;\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeItemEntity;", "list", "Lkotlin/Function1;", "", "", "onClick", "c", "(Landroidx/compose/ui/d;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;II)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {

    /* JADX INFO: compiled from: NonMaskingRowItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function3<l, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ Function1<Integer, Unit> C;
        public final /* synthetic */ int D;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super Integer, Unit> function1, int i) {
            this.C = function1;
            this.D = i;
        }

        public static final Unit c(Function1 function1, int i) {
            function1.invoke(Integer.valueOf(i));
            return Unit.a;
        }

        public final void b(l lVar, androidx.compose.runtime.l lVar2, int i) {
            Intrinsics.j(lVar, "$this$FitRow2");
            if ((i & 17) == 16 && lVar2.c()) {
                lVar2.m();
                return;
            }
            if (o.L()) {
                o.U(919525388, i, -1, "com.kakaopay.account.sameci.component.NonMaskingRowItem.<anonymous>.<anonymous>.<anonymous> (NonMaskingRowItem.kt:45)");
            }
            d dVarD = y0.D(d.z0, (c) null, false, 3, (Object) null);
            t.e eVar = new t.e((t.d) null, 1, (DefaultConstructorMarker) null);
            String strA = i.a(C0761g.W, lVar2, 0);
            lVar2.s(1266489361);
            boolean zR = lVar2.r(this.C) | lVar2.w(this.D);
            final Function1<Integer, Unit> function1 = this.C;
            final int i2 = this.D;
            Object objN = lVar2.N();
            if (zR || objN == androidx.compose.runtime.l.a.a()) {
                objN = new Function0() { // from class: K80.d
                    public final Object invoke() {
                        return e.a.c(function1, i2);
                    }
                };
                lVar2.H(objN);
            }
            lVar2.p();
            Qf0.l.E((Function0) objN, eVar, dVarD, (String) null, (n) null, (I) null, (z1.b) null, strA, 0, false, false, lVar2, 384, 0, 1912);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((l) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: NonMaskingRowItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function3<s, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ SameCiAccountMeItemEntity C;

        public b(SameCiAccountMeItemEntity sameCiAccountMeItemEntity) {
            this.C = sameCiAccountMeItemEntity;
        }

        public final void a(s sVar, androidx.compose.runtime.l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitRow2");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1002362916, i, -1, "com.kakaopay.account.sameci.component.NonMaskingRowItem.<anonymous>.<anonymous>.<anonymous> (NonMaskingRowItem.kt:57)");
            }
            String displayId = this.C.getDisplayId();
            q qVar = q.a;
            int i2 = q.b;
            l1.b(displayId, (d) null, qVar.a(lVar, i2).m(), 0L, (z) null, E.D.e(), (p) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i2).d(), lVar, 196608, 0, 65498);
            l1.b(i.a(C0761g.X, lVar, 0) + " " + this.C.getLastAccessAt(), i0.m(d.z0, 0.0f, h.g(4), 0.0f, 0.0f, 13, (Object) null), qVar.a(lVar, i2).u(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i2).a(), lVar, 48, 0, 65528);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((s) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public static final void c(d dVar, final List<SameCiAccountMeItemEntity> list, final Function1<? super Integer, Unit> function1, androidx.compose.runtime.l lVar, final int i, final int i2) {
        d dVar2;
        int i3;
        androidx.compose.runtime.l lVar2;
        final d dVar3;
        Intrinsics.j(list, "list");
        Intrinsics.j(function1, "onClick");
        androidx.compose.runtime.l lVarA = lVar.A(1272626012);
        boolean z = true;
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            dVar2 = dVar;
        } else if ((i & 6) == 0) {
            dVar2 = dVar;
            i3 = (lVarA.r(dVar2) ? 4 : 2) | i;
        } else {
            dVar2 = dVar;
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= lVarA.P(list) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= lVarA.P(function1) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar3 = dVar2;
        } else {
            d dVar4 = i4 != 0 ? d.z0 : dVar2;
            if (o.L()) {
                o.U(1272626012, i3, -1, "com.kakaopay.account.sameci.component.NonMaskingRowItem (NonMaskingRowItem.kt:29)");
            }
            float f = 24;
            Object obj = null;
            d dVarC = androidx.compose.foundation.a.c(i0.m(i0.k(dVar4, h.g(f), 0.0f, 2, (Object) null), 0.0f, h.g(f), 0.0f, h.g(8), 5, (Object) null), bg0.d.u(q.a.a(lVarA, q.b), lVarA, 0), g.c(h.g(16)));
            K1.I iA = androidx.compose.foundation.layout.q.a(f.a.h(), c.a.k(), lVarA, 0);
            int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarC);
            g.a aVar = M1.g.c0;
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
            androidx.compose.runtime.l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iA, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA2))) {
                lVarA2.H(Integer.valueOf(iA2));
                lVarA2.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.a;
            lVarA.s(631311317);
            int i5 = 0;
            for (Object obj2 : list) {
                int i6 = i5 + 1;
                if (i5 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SameCiAccountMeItemEntity sameCiAccountMeItemEntity = (SameCiAccountMeItemEntity) obj2;
                k0 k0VarB = i0.b(h.g(f), h.g(12));
                c cVarE = c.a.e();
                lVarA.s(-995404370);
                Object objN = lVarA.N();
                if (objN == androidx.compose.runtime.l.a.a()) {
                    objN = new Function0() { // from class: K80.b
                        public final Object invoke() {
                            return e.d();
                        }
                    };
                    lVarA.H(objN);
                }
                lVarA.p();
                j1.a aVarE = j1.c.e(919525388, z, new a(function1, i5), lVarA, 54);
                j1.a aVarE2 = j1.c.e(1002362916, z, new b(sameCiAccountMeItemEntity), lVarA, 54);
                int i7 = i5;
                androidx.compose.runtime.l lVar3 = lVarA;
                Object obj3 = obj;
                boolean z2 = z;
                d dVar5 = dVar4;
                float f2 = f;
                Jg0.e.d((Function0) objN, (d) null, false, (T1.i) null, k0VarB, (n) null, (I) null, (c) null, cVarE, (Function3) null, aVarE, aVarE2, lVar3, 100688262, 54, 746);
                lVar3.s(631357590);
                if (CollectionsKt.getLastIndex(list) != i7) {
                    Tf0.g.j(i0.k(d.z0, h.g(f2), 0.0f, 2, obj3), 0.0f, 0.0f, lVar3, 6, 6);
                }
                lVar3.p();
                obj = obj3;
                lVarA = lVar3;
                i5 = i6;
                dVar4 = dVar5;
                f = f2;
                z = z2;
            }
            d dVar6 = dVar4;
            lVar2 = lVarA;
            lVar2.p();
            lVar2.i();
            if (o.L()) {
                o.T();
            }
            dVar3 = dVar6;
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: K80.c
                public final Object invoke(Object obj4, Object obj5) {
                    return e.e(dVar3, list, function1, i, i2, (androidx.compose.runtime.l) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    public static final Unit d() {
        return Unit.a;
    }

    public static final Unit e(d dVar, List list, Function1 function1, int i, int i2, androidx.compose.runtime.l lVar, int i3) {
        c(dVar, list, function1, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }
}
