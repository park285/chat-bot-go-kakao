package ry0;

import Fg0.Z;
import Fg0.m0;
import Mg0.P;
import Qf0.t;
import R1.i;
import V1.d;
import Z80.f;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.I0;
import androidx.compose.foundation.layout.N0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.ui.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import bg0.q;
import com.kakaopay.fit.compose.module.bottomsheet.internal.q0;
import j1.c;
import j2.h;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.n;
import rx0.a;
import ry0.C0761g;
import v1.v0;
import z0.I;

/* JADX INFO: renamed from: T80.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiDeRegistrationInfoBottomSheet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;", "sheetState", "Lkotlin/Function0;", "", "onClickHide", "b", "(Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1015c {

    /* JADX INFO: renamed from: T80.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoBottomSheetKt$SameCiDeRegisterInfoBottomSheet$1$1", f = "SameCiDeRegistrationInfoBottomSheet.kt", l = {44}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ f E;

        /* JADX INFO: renamed from: T80.c$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiDeRegistrationInfoBottomSheet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoBottomSheetKt$SameCiDeRegisterInfoBottomSheet$1$1$1", f = "SameCiDeRegistrationInfoBottomSheet.kt", l = {}, m = "invokeSuspend")
        public static final class C0161a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ f D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0161a(f fVar, Continuation<? super C0161a> continuation) {
                super(2, continuation);
                this.D = fVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0161a(this.D, continuation);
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
        public M(s sVar, f fVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = fVar;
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
                C0161a c0161a = new C0161a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0161a, this) == objF) {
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

    /* JADX INFO: renamed from: T80.c$b */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, G0> {
        public static final b C = new b();

        public final G0 a(l lVar, int i) {
            lVar.s(-440021576);
            if (o.L()) {
                o.U(-440021576, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegisterInfoBottomSheet.<anonymous> (SameCiDeRegistrationInfoBottomSheet.kt:52)");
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

    /* JADX INFO: renamed from: T80.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0162c implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;
        public final /* synthetic */ q0 D;

        public C0162c(Function0<Unit> function0, q0 q0Var) {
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
                o.U(1107034434, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegisterInfoBottomSheet.<anonymous> (SameCiDeRegistrationInfoBottomSheet.kt:55)");
            }
            m0.u(this.C, this.D, (d) null, lVar, 0, 4);
            lVar.s(-300556167);
            d.a aVar = new d.a(0, 1, (DefaultConstructorMarker) null);
            aVar.j(i.a(C0761g.v0, lVar, 0));
            V1.d dVarR = aVar.r();
            lVar.p();
            lVar.s(-300550947);
            d.a aVar2 = new d.a(0, 1, (DefaultConstructorMarker) null);
            aVar2.j(i.a(C0761g.u0, lVar, 0));
            Unit unit = Unit.a;
            V1.d dVarR2 = aVar2.r();
            lVar.p();
            m0.y((androidx.compose.ui.d) null, dVarR, (z1.b) null, 0L, dVarR2, (z1.b) null, 0L, (Function3) null, lVar, 0, 237);
            d.a aVar3 = androidx.compose.ui.d.z0;
            float f = 24;
            androidx.compose.ui.d dVarK = i0.k(aVar3, h.g(f), 0.0f, 2, (Object) null);
            String strA = i.a(C0761g.t0, lVar, 0);
            q qVar = q.a;
            int i2 = q.b;
            n.b(dVarK, strA, null, qVar.a(lVar, i2).m(), qVar.c(lVar, i2).c(), lVar, 6, 4);
            n.b(i0.k(aVar3, h.g(f), 0.0f, 2, (Object) null), i.a(C0761g.w0, lVar, 0), null, qVar.a(lVar, i2).m(), qVar.c(lVar, i2).c(), lVar, 6, 4);
            Qf0.l.y(this.C, new t.f((t.d) null, 1, (DefaultConstructorMarker) null), y0.h(i0.m(i0.i(aVar3, h.g(16)), 0.0f, h.g(8), 0.0f, 0.0f, 13, (Object) null), 0.0f, 1, (Object) null), (String) null, (F0.n) null, (I) null, (z1.b) null, i.a(C0761g.q0, lVar, 0), 0, false, false, lVar, 384, 0, 1912);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public static final void b(final q0 q0Var, final Function0<Unit> function0, l lVar, final int i) {
        int i2;
        l lVar2;
        Intrinsics.j(q0Var, "sheetState");
        Intrinsics.j(function0, "onClickHide");
        l lVarA = lVar.A(1719195808);
        if ((i & 6) == 0) {
            i2 = i | (lVarA.r(q0Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(function0) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(1719195808, i2, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegisterInfoBottomSheet (SameCiDeRegistrationInfoBottomSheet.kt:36)");
            }
            lVarA.s(1610163002);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new f();
                lVarA.H(objN);
            }
            f fVar = (f) objN;
            lVarA.p();
            s lifecycle = ((B) lVarA.F(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit = Unit.a;
            lVarA.s(1610168351);
            boolean zP = lVarA.P(lifecycle);
            Object objN2 = lVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new M(lifecycle, fVar, null);
                lVarA.H(objN2);
            }
            lVarA.p();
            O.g(unit, (Function2) objN2, lVarA, 6);
            lVar2 = lVarA;
            m0.t(function0, (androidx.compose.ui.d) null, (k0) null, q0Var, 0.0f, (v0) null, 0L, 0L, 0L, (Function2) null, b.C, false, (P) null, false, c.e(1107034434, true, new C0162c(function0, q0Var), lVarA, 54), lVar2, ((i2 >> 3) & 14) | ((i2 << 9) & 7168), 24576, 15350);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: T80.b
                public final Object invoke(Object obj, Object obj2) {
                    return C1015c.c(q0Var, function0, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(q0 q0Var, Function0 function0, int i, l lVar, int i2) {
        b(q0Var, function0, lVar, androidx.compose.runtime.G0.a(i | 1));
        return Unit.a;
    }
}
