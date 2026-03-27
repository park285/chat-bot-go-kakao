package com.kakaopay.account.sameci.switching.presentation;

import F0.n;
import Gl0.k;
import K1.I;
import M1.g;
import V1.V;
import Y80.q;
import a1.D;
import a1.F;
import a2.A;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import com.kakaopay.account.sameci.switching.presentation.UnavailableConditionUiState;
import com.kakaopay.account.sameci.switching.presentation.g;
import java.util.List;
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
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import ry0.C0761g;
import ry0.M;
import v1.t0;

/* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/i;", "uiState", "LY80/q;", "tiaraTracker", "Lkotlin/Function0;", "", "onClose", "onUnregister", "f", "(Lcom/kakaopay/account/sameci/switching/presentation/i;LY80/q;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Landroidx/compose/ui/d;", "modifier", "onClick", "Lcom/kakaopay/account/sameci/switching/presentation/i$a;", "service", "j", "(Landroidx/compose/ui/d;Lkotlin/jvm/functions/Function0;Lcom/kakaopay/account/sameci/switching/presentation/i$a;Landroidx/compose/runtime/l;II)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class g {

    /* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableConditionScreenKt$PayAccountSwitchingUnavailableConditionScreen$3$1", f = "PayAccountSwitchingUnavailableConditionScreen.kt", l = {58}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ B D;
        public final /* synthetic */ q E;
        public final /* synthetic */ UnavailableConditionUiState F;

        /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableConditionScreenKt$PayAccountSwitchingUnavailableConditionScreen$3$1$1", f = "PayAccountSwitchingUnavailableConditionScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0336a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ q D;
            public final /* synthetic */ UnavailableConditionUiState E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0336a(q qVar, UnavailableConditionUiState unavailableConditionUiState, Continuation<? super C0336a> continuation) {
                super(2, continuation);
                this.D = qVar;
                this.E = unavailableConditionUiState;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0336a(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                q qVar = this.D;
                if (qVar != null) {
                    qVar.d(this.E.getAvailableDuplicatedAccount());
                }
                return Unit.a;
            }

            public final Object invoke(M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(B b, q qVar, UnavailableConditionUiState unavailableConditionUiState, Continuation<? super a> continuation) {
            super(2, continuation);
            this.D = b;
            this.E = qVar;
            this.F = unavailableConditionUiState;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = this.D;
                s.b bVar = s.b.RESUMED;
                C0336a c0336a = new C0336a(this.E, this.F, null);
                this.C = 1;
                if (U.b(b, bVar, c0336a, this) == objF) {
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

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public final /* synthetic */ q C;
        public final /* synthetic */ Function0<Unit> D;

        /* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<l, Integer, Unit> {
            public final /* synthetic */ q C;
            public final /* synthetic */ Function0<Unit> D;

            public a(q qVar, Function0<Unit> function0) {
                this.C = qVar;
                this.D = function0;
            }

            public static final Unit d(final q qVar, final Function0 function0) {
                k.a.b(400L, new Function0() { // from class: X80.o1
                    public final Object invoke() {
                        return g.b.a.i(qVar, function0);
                    }
                });
                return Unit.a;
            }

            public static final Unit i(q qVar, Function0 function0) {
                if (qVar != null) {
                    qVar.b();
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
                    o.U(1180663505, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableConditionScreen.<anonymous>.<anonymous> (PayAccountSwitchingUnavailableConditionScreen.kt:68)");
                }
                lVar.s(-1304996176);
                boolean zP = lVar.P(this.C) | lVar.r(this.D);
                final q qVar = this.C;
                final Function0<Unit> function0 = this.D;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: X80.n1
                        public final Object invoke() {
                            return g.b.a.d(qVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                F.a((Function0) objN, (androidx.compose.ui.d) null, false, (D) null, (n) null, com.kakaopay.account.sameci.switching.presentation.b.a.b(), lVar, 196608, 30);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                c((l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        public b(q qVar, Function0<Unit> function0) {
            this.C = qVar;
            this.D = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-749758868, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableConditionScreen.<anonymous> (PayAccountSwitchingUnavailableConditionScreen.kt:64)");
            }
            com.kakaopay.account.sameci.switching.presentation.b bVar = com.kakaopay.account.sameci.switching.presentation.b.a;
            fg0.i.f(bVar.a(), (androidx.compose.ui.d) null, j1.c.e(1180663505, true, new a(this.C, this.D), lVar, 54), bVar.c(), bVar.d(), 0.0f, (G0) null, (fg0.b) null, (V) null, lVar, 28038, 482);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ UnavailableConditionUiState C;
        public final /* synthetic */ q D;
        public final /* synthetic */ Function0<Unit> E;
        public final /* synthetic */ Function0<Unit> F;

        /* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function0<Unit> {
            public final /* synthetic */ q C;

            public a(q qVar) {
                this.C = qVar;
            }

            public final void a() {
                q qVar = this.C;
                if (qVar != null) {
                    qVar.a();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                a();
                return Unit.a;
            }
        }

        /* JADX INFO: compiled from: PayAccountSwitchingUnavailableConditionScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
            public final /* synthetic */ q C;
            public final /* synthetic */ Function0<Unit> D;
            public final /* synthetic */ UnavailableConditionUiState E;
            public final /* synthetic */ Function0<Unit> F;

            public b(q qVar, Function0<Unit> function0, UnavailableConditionUiState unavailableConditionUiState, Function0<Unit> function02) {
                this.C = qVar;
                this.D = function0;
                this.E = unavailableConditionUiState;
                this.F = function02;
            }

            public static final Unit j(final q qVar, final Function0 function0) {
                k.a.b(400L, new Function0() { // from class: X80.t1
                    public final Object invoke() {
                        return g.c.b.k(qVar, function0);
                    }
                });
                return Unit.a;
            }

            public static final Unit k(q qVar, Function0 function0) {
                if (qVar != null) {
                    qVar.c();
                }
                function0.invoke();
                return Unit.a;
            }

            public static final Unit l(final q qVar, final Function0 function0) {
                k.a.b(400L, new Function0() { // from class: X80.s1
                    public final Object invoke() {
                        return g.c.b.m(qVar, function0);
                    }
                });
                return Unit.a;
            }

            public static final Unit m(q qVar, Function0 function0) {
                if (qVar != null) {
                    qVar.e();
                }
                function0.invoke();
                return Unit.a;
            }

            public final void i(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
                Intrinsics.j(lVar, "$this$FitFloatingButton");
                if ((i & 17) == 16 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1714800336, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableConditionScreen.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingUnavailableConditionScreen.kt:131)");
                }
                c.b bVarG = o1.c.a.g();
                final q qVar = this.C;
                final Function0<Unit> function0 = this.D;
                UnavailableConditionUiState unavailableConditionUiState = this.E;
                final Function0<Unit> function02 = this.F;
                d.a aVar = androidx.compose.ui.d.z0;
                I iA = androidx.compose.foundation.layout.q.a(androidx.compose.foundation.layout.f.a.h(), bVarG, lVar2, 48);
                int iA2 = j.a(lVar2, 0);
                x xVarF = lVar2.f();
                androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar2, aVar);
                g.a aVar2 = M1.g.c0;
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
                t tVar = t.a;
                androidx.compose.ui.d dVarH = y0.h(aVar, 0.0f, 1, (Object) null);
                String strA = R1.i.a(C0761g.H, lVar2, 0);
                q.c cVar = q.c.a;
                m.b bVar = m.b.a;
                lVar2.s(-1522769361);
                boolean zP = lVar2.P(qVar) | lVar2.r(function0);
                Object objN = lVar2.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: X80.q1
                        public final Object invoke() {
                            return g.c.b.j(qVar, function0);
                        }
                    };
                    lVar2.H(objN);
                }
                lVar2.p();
                jg0.k.u(strA, (Function0) objN, dVarH, (String) null, false, 0, 0, false, 0, (n) null, (z0.I) null, false, cVar, bVar, false, (V) null, lVar2, 384, 3456, 53240);
                lVar2.s(-1522754005);
                if (unavailableConditionUiState.getAvailableDuplicatedAccount()) {
                    A0.a(y0.i(aVar, j2.h.g(16)), lVar2, 6);
                    String strA2 = R1.i.a(C0761g.G, lVar2, 0);
                    vg0.k kVar = vg0.k.a;
                    int i2 = vg0.k.b;
                    V vE = V.e(kVar.c(lVar2, i2).d(), kVar.a(lVar2, i2).x(), 0L, Bg0.b.a.b(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, Bg0.c.a.d(), (g2.q) null, (V1.B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null);
                    lVar2.s(-1522734834);
                    boolean zP2 = lVar2.P(qVar) | lVar2.r(function02);
                    Object objN2 = lVar2.N();
                    if (zP2 || objN2 == l.a.a()) {
                        objN2 = new Function0() { // from class: X80.r1
                            public final Object invoke() {
                                return g.c.b.l(qVar, function02);
                            }
                        };
                        lVar2.H(objN2);
                    }
                    lVar2.p();
                    lg0.e.f(strA2, (Function0) objN2, (androidx.compose.ui.d) null, (lg0.g) null, vE, (String) null, false, false, (Function2) null, (Function2) null, 0L, lVar2, 0, 0, 2028);
                }
                lVar2.p();
                lVar2.i();
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                i((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.g$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        public static final class C0337c extends Lambda implements Function1 {
            public static final C0337c C = new C0337c();

            public C0337c() {
                super(1);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final Void m56invoke(UnavailableConditionUiState.UnavailableServiceUiState unavailableServiceUiState) {
                return null;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m56invoke((UnavailableConditionUiState.UnavailableServiceUiState) obj);
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "", "index", "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        public static final class d extends Lambda implements Function1<Integer, Object> {
            public final /* synthetic */ Function1 C;
            public final /* synthetic */ List D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Function1 function1, List list) {
                super(1);
                this.C = function1;
                this.D = list;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke(((Number) obj).intValue());
            }

            public final Object invoke(int i) {
                return this.C.invoke(this.D.get(i));
            }
        }

        /* JADX INFO: compiled from: LazyDsl.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "LG0/c;", "", "it", "", "invoke", "(LG0/c;ILandroidx/compose/runtime/l;I)V", "<anonymous>"}, k = 3, mv = {2, 1, 0})
        @SourceDebugExtension
        public static final class e extends Lambda implements Function4<G0.c, Integer, l, Integer, Unit> {
            public final /* synthetic */ List C;
            public final /* synthetic */ Y80.q D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(List list, Y80.q qVar) {
                super(4);
                this.C = list;
                this.D = qVar;
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                invoke((G0.c) obj, ((Number) obj2).intValue(), (l) obj3, ((Number) obj4).intValue());
                return Unit.a;
            }

            public final void invoke(G0.c cVar, int i, l lVar, int i2) {
                int i3;
                if ((i2 & 6) == 0) {
                    i3 = (lVar.r(cVar) ? 4 : 2) | i2;
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= lVar.w(i) ? 32 : 16;
                }
                if ((i3 & 147) == 146 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-632812321, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                UnavailableConditionUiState.UnavailableServiceUiState unavailableServiceUiState = (UnavailableConditionUiState.UnavailableServiceUiState) this.C.get(i);
                lVar.s(-927990108);
                androidx.compose.ui.d dVarK = i0.k(y0.h(androidx.compose.ui.d.z0, 0.0f, 1, (Object) null), 0.0f, j2.h.g(6), 1, (Object) null);
                lVar.s(-168476544);
                boolean zP = lVar.P(this.D);
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new a(this.D);
                    lVar.H(objN);
                }
                lVar.p();
                g.j(dVarK, (Function0) objN, unavailableServiceUiState, lVar, 6, 0);
                lVar.p();
                if (o.L()) {
                    o.T();
                }
            }
        }

        public c(UnavailableConditionUiState unavailableConditionUiState, Y80.q qVar, Function0<Unit> function0, Function0<Unit> function02) {
            this.C = unavailableConditionUiState;
            this.D = qVar;
            this.E = function0;
            this.F = function02;
        }

        public static final Unit c(UnavailableConditionUiState unavailableConditionUiState, Y80.q qVar, G0.x xVar) {
            Intrinsics.j(xVar, "$this$LazyColumn");
            G0.x.h(xVar, "Header", (Object) null, com.kakaopay.account.sameci.switching.presentation.b.a.e(), 2, (Object) null);
            ly0.c<UnavailableConditionUiState.UnavailableServiceUiState> cVarB = unavailableConditionUiState.b();
            xVar.e(cVarB.size(), (Function1) null, new d(C0337c.C, cVarB), j1.c.c(-632812321, true, new e(cVarB, qVar)));
            return Unit.a;
        }

        public final void b(k0 k0Var, l lVar, int i) {
            int i2;
            Intrinsics.j(k0Var, "innerPadding");
            if ((i & 6) == 0) {
                i2 = i | (lVar.r(k0Var) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1684194615, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableConditionScreen.<anonymous> (PayAccountSwitchingUnavailableConditionScreen.kt:86)");
            }
            d.a aVar = androidx.compose.ui.d.z0;
            androidx.compose.ui.d dVarH = i0.h(y0.f(aVar, 0.0f, 1, (Object) null), k0Var);
            final UnavailableConditionUiState unavailableConditionUiState = this.C;
            final Y80.q qVar = this.D;
            Function0<Unit> function0 = this.E;
            Function0<Unit> function02 = this.F;
            c.a aVar2 = o1.c.a;
            I iH = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
            int iA = j.a(lVar, 0);
            x xVarF = lVar.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar, dVarH);
            g.a aVar3 = M1.g.c0;
            Function0 function0A = aVar3.a();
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
            z1.c(lVarA, iH, aVar3.c());
            z1.c(lVarA, xVarF, aVar3.e());
            Function2 function2B = aVar3.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                lVarA.H(Integer.valueOf(iA));
                lVarA.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA, dVarE, aVar3.d());
            androidx.compose.foundation.layout.m mVar = androidx.compose.foundation.layout.m.a;
            float f = 24;
            k0 k0VarE = i0.e(j2.h.g(f), 0.0f, j2.h.g(f), j2.h.g(120), 2, (Object) null);
            lVar.s(-1304966179);
            boolean zR = lVar.r(unavailableConditionUiState) | lVar.P(qVar);
            Object objN = lVar.N();
            if (zR || objN == l.a.a()) {
                objN = new Function1() { // from class: X80.p1
                    public final Object invoke(Object obj) {
                        return g.c.c(unavailableConditionUiState, qVar, (G0.x) obj);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            G0.b.a((androidx.compose.ui.d) null, (G0.A) null, k0VarE, false, (f.m) null, (c.b) null, (D0.o) null, false, (Function1) objN, lVar, 384, 251);
            kg0.d.c(mVar.i(aVar, aVar2.b()), (kg0.f) null, false, 0L, (kg0.a) null, (k0) null, j1.c.e(-1714800336, true, new b(qVar, function0, unavailableConditionUiState, function02), lVar, 54), lVar, 1572864, 62);
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((k0) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(final com.kakaopay.account.sameci.switching.presentation.UnavailableConditionUiState r21, Y80.q r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.l r25, final int r26, final int r27) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.g.f(com.kakaopay.account.sameci.switching.presentation.i, Y80.q, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit g() {
        return Unit.a;
    }

    public static final Unit h() {
        return Unit.a;
    }

    public static final Unit i(UnavailableConditionUiState unavailableConditionUiState, Y80.q qVar, Function0 function0, Function0 function02, int i, int i2, l lVar, int i3) {
        f(unavailableConditionUiState, qVar, function0, function02, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(androidx.compose.ui.d r104, kotlin.jvm.functions.Function0<kotlin.Unit> r105, final com.kakaopay.account.sameci.switching.presentation.UnavailableConditionUiState.UnavailableServiceUiState r106, androidx.compose.runtime.l r107, final int r108, final int r109) {
        /*
            Method dump skipped, instruction units count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.g.j(androidx.compose.ui.d, kotlin.jvm.functions.Function0, com.kakaopay.account.sameci.switching.presentation.i$a, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit k(androidx.compose.ui.d dVar, Function0 function0, UnavailableConditionUiState.UnavailableServiceUiState unavailableServiceUiState, int i, int i2, l lVar, int i3) {
        j(dVar, function0, unavailableServiceUiState, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final Unit l() {
        return Unit.a;
    }
}
