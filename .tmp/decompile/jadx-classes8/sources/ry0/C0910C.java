package ry0;

import Fg0.Z;
import Fg0.m0;
import K1.I;
import M1.g;
import Qf0.t;
import R1.i;
import Z80.m;
import a1.E0;
import a1.G;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.I0;
import androidx.compose.foundation.layout.N0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import com.kakaopay.fit.compose.module.bottomsheet.internal.q0;
import dg0.c0;
import g2.k;
import j2.h;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import rx0.a;
import ry0.C0761g;

/* JADX INFO: renamed from: Q80.C, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiRegisterImpossibleBottomSheet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;", "sheetState", "Lkotlin/Function0;", "", "onClickHide", "d", "(Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "", "text", "g", "(Ljava/lang/String;Landroidx/compose/runtime/l;I)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0910C {

    /* JADX INFO: renamed from: Q80.C$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiRegisterImpossibleBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleBottomSheetKt$SameCiRegisterImpossibleBottomSheet$2$1", f = "SameCiRegisterImpossibleBottomSheet.kt", l = {50}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ m E;

        /* JADX INFO: renamed from: Q80.C$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiRegisterImpossibleBottomSheet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleBottomSheetKt$SameCiRegisterImpossibleBottomSheet$2$1$1", f = "SameCiRegisterImpossibleBottomSheet.kt", l = {}, m = "invokeSuspend")
        public static final class C0119a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ m D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0119a(m mVar, Continuation<? super C0119a> continuation) {
                super(2, continuation);
                this.D = mVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0119a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                this.D.a();
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(s sVar, m mVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = mVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                s sVar = this.D;
                s.b bVar = s.b.RESUMED;
                C0119a c0119a = new C0119a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0119a, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Q80.C$b */
    /* JADX INFO: compiled from: SameCiRegisterImpossibleBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, G0> {
        public static final b C = new b();

        public final G0 a(l lVar, int i) {
            lVar.s(-1901926421);
            if (o.L()) {
                o.U(-1901926421, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleBottomSheet.<anonymous> (SameCiRegisterImpossibleBottomSheet.kt:58)");
            }
            G0 g0D = I0.d(Z.a.f(lVar, 6), N0.d(G0.a, lVar, 6));
            if (o.L()) {
                o.T();
            }
            lVar.p();
            return g0D;
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return a((l) obj, ((Number) obj2).intValue());
        }
    }

    /* JADX INFO: renamed from: Q80.C$c */
    /* JADX INFO: compiled from: SameCiRegisterImpossibleBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;
        public final /* synthetic */ q0 D;

        public c(Function0<Unit> function0, q0 q0Var) {
            this.C = function0;
            this.D = q0Var;
        }

        public final void a(androidx.compose.foundation.layout.s sVar, l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitModalBottomSheet");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(83854625, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleBottomSheet.<anonymous> (SameCiRegisterImpossibleBottomSheet.kt:61)");
            }
            m0.u(this.C, this.D, (d) null, lVar, 0, 4);
            m0.y((d) null, new V1.d(i.a(C0761g.R0, lVar, 0), (List) null, (List) null, 6, (DefaultConstructorMarker) null), (z1.b) null, 0L, (V1.d) null, (z1.b) null, 0L, (Function3) null, lVar, 0, 253);
            Function0<Unit> function0 = this.C;
            d.a aVar = d.z0;
            I iA = q.a(f.a.h(), o1.c.a.k(), lVar, 0);
            int iA2 = j.a(lVar, 0);
            x xVarF = lVar.f();
            d dVarE = androidx.compose.ui.c.e(lVar, aVar);
            g.a aVar2 = g.c0;
            Function0 function0A = aVar2.a();
            if (lVar.B() == null) {
                j.c();
            }
            lVar.k();
            if (lVar.z()) {
                lVar.T(function0A);
            } else {
                lVar.g();
            }
            l lVarA = z1.a(lVar);
            z1.c(lVarA, iA, aVar2.c());
            z1.c(lVarA, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA2))) {
                lVarA.H(Integer.valueOf(iA2));
                lVarA.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA, dVarE, aVar2.d());
            t tVar = t.a;
            C0910C.g(i.a(C0761g.P0, lVar, 0), lVar, 0);
            float f = 56;
            float f2 = 24;
            d dVarM = i0.m(aVar, h.g(f), 0.0f, h.g(f2), 0.0f, 10, (Object) null);
            String strA = i.a(C0761g.L0, lVar, 0);
            bg0.q qVar = bg0.q.a;
            int i2 = bg0.q.b;
            E0.b(strA, dVarM, qVar.a(lVar, i2).u(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i2).b(), lVar, 48, 0, 65528);
            n.b(i0.m(aVar, h.g(f), 0.0f, h.g(f2), 0.0f, 10, (Object) null), i.a(C0761g.M0, lVar, 0), null, qVar.a(lVar, i2).u(), qVar.c(lVar, i2).b(), lVar, 6, 4);
            float f3 = 16;
            n.b(i0.m(aVar, h.g(f), 0.0f, h.g(f2), h.g(f3), 2, (Object) null), i.a(C0761g.N0, lVar, 0), null, qVar.a(lVar, i2).u(), qVar.c(lVar, i2).b(), lVar, 6, 4);
            C0910C.g(i.a(C0761g.Q0, lVar, 0), lVar, 0);
            E0.b(i.a(C0761g.O0, lVar, 0), i0.m(aVar, h.g(f), 0.0f, h.g(f2), h.g(f2), 2, (Object) null), qVar.a(lVar, i2).u(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i2).b(), lVar, 48, 0, 65528);
            Qf0.l.y(function0, new t.f((t.d) null, 1, (DefaultConstructorMarker) null), i0.m(y0.h(aVar, 0.0f, 1, (Object) null), h.g(f3), 0.0f, h.g(f3), h.g(f3), 2, (Object) null), (String) null, (F0.n) null, (z0.I) null, (z1.b) null, i.a(C0761g.q0, lVar, 0), 0, false, false, lVar, 384, 0, 1912);
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(final com.kakaopay.fit.compose.module.bottomsheet.internal.q0 r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.l r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 303
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0910C.d(com.kakaopay.fit.compose.module.bottomsheet.internal.q0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit e() {
        return Unit.a;
    }

    public static final Unit f(q0 q0Var, Function0 function0, int i, int i2, l lVar, int i3) {
        d(q0Var, function0, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void g(final String str, l lVar, final int i) {
        int i2;
        l lVar2;
        l lVarA = lVar.A(1223620133);
        if ((i & 6) == 0) {
            i2 = i | (lVarA.r(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(1223620133, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.SubtitleText (SameCiRegisterImpossibleBottomSheet.kt:109)");
            }
            d.a aVar = d.z0;
            d dVarJ = i0.j(aVar, h.g(24), h.g(12));
            I iB = t0.b(f.a.g(), o1.c.a.i(), lVarA, 48);
            int iA = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarJ);
            g.a aVar2 = g.c0;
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
            z1.c(lVarA2, iB, aVar2.c());
            z1.c(lVarA2, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar2.d());
            w0 w0Var = w0.a;
            A1.d dVarA = c0.a(dg0.a.a);
            bg0.q qVar = bg0.q.a;
            int i3 = bg0.q.b;
            G.a(dVarA, (String) null, (d) null, qVar.a(lVarA, i3).m(), lVarA, 48, 4);
            lVar2 = lVarA;
            E0.b(str, i0.m(aVar, h.g(8), 0.0f, 0.0f, 0.0f, 14, (Object) null), qVar.a(lVarA, i3).m(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVarA, i3).d(), lVar2, (i2 & 14) | 48, 0, 65528);
            lVar2.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: Q80.B
                public final Object invoke(Object obj, Object obj2) {
                    return C0910C.h(str, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit h(String str, int i, l lVar, int i2) {
        g(str, lVar, androidx.compose.runtime.G0.a(i | 1));
        return Unit.a;
    }
}
