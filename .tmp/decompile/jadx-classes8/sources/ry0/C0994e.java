package ry0;

import C6.T;
import C6.h;
import F0.n;
import G6.e;
import G6.i;
import G6.k;
import K1.I;
import M1.g;
import Qf0.t;
import U0.l1;
import Z80.d;
import Z80.r;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.K0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import iq.EnumC2825b;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import rx0.a;
import ry0.C0760f;
import ry0.C0761g;
import ry0.C0771q;
import ry0.C0994e;
import ry0.C1578a;
import ry0.InterfaceC0997g;
import v1.v0;
import z1.b;

/* JADX INFO: renamed from: S80.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiDeRegisterLoadingScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a-\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"LJ80/q;", "viewModel", "", "tokenTransactionId", "", "e", "(LJ80/q;Ljava/lang/String;Landroidx/compose/runtime/l;I)V", "LS80/g;", "uiState", "LZ80/d;", "tracker", "Lkotlin/Function0;", "onClickConfirm", "j", "(LS80/g;LZ80/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "LC6/h;", "composition", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0994e {

    /* JADX INFO: renamed from: S80.e$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiDeRegisterLoadingScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.deregister.loading.SameCiDeRegisterLoadingScreenKt$SameCiDeRegisterLoadingRoute$1$1", f = "SameCiDeRegisterLoadingScreen.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ C0771q D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(C0771q c0771q, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = c0771q;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            this.D.j2();
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: S80.e$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiDeRegisterLoadingScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.deregister.loading.SameCiDeRegisterLoadingScreenKt$SameCiDeRegisterLoadingRoute$2$1", f = "SameCiDeRegisterLoadingScreen.kt", l = {68}, m = "invokeSuspend")
    public static final class C0995b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ r E;
        public final /* synthetic */ u1<InterfaceC0997g> F;

        /* JADX INFO: renamed from: S80.e$b$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiDeRegisterLoadingScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.deregister.loading.SameCiDeRegisterLoadingScreenKt$SameCiDeRegisterLoadingRoute$2$1$1", f = "SameCiDeRegisterLoadingScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0137a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ r D;
            public final /* synthetic */ u1<InterfaceC0997g> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0137a(r rVar, u1<? extends InterfaceC0997g> u1Var, Continuation<? super C0137a> continuation) {
                super(2, continuation);
                this.D = rVar;
                this.E = u1Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0137a(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (C0994e.f(this.E) instanceof InterfaceC0997g.a) {
                    ((d) this.D).o();
                } else {
                    ((d) this.D).h();
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0995b(s sVar, r rVar, u1<? extends InterfaceC0997g> u1Var, Continuation<? super C0995b> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = rVar;
            this.F = u1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0995b(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                s sVar = this.D;
                s.b bVar = s.b.RESUMED;
                C0137a c0137a = new C0137a(this.E, this.F, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0137a, this) == objF) {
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

    /* JADX INFO: renamed from: S80.e$c */
    /* JADX INFO: compiled from: SameCiDeRegisterLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function2<l, Integer, Unit> {
        public final /* synthetic */ InterfaceC0997g C;
        public final /* synthetic */ d D;
        public final /* synthetic */ Function0<Unit> E;

        public c(InterfaceC0997g interfaceC0997g, d dVar, Function0<Unit> function0) {
            this.C = interfaceC0997g;
            this.D = dVar;
            this.E = function0;
        }

        public static final h c(i iVar) {
            return (h) iVar.getValue();
        }

        public static final Unit d(d dVar, Function0 function0) {
            dVar.e();
            function0.invoke();
            return Unit.a;
        }

        public final void b(l lVar, int i) {
            androidx.compose.foundation.layout.s sVar;
            Function0<Unit> function0;
            d dVar;
            androidx.compose.ui.d dVar2;
            InterfaceC0997g interfaceC0997g;
            boolean z;
            String strA;
            l lVar2 = lVar;
            if ((i & 3) == 2 && lVar2.c()) {
                lVar2.m();
                return;
            }
            if (o.L()) {
                o.U(-892077160, i, -1, "com.kakaopay.account.sameci.presentation.deregister.loading.SameCiDeRegisterLoadingScreen.<anonymous> (SameCiDeRegisterLoadingScreen.kt:96)");
            }
            androidx.compose.ui.d dVar3 = androidx.compose.ui.d.z0;
            float f = 84;
            androidx.compose.ui.d dVarM = i0.m(y0.f(dVar3, 0.0f, 1, (Object) null), 0.0f, j2.h.g(f), 0.0f, 0.0f, 13, (Object) null);
            c.a aVar = o1.c.a;
            c.b bVarG = aVar.g();
            InterfaceC0997g interfaceC0997g2 = this.C;
            d dVar4 = this.D;
            Function0<Unit> function02 = this.E;
            I iA = q.a(f.a.h(), bVarG, lVar2, 48);
            int iA2 = j.a(lVar2, 0);
            x xVarF = lVar2.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar2, dVarM);
            g.a aVar2 = g.c0;
            Function0 function0A = aVar2.a();
            if (lVar2.B() == null) {
                j.c();
            }
            lVar2.k();
            if (lVar2.z()) {
                lVar2.T(function0A);
            } else {
                lVar2.g();
            }
            l lVarA = z1.a(lVar2);
            z1.c(lVarA, iA, aVar2.c());
            z1.c(lVarA, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA2))) {
                lVarA.H(Integer.valueOf(iA2));
                lVarA.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA, dVarE, aVar2.d());
            androidx.compose.foundation.layout.s sVar2 = t.a;
            if (interfaceC0997g2 instanceof InterfaceC0997g.a) {
                lVar2.s(209569496);
                A0.a(i0.m(dVar3, 0.0f, j2.h.g(f), 0.0f, 0.0f, 13, (Object) null), lVar2, 6);
                Vf0.c.c((androidx.compose.ui.d) null, 0.0f, 0.0f, false, false, lVar2, 0, 31);
                strA = R1.i.a(C0761g.E0, lVar2, 0);
                lVar2.p();
                z = false;
                sVar = sVar2;
                dVar2 = dVar3;
                function0 = function02;
                interfaceC0997g = interfaceC0997g2;
                dVar = dVar4;
            } else {
                lVar2.s(209774499);
                sVar = sVar2;
                function0 = function02;
                dVar = dVar4;
                dVar2 = dVar3;
                interfaceC0997g = interfaceC0997g2;
                e.a(c(G6.o.r(k.e.a(k.e.b(C0760f.a)), (String) null, (String) null, (String) null, (String) null, (Function3) null, lVar, 0, 62)), i0.m(dVar3, 0.0f, j2.h.g(f), 0.0f, 0.0f, 13, (Object) null), false, false, (G6.h) null, 0.0f, 0, false, false, false, (T) null, false, false, (G6.l) null, (o1.c) null, (K1.k) null, false, (Map) null, lVar, 48, 0, 262140);
                lVar2 = lVar;
                z = false;
                strA = R1.i.a(C0761g.D0, lVar2, 0);
                lVar2.p();
            }
            androidx.compose.ui.d dVar5 = dVar2;
            androidx.compose.ui.d dVarM2 = i0.m(sVar.b(dVar5, aVar.g()), 0.0f, j2.h.g(20), 0.0f, 0.0f, 13, (Object) null);
            bg0.q qVar = bg0.q.a;
            int i2 = bg0.q.b;
            l1.b(strA, dVarM2, qVar.a(lVar2, i2).m(), 0L, (z) null, E.D.e(), (p) null, 0L, (g2.k) null, g2.j.h(g2.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar2, i2).k(), lVar, 196608, 0, 64984);
            A0.a(androidx.compose.foundation.layout.s.c(sVar, dVar5, 1.0f, false, 2, (Object) null), lVar, 0);
            lVar.s(-270298694);
            if (interfaceC0997g instanceof InterfaceC0997g.b) {
                androidx.compose.ui.d dVarB = K0.b(y0.h(i0.i(dVar5, j2.h.g(16)), 0.0f, 1, (Object) null));
                String strA2 = R1.i.a(C0761g.q0, lVar, 0);
                t.f fVar = new t.f((t.d) null, 1, (DefaultConstructorMarker) null);
                lVar.s(-270287436);
                final d dVar6 = dVar;
                final Function0<Unit> function03 = function0;
                boolean zP = lVar.P(dVar6) | lVar.r(function03);
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: S80.f
                        public final Object invoke() {
                            return C0994e.c.d(dVar6, function03);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                Qf0.l.y((Function0) objN, fVar, dVarB, (String) null, (n) null, (z0.I) null, (b) null, strA2, 0, false, false, lVar, 0, 0, 1912);
            }
            lVar.p();
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void e(final C0771q c0771q, final String str, l lVar, final int i) {
        int i2;
        Intrinsics.j(c0771q, "viewModel");
        Intrinsics.j(str, "tokenTransactionId");
        l lVarA = lVar.A(1322815901);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(c0771q) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.r(str) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(1322815901, i2, -1, "com.kakaopay.account.sameci.presentation.deregister.loading.SameCiDeRegisterLoadingRoute (SameCiDeRegisterLoadingScreen.kt:48)");
            }
            u1 u1VarC = J3.a.c(c0771q.l2(), (B) null, (s.b) null, (CoroutineContext) null, lVarA, 0, 7);
            final Context context = (Context) lVarA.F(AndroidCompositionLocals_androidKt.g());
            lVarA.s(364664690);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = c0771q.getFromAccountSwitching() ? new Y80.n() : new Z80.e();
                lVarA.H(objN);
            }
            r rVar = (r) objN;
            lVarA.p();
            s lifecycle = ((B) lVarA.F(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit = Unit.a;
            lVarA.s(364674887);
            boolean zP = lVarA.P(c0771q);
            Object objN2 = lVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new M(c0771q, null);
                lVarA.H(objN2);
            }
            lVarA.p();
            O.g(unit, (Function2) objN2, lVarA, 6);
            InterfaceC0997g interfaceC0997gF = f(u1VarC);
            lVarA.s(364678224);
            boolean zP2 = lVarA.P(lifecycle) | lVarA.r(u1VarC) | lVarA.P(rVar);
            Object objN3 = lVarA.N();
            if (zP2 || objN3 == aVar.a()) {
                objN3 = new C0995b(lifecycle, rVar, u1VarC, null);
                lVarA.H(objN3);
            }
            lVarA.p();
            O.g(interfaceC0997gF, (Function2) objN3, lVarA, 0);
            InterfaceC0997g interfaceC0997gF2 = f(u1VarC);
            d dVar = (d) rVar;
            lVarA.s(364690123);
            boolean zP3 = ((i2 & 112) == 32) | lVarA.P(context);
            Object objN4 = lVarA.N();
            if (zP3 || objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: S80.a
                    public final Object invoke() {
                        return C0994e.g(context, str);
                    }
                };
                lVarA.H(objN4);
            }
            lVarA.p();
            j(interfaceC0997gF2, dVar, (Function0) objN4, lVarA, 0);
            lVarA.s(364692970);
            Object objN5 = lVarA.N();
            if (objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: S80.b
                    public final Object invoke() {
                        return C0994e.h();
                    }
                };
                lVarA.H(objN5);
            }
            lVarA.p();
            o.d.a(false, (Function0) objN5, lVarA, 48, 1);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: S80.c
                public final Object invoke(Object obj, Object obj2) {
                    return C0994e.i(c0771q, str, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final InterfaceC0997g f(u1<? extends InterfaceC0997g> u1Var) {
        return (InterfaceC0997g) u1Var.getValue();
    }

    public static final Unit g(Context context, String str) {
        C1578a.d(context, str);
        return Unit.a;
    }

    public static final Unit h() {
        return Unit.a;
    }

    public static final Unit i(C0771q c0771q, String str, int i, l lVar, int i2) {
        e(c0771q, str, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final void j(final InterfaceC0997g interfaceC0997g, final d dVar, final Function0<Unit> function0, l lVar, final int i) {
        int i2;
        l lVarA = lVar.A(-1309639705);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? lVarA.r(interfaceC0997g) : lVarA.P(interfaceC0997g) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? lVarA.r(dVar) : lVarA.P(dVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(function0) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 147) == 146 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(-1309639705, i2, -1, "com.kakaopay.account.sameci.presentation.deregister.loading.SameCiDeRegisterLoadingScreen (SameCiDeRegisterLoadingScreen.kt:94)");
            }
            bg0.p.b((androidx.compose.ui.d) null, (v0) null, 0L, 0L, (z0.j) null, 0.0f, j1.c.e(-892077160, true, new c(interfaceC0997g, dVar, function0), lVarA, 54), lVarA, 1572864, 63);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: S80.d
                public final Object invoke(Object obj, Object obj2) {
                    return C0994e.k(interfaceC0997g, dVar, function0, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit k(InterfaceC0997g interfaceC0997g, d dVar, Function0 function0, int i, l lVar, int i2) {
        j(interfaceC0997g, dVar, function0, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
