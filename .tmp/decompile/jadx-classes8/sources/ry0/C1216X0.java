package ry0;

import Bg0.b;
import C6.T;
import F0.n;
import G6.k;
import M1.g;
import R1.i;
import V1.V;
import Y80.k;
import a1.E0;
import a2.E;
import a2.p;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import g2.j;
import j2.h;
import java.util.Map;
import jg0.m;
import jg0.q;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import rx0.a;
import ry0.C0760f;
import ry0.C0761g;
import ry0.C1216X0;
import ug0.A;
import ug0.F;
import ug0.e;
import ug0.x;
import ug0.z;
import v1.t0;
import z0.I;
import z0.P;
import z0.f;

/* JADX INFO: renamed from: X80.X0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aI\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f²\u0006\u000e\u0010\u000e\u001a\u0004\u0018\u00010\r8\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "LX80/F1;", "uiState", "LY80/k;", "loadingTracker", "LY80/a;", "completedTracker", "Lkotlin/Function0;", "", "onComplete", "d", "(Landroidx/compose/ui/d;LX80/F1;LY80/k;LY80/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "LC6/h;", "composition", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1216X0 {

    /* JADX INFO: renamed from: X80.X0$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingLoadingScreenKt$PayAccountSwitchingLoadingScreen$3$1", f = "PayAccountSwitchingLoadingScreen.kt", l = {67}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ A D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(A a, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                A a = this.D;
                this.C = 1;
                if (f.d(a, (P) null, this, 1, (Object) null) == objF) {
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

    /* JADX INFO: renamed from: X80.X0$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingLoadingScreenKt$PayAccountSwitchingLoadingScreen$4$1", f = "PayAccountSwitchingLoadingScreen.kt", l = {71}, m = "invokeSuspend")
    public static final class C1217b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ B D;
        public final /* synthetic */ SwitchingLoadingUiState E;
        public final /* synthetic */ k F;
        public final /* synthetic */ Y80.a G;

        /* JADX INFO: renamed from: X80.X0$b$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingLoadingScreenKt$PayAccountSwitchingLoadingScreen$4$1$1", f = "PayAccountSwitchingLoadingScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0187a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ SwitchingLoadingUiState D;
            public final /* synthetic */ k E;
            public final /* synthetic */ Y80.a F;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0187a(SwitchingLoadingUiState switchingLoadingUiState, k kVar, Y80.a aVar, Continuation<? super C0187a> continuation) {
                super(2, continuation);
                this.D = switchingLoadingUiState;
                this.E = kVar;
                this.F = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0187a(this.D, this.E, this.F, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                if (this.D.getLoading()) {
                    k kVar = this.E;
                    if (kVar != null) {
                        kVar.a();
                    }
                } else {
                    Y80.a aVar = this.F;
                    if (aVar != null) {
                        aVar.a();
                    }
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1217b(B b, SwitchingLoadingUiState switchingLoadingUiState, k kVar, Y80.a aVar, Continuation<? super C1217b> continuation) {
            super(2, continuation);
            this.D = b;
            this.E = switchingLoadingUiState;
            this.F = kVar;
            this.G = aVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1217b(this.D, this.E, this.F, this.G, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = this.D;
                s.b bVar = s.b.RESUMED;
                C0187a c0187a = new C0187a(this.E, this.F, this.G, null);
                this.C = 1;
                if (U.b(b, bVar, c0187a, this) == objF) {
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

    /* JADX INFO: renamed from: X80.X0$c */
    /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ SwitchingLoadingUiState C;
        public final /* synthetic */ A D;
        public final /* synthetic */ Y80.a E;
        public final /* synthetic */ Function0<Unit> F;

        /* JADX INFO: renamed from: X80.X0$c$a */
        /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
            public final /* synthetic */ A C;
            public final /* synthetic */ Y80.a D;
            public final /* synthetic */ Function0<Unit> E;

            /* JADX INFO: renamed from: X80.X0$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PayAccountSwitchingLoadingScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0188a implements Function2<l, Integer, Unit> {
                public final /* synthetic */ Y80.a C;
                public final /* synthetic */ Function0<Unit> D;

                public C0188a(Y80.a aVar, Function0<Unit> function0) {
                    this.C = aVar;
                    this.D = function0;
                }

                public static final Unit d(final Y80.a aVar, final Function0 function0) {
                    Gl0.k.a.b(400L, new Function0() { // from class: X80.Z0
                        public final Object invoke() {
                            return C1216X0.c.a.C0188a.i(aVar, function0);
                        }
                    });
                    return Unit.a;
                }

                public static final Unit i(Y80.a aVar, Function0 function0) {
                    if (aVar != null) {
                        aVar.b();
                    }
                    function0.invoke();
                    return Unit.a;
                }

                public final void c(l lVar, int i) {
                    if ((i & 3) == 2 && lVar.c()) {
                        lVar.m();
                        return;
                    }
                    if (o.L()) {
                        o.U(-867180831, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingLoadingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingLoadingScreen.kt:152)");
                    }
                    d dVarH = y0.h(i0.m(d.z0, 0.0f, h.g(4), 0.0f, 0.0f, 13, (Object) null), 0.0f, 1, (Object) null);
                    String strA = i.a(C0761g.q0, lVar, 0);
                    q.c cVar = q.c.a;
                    m.b bVar = m.b.a;
                    lVar.s(-1180322269);
                    boolean zP = lVar.P(this.C) | lVar.r(this.D);
                    final Y80.a aVar = this.C;
                    final Function0<Unit> function0 = this.D;
                    Object objN = lVar.N();
                    if (zP || objN == l.a.a()) {
                        objN = new Function0() { // from class: X80.Y0
                            public final Object invoke() {
                                return C1216X0.c.a.C0188a.d(aVar, function0);
                            }
                        };
                        lVar.H(objN);
                    }
                    lVar.p();
                    jg0.k.u(strA, (Function0) objN, dVarH, (String) null, false, 0, 0, false, 0, (n) null, (I) null, false, cVar, bVar, false, (V) null, lVar, 384, 3456, 53240);
                    if (o.L()) {
                        o.T();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    c((l) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            }

            public a(A a, Y80.a aVar, Function0<Unit> function0) {
                this.C = a;
                this.D = aVar;
                this.E = function0;
            }

            public final void a(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
                Intrinsics.j(lVar, "$this$FitFloatingButton");
                if ((i & 17) == 16 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1449571694, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingLoadingScreen.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingLoadingScreen.kt:142)");
                }
                x.p(C1234e.a.b(), (d) null, this.C, (z) null, e.a.b(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, lVar2, 0, e.e, 1023), (ug0.a) null, 0.0f, 0.0f, ug0.c.TopCenter, (ug0.B) null, (F) null, false, false, (Function0) null, (Function1) null, (Function1) null, j1.c.e(-867180831, true, new C0188a(this.D, this.E), lVar2, 54), lVar2, 100663302, 1572864, 65258);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public c(SwitchingLoadingUiState switchingLoadingUiState, A a2, Y80.a aVar, Function0<Unit> function0) {
            this.C = switchingLoadingUiState;
            this.D = a2;
            this.E = aVar;
            this.F = function0;
        }

        public static final C6.h b(G6.i iVar) {
            return (C6.h) iVar.getValue();
        }

        public final void a(k0 k0Var, l lVar, int i) {
            int i2;
            d dVar;
            A a2;
            Y80.a aVar;
            Function0<Unit> function0;
            androidx.compose.foundation.layout.l lVar2;
            SwitchingLoadingUiState switchingLoadingUiState;
            d dVar2;
            l lVar3 = lVar;
            Intrinsics.j(k0Var, "innerPadding");
            if ((i & 6) == 0) {
                i2 = i | (lVar3.r(k0Var) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && lVar3.c()) {
                lVar3.m();
                return;
            }
            if (o.L()) {
                o.U(-1624085804, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingLoadingScreen.<anonymous> (PayAccountSwitchingLoadingScreen.kt:84)");
            }
            d dVar3 = d.z0;
            d dVarH = i0.h(y0.f(dVar3, 0.0f, 1, (Object) null), k0Var);
            SwitchingLoadingUiState switchingLoadingUiState2 = this.C;
            A a3 = this.D;
            Y80.a aVar2 = this.E;
            Function0<Unit> function02 = this.F;
            c.a aVar3 = o1.c.a;
            K1.I iH = j.h(aVar3.o(), false);
            int iA = androidx.compose.runtime.j.a(lVar3, 0);
            androidx.compose.runtime.x xVarF = lVar3.f();
            d dVarE = androidx.compose.ui.c.e(lVar3, dVarH);
            g.a aVar4 = g.c0;
            Function0 function0A = aVar4.a();
            if (lVar3.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVar3.k();
            if (lVar3.z()) {
                lVar3.T(function0A);
            } else {
                lVar3.g();
            }
            l lVarA = z1.a(lVar3);
            z1.c(lVarA, iH, aVar4.c());
            z1.c(lVarA, xVarF, aVar4.e());
            Function2 function2B = aVar4.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                lVarA.H(Integer.valueOf(iA));
                lVarA.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA, dVarE, aVar4.d());
            androidx.compose.foundation.layout.l lVar4 = androidx.compose.foundation.layout.m.a;
            d dVarM = i0.m(i0.k(y0.h(dVar3, 0.0f, 1, (Object) null), h.g(24), 0.0f, 2, (Object) null), 0.0f, 0.0f, 0.0f, h.g(200), 7, (Object) null);
            K1.I iA2 = androidx.compose.foundation.layout.q.a(androidx.compose.foundation.layout.f.a.h(), aVar3.g(), lVar3, 48);
            int iA3 = androidx.compose.runtime.j.a(lVar3, 0);
            androidx.compose.runtime.x xVarF2 = lVar3.f();
            d dVarE2 = androidx.compose.ui.c.e(lVar3, dVarM);
            Function0 function0A2 = aVar4.a();
            if (lVar3.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVar3.k();
            if (lVar3.z()) {
                lVar3.T(function0A2);
            } else {
                lVar3.g();
            }
            l lVarA2 = z1.a(lVar3);
            z1.c(lVarA2, iA2, aVar4.c());
            z1.c(lVarA2, xVarF2, aVar4.e());
            Function2 function2B2 = aVar4.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA3))) {
                lVarA2.H(Integer.valueOf(iA3));
                lVarA2.d(Integer.valueOf(iA3), function2B2);
            }
            z1.c(lVarA2, dVarE2, aVar4.d());
            t tVar = t.a;
            A0.a(y0.i(dVar3, h.g(40)), lVar3, 6);
            K1.I iH2 = j.h(aVar3.o(), false);
            int iA4 = androidx.compose.runtime.j.a(lVar3, 0);
            androidx.compose.runtime.x xVarF3 = lVar3.f();
            d dVarE3 = androidx.compose.ui.c.e(lVar3, dVar3);
            Function0 function0A3 = aVar4.a();
            if (lVar3.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVar3.k();
            if (lVar3.z()) {
                lVar3.T(function0A3);
            } else {
                lVar3.g();
            }
            l lVarA3 = z1.a(lVar3);
            z1.c(lVarA3, iH2, aVar4.c());
            z1.c(lVarA3, xVarF3, aVar4.e());
            Function2 function2B3 = aVar4.b();
            if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA4))) {
                lVarA3.H(Integer.valueOf(iA4));
                lVarA3.d(Integer.valueOf(iA4), function2B3);
            }
            z1.c(lVarA3, dVarE3, aVar4.d());
            if (switchingLoadingUiState2.getLoading()) {
                lVar3.s(2061973501);
                Vf0.c.c(y0.s(dVar3, h.g(64)), 0.0f, 0.0f, false, false, lVar3, 6, 30);
                lVar3.p();
                lVar2 = lVar4;
                dVar = dVar3;
                switchingLoadingUiState = switchingLoadingUiState2;
                a2 = a3;
                aVar = aVar2;
                function0 = function02;
            } else {
                lVar3.s(2062074034);
                dVar = dVar3;
                a2 = a3;
                aVar = aVar2;
                function0 = function02;
                lVar2 = lVar4;
                switchingLoadingUiState = switchingLoadingUiState2;
                G6.e.a(b(G6.o.r(k.e.a(k.e.b(C0760f.a)), (String) null, (String) null, (String) null, (String) null, (Function3) null, lVar, 0, 62)), (d) null, false, false, (G6.h) null, 0.0f, 0, false, false, false, (T) null, false, false, (G6.l) null, (o1.c) null, (K1.k) null, false, (Map) null, lVar, 0, 0, 262142);
                lVar3 = lVar;
                lVar3.p();
            }
            lVar3.i();
            d dVar4 = dVar;
            A0.a(y0.i(dVar4, h.g(20)), lVar3, 6);
            lVar3.s(-2045517839);
            String strA = i.a(switchingLoadingUiState.getLoading() ? switchingLoadingUiState.getLoadingTitleRes() : switchingLoadingUiState.getCompletedTitleRes(), lVar3, 0);
            lVar3.p();
            j.a aVar5 = g2.j.b;
            g2.j jVarH = g2.j.h(aVar5.a());
            vg0.k kVar = vg0.k.a;
            int i3 = vg0.k.b;
            V vJ = kVar.c(lVar3, i3).j();
            long jO1 = kVar.a(lVar3, i3).o1();
            b bVar = b.a;
            E eC = bVar.c();
            Bg0.c cVar = Bg0.c.a;
            E0.b(strA, (d) null, 0L, 0L, (a2.z) null, (E) null, (p) null, 0L, (g2.k) null, jVarH, 0L, 0, false, 0, 0, (Function1) null, V.e(vJ, jO1, 0L, eC, (a2.z) null, (a2.A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, cVar.g(), (g2.q) null, (V1.B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null), lVar, 0, 0, 65022);
            l lVar5 = lVar;
            A0.a(y0.i(dVar4, h.g(6)), lVar5, 6);
            lVar5.s(-2045501536);
            if (switchingLoadingUiState.getLoading()) {
                dVar2 = dVar4;
            } else {
                dVar2 = dVar4;
                E0.b(i.a(switchingLoadingUiState.getCompletedDescriptionRes(), lVar5, 0), (d) null, 0L, 0L, (a2.z) null, (E) null, (p) null, 0L, (g2.k) null, g2.j.h(aVar5.a()), 0L, 0, false, 0, 0, (Function1) null, V.e(kVar.c(lVar5, i3).d(), kVar.a(lVar5, i3).x(), 0L, bVar.b(), (a2.z) null, (a2.A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, cVar.d(), (g2.q) null, (V1.B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null), lVar, 0, 0, 65022);
                lVar5 = lVar;
            }
            lVar5.p();
            lVar5.i();
            lVar5.s(1086888398);
            if (!switchingLoadingUiState.getLoading()) {
                float f = 16;
                kg0.d.c(lVar2.i(dVar2, aVar3.b()), (kg0.f) null, false, 0L, (kg0.a) null, i0.e(h.g(f), 0.0f, h.g(f), h.g(f), 2, (Object) null), j1.c.e(-1449571694, true, new a(a2, aVar, function0), lVar5, 54), lVar, 1769472, 30);
            }
            lVar.p();
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((k0) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(androidx.compose.ui.d r22, final ry0.SwitchingLoadingUiState r23, Y80.k r24, Y80.a r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.runtime.l r27, final int r28, final int r29) {
        /*
            Method dump skipped, instruction units count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1216X0.d(androidx.compose.ui.d, X80.F1, Y80.k, Y80.a, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit e() {
        return Unit.a;
    }

    public static final Unit f() {
        return Unit.a;
    }

    public static final Unit g(d dVar, SwitchingLoadingUiState switchingLoadingUiState, Y80.k kVar, Y80.a aVar, Function0 function0, int i, int i2, l lVar, int i3) {
        d(dVar, switchingLoadingUiState, kVar, aVar, function0, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }
}
