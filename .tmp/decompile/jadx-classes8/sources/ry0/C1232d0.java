package ry0;

import F0.n;
import Gl0.k;
import K1.I;
import K1.v;
import M1.g;
import N1.X;
import V1.V;
import Y80.g;
import a1.D;
import a1.F;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import fg0.i;
import j2.h;
import j2.r;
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
import qg0.e;
import rx0.a;
import ry0.C0761g;
import ry0.C1232d0;
import v1.v0;

/* JADX INFO: renamed from: X80.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a;\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a#\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0003¢\u0006\u0004\b\f\u0010\r\u001a)\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0017²\u0006\u000e\u0010\u0014\u001a\u00020\n8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0016\u001a\u00020\u00158\n@\nX\u008a\u008e\u0002"}, d2 = {"LY80/g;", "tiaraTracker", "Lkotlin/Function0;", "", "onConfirm", "onClose", "j", "(LY80/g;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Landroidx/compose/ui/d;", "modifier", "Lj2/h;", "bottomPadding", "h", "(Landroidx/compose/ui/d;FLandroidx/compose/runtime/l;II)V", "", "text", "Lv1/I;", "textColor", "f", "(Landroidx/compose/ui/d;Ljava/lang/String;JLandroidx/compose/runtime/l;II)V", "bottomButtonHeight", "", "checked", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1232d0 {

    /* JADX INFO: renamed from: X80.d0$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingGuideScreenKt$PayAccountSwitchingGuideScreen$3$1", f = "PayAccountSwitchingGuideScreen.kt", l = {71}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ B D;
        public final /* synthetic */ g E;

        /* JADX INFO: renamed from: X80.d0$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingGuideScreenKt$PayAccountSwitchingGuideScreen$3$1$1", f = "PayAccountSwitchingGuideScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0191a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ g D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0191a(g gVar, Continuation<? super C0191a> continuation) {
                super(2, continuation);
                this.D = gVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0191a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                g gVar = this.D;
                if (gVar != null) {
                    gVar.a();
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(B b, g gVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = b;
            this.E = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = this.D;
                s.b bVar = s.b.RESUMED;
                C0191a c0191a = new C0191a(this.E, null);
                this.C = 1;
                if (U.b(b, bVar, c0191a, this) == objF) {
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

    /* JADX INFO: renamed from: X80.d0$b */
    /* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public final /* synthetic */ g C;
        public final /* synthetic */ Function0<Unit> D;

        /* JADX INFO: renamed from: X80.d0$b$a */
        /* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<l, Integer, Unit> {
            public final /* synthetic */ g C;
            public final /* synthetic */ Function0<Unit> D;

            public a(g gVar, Function0<Unit> function0) {
                this.C = gVar;
                this.D = function0;
            }

            public static final Unit d(final g gVar, final Function0 function0) {
                k.a.b(400L, new Function0() { // from class: X80.f0
                    public final Object invoke() {
                        return C1232d0.b.a.i(gVar, function0);
                    }
                });
                return Unit.a;
            }

            public static final Unit i(g gVar, Function0 function0) {
                if (gVar != null) {
                    gVar.c();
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
                    o.U(888630107, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingGuideScreen.<anonymous>.<anonymous> (PayAccountSwitchingGuideScreen.kt:82)");
                }
                lVar.s(-1333010930);
                boolean zP = lVar.P(this.C) | lVar.r(this.D);
                final g gVar = this.C;
                final Function0<Unit> function0 = this.D;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: X80.e0
                        public final Object invoke() {
                            return C1232d0.b.a.d(gVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                F.a((Function0) objN, (d) null, false, (D) null, (n) null, C1225b.a.b(), lVar, 196608, 30);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                c((l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        public b(g gVar, Function0<Unit> function0) {
            this.C = gVar;
            this.D = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(2045893366, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingGuideScreen.<anonymous> (PayAccountSwitchingGuideScreen.kt:77)");
            }
            C1225b c1225b = C1225b.a;
            i.f(c1225b.a(), (d) null, j1.c.e(888630107, true, new a(this.C, this.D), lVar, 54), c1225b.c(), c1225b.d(), 0.0f, (G0) null, (fg0.b) null, (V) null, lVar, 28038, 482);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: X80.d0$c */
    /* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ g C;
        public final /* synthetic */ Function0<Unit> D;

        /* JADX INFO: renamed from: X80.d0$c$a */
        /* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
            public final /* synthetic */ g C;
            public final /* synthetic */ Function0<Unit> D;

            /* JADX INFO: renamed from: X80.d0$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PayAccountSwitchingGuideScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0192a implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
                public final /* synthetic */ g C;
                public final /* synthetic */ p0<Boolean> D;

                public C0192a(g gVar, p0<Boolean> p0Var) {
                    this.C = gVar;
                    this.D = p0Var;
                }

                public static final Unit d(final g gVar, final p0 p0Var, final boolean z) {
                    k.a.b(300L, new Function0() { // from class: X80.n0
                        public final Object invoke() {
                            return C1232d0.c.a.C0192a.i(gVar, z, p0Var);
                        }
                    });
                    return Unit.a;
                }

                public static final Unit i(g gVar, boolean z, p0 p0Var) {
                    if (gVar != null) {
                        gVar.d(z);
                    }
                    a.t(p0Var, z);
                    return Unit.a;
                }

                public final void c(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
                    Intrinsics.j(lVar, "$this$FitRow");
                    if ((i & 17) == 16 && lVar2.c()) {
                        lVar2.m();
                        return;
                    }
                    if (o.L()) {
                        o.U(1092243596, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingGuideScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingGuideScreen.kt:142)");
                    }
                    boolean zS = a.s(this.D);
                    mg0.d dVar = mg0.d.Small;
                    mg0.b bVar = mg0.b.Yellow;
                    lVar2.s(2133628955);
                    boolean zP = lVar2.P(this.C) | lVar2.r(this.D);
                    final g gVar = this.C;
                    final p0<Boolean> p0Var = this.D;
                    Object objN = lVar2.N();
                    if (zP || objN == l.a.a()) {
                        objN = new Function1() { // from class: X80.m0
                            public final Object invoke(Object obj) {
                                return C1232d0.c.a.C0192a.d(gVar, p0Var, ((Boolean) obj).booleanValue());
                            }
                        };
                        lVar2.H(objN);
                    }
                    lVar2.p();
                    mg0.i.n(zS, (Function1) objN, (d) null, false, false, dVar, bVar, (String) null, (n) null, lVar2, 1769472, 412);
                    if (o.L()) {
                        o.T();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    c((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
                    return Unit.a;
                }
            }

            public a(g gVar, Function0<Unit> function0) {
                this.C = gVar;
                this.D = function0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final p0 m() {
                return j1.j(Boolean.FALSE, (i1) null, 2, (Object) null);
            }

            public static final Unit o(final g gVar, final p0 p0Var) {
                k.a.b(300L, new Function0() { // from class: X80.l0
                    public final Object invoke() {
                        return C1232d0.c.a.p(gVar, p0Var);
                    }
                });
                return Unit.a;
            }

            public static final Unit p(g gVar, p0 p0Var) {
                if (gVar != null) {
                    gVar.d(!s(p0Var));
                }
                t(p0Var, !s(p0Var));
                return Unit.a;
            }

            public static final Unit q(final g gVar, final Function0 function0) {
                k.c(k.a, 0L, new Function0() { // from class: X80.k0
                    public final Object invoke() {
                        return C1232d0.c.a.r(gVar, function0);
                    }
                }, 1, (Object) null);
                return Unit.a;
            }

            public static final Unit r(g gVar, Function0 function0) {
                if (gVar != null) {
                    gVar.b();
                }
                function0.invoke();
                return Unit.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final boolean s(p0<Boolean> p0Var) {
                return ((Boolean) p0Var.getValue()).booleanValue();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void t(p0<Boolean> p0Var, boolean z) {
                p0Var.setValue(Boolean.valueOf(z));
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                l((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }

            public final void l(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
                Intrinsics.j(lVar, "$this$FitFloatingButton");
                if ((i & 17) == 16 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(820288954, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingGuideScreen.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingGuideScreen.kt:125)");
                }
                Object[] objArr = new Object[0];
                lVar2.s(719688104);
                Object objN = lVar2.N();
                l.a aVar = l.a;
                if (objN == aVar.a()) {
                    objN = new Function0() { // from class: X80.h0
                        public final Object invoke() {
                            return C1232d0.c.a.m();
                        }
                    };
                    lVar2.H(objN);
                }
                lVar2.p();
                final p0 p0Var = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN, lVar2, 3072, 6);
                d.a aVar2 = d.z0;
                float f = 8;
                d dVarM = i0.m(aVar2, 0.0f, h.g(f), 0.0f, 0.0f, 13, (Object) null);
                c.b bVarG = o1.c.a.g();
                final g gVar = this.C;
                final Function0<Unit> function0 = this.D;
                I iA = q.a(f.a.h(), bVarG, lVar2, 48);
                int iA2 = j.a(lVar2, 0);
                x xVarF = lVar2.f();
                d dVarE = androidx.compose.ui.c.e(lVar2, dVarM);
                g.a aVar3 = M1.g.c0;
                Function0 function0A = aVar3.a();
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
                z1.c(lVarA, iA, aVar3.c());
                z1.c(lVarA, xVarF, aVar3.e());
                Function2 function2B = aVar3.b();
                if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA2))) {
                    lVarA.H(Integer.valueOf(iA2));
                    lVarA.d(Integer.valueOf(iA2), function2B);
                }
                z1.c(lVarA, dVarE, aVar3.d());
                t tVar = t.a;
                k0 k0VarB = i0.b(h.g(f), h.g(f));
                lVar2.s(-925651712);
                boolean zP = lVar2.P(gVar) | lVar2.r(p0Var);
                Object objN2 = lVar2.N();
                if (zP || objN2 == aVar.a()) {
                    objN2 = new Function0() { // from class: X80.i0
                        public final Object invoke() {
                            return C1232d0.c.a.o(gVar, p0Var);
                        }
                    };
                    lVar2.H(objN2);
                }
                lVar2.p();
                e.c((d) null, (Function0) objN2, false, (T1.i) null, false, k0VarB, (n) null, (z0.I) null, (c.c) null, (c.c) null, (c.c) null, (v0) null, j1.c.e(1092243596, true, new C0192a(gVar, p0Var), lVar2, 54), (Function3) null, C1225b.a.e(), lVar2, 196608, 24960, 12253);
                A0.a(y0.i(aVar2, h.g(f)), lVar2, 6);
                d dVarH = y0.h(aVar2, 0.0f, 1, (Object) null);
                String strA = R1.i.a(C0761g.m, lVar2, 0);
                boolean zS = s(p0Var);
                q.c cVar = q.c.a;
                m.b bVar = m.b.a;
                lVar2.s(-925593521);
                boolean zP2 = lVar2.P(gVar) | lVar2.r(function0);
                Object objN3 = lVar2.N();
                if (zP2 || objN3 == aVar.a()) {
                    objN3 = new Function0() { // from class: X80.j0
                        public final Object invoke() {
                            return C1232d0.c.a.q(gVar, function0);
                        }
                    };
                    lVar2.H(objN3);
                }
                lVar2.p();
                jg0.k.u(strA, (Function0) objN3, dVarH, (String) null, zS, 0, 0, false, 0, (n) null, (z0.I) null, false, cVar, bVar, false, (V) null, lVar2, 384, 3456, 53224);
                lVar2.i();
                if (o.L()) {
                    o.T();
                }
            }
        }

        public c(Y80.g gVar, Function0<Unit> function0) {
            this.C = gVar;
            this.D = function0;
        }

        private static final float c(p0<h> p0Var) {
            return ((h) p0Var.getValue()).l();
        }

        private static final void d(p0<h> p0Var, float f) {
            p0Var.setValue(h.d(f));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(j2.d dVar, p0 p0Var, v vVar) {
            Intrinsics.j(vVar, "coordinates");
            d(p0Var, dVar.x(r.f(vVar.a())));
            return Unit.a;
        }

        public final void b(k0 k0Var, l lVar, int i) {
            int i2;
            Intrinsics.j(k0Var, "paddingValues");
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
                o.U(-547298879, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingGuideScreen.<anonymous> (PayAccountSwitchingGuideScreen.kt:101)");
            }
            d.a aVar = d.z0;
            d dVarH = i0.h(y0.f(aVar, 0.0f, 1, (Object) null), k0Var);
            Y80.g gVar = this.C;
            Function0<Unit> function0 = this.D;
            c.a aVar2 = o1.c.a;
            I iH = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
            int iA = j.a(lVar, 0);
            x xVarF = lVar.f();
            d dVarE = androidx.compose.ui.c.e(lVar, dVarH);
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
            lVar.s(-1332985299);
            Object objN = lVar.N();
            l.a aVar4 = l.a;
            if (objN == aVar4.a()) {
                objN = j1.j(h.d(h.g(0)), (i1) null, 2, (Object) null);
                lVar.H(objN);
            }
            final p0 p0Var = (p0) objN;
            lVar.p();
            final j2.d dVar = (j2.d) lVar.F(X.e());
            C1232d0.h(i0.k(y0.f(androidx.compose.foundation.e.f(aVar, androidx.compose.foundation.e.c(0, lVar, 0, 1), false, (D0.o) null, false, 14, (Object) null), 0.0f, 1, (Object) null), h.g(24), 0.0f, 2, (Object) null), c(p0Var), lVar, 0, 0);
            d dVarI = mVar.i(aVar, aVar2.b());
            lVar.s(-1332968670);
            boolean zR = lVar.r(dVar);
            Object objN2 = lVar.N();
            if (zR || objN2 == aVar4.a()) {
                objN2 = new Function1() { // from class: X80.g0
                    public final Object invoke(Object obj) {
                        return C1232d0.c.i(dVar, p0Var, (v) obj);
                    }
                };
                lVar.H(objN2);
            }
            lVar.p();
            kg0.d.c(androidx.compose.ui.layout.c.a(dVarI, (Function1) objN2), (kg0.f) null, false, 0L, (kg0.a) null, (k0) null, j1.c.e(820288954, true, new a(gVar, function0), lVar, 54), lVar, 1572864, 62);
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void f(androidx.compose.ui.d r43, final java.lang.String r44, final long r45, androidx.compose.runtime.l r47, final int r48, final int r49) {
        /*
            Method dump skipped, instruction units count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1232d0.f(androidx.compose.ui.d, java.lang.String, long, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit g(d dVar, String str, long j, int i, int i2, l lVar, int i3) {
        f(dVar, str, j, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0420  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x042c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x045d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x05d9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0606  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x070d  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void h(androidx.compose.ui.d r73, float r74, androidx.compose.runtime.l r75, final int r76, final int r77) {
        /*
            Method dump skipped, instruction units count: 1816
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1232d0.h(androidx.compose.ui.d, float, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit i(d dVar, float f, int i, int i2, l lVar, int i3) {
        h(dVar, f, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void j(Y80.g r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.l r23, final int r24, final int r25) {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1232d0.j(Y80.g, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit k() {
        return Unit.a;
    }

    public static final Unit l() {
        return Unit.a;
    }

    public static final Unit m(Y80.g gVar, Function0 function0, Function0 function02, int i, int i2, l lVar, int i3) {
        j(gVar, function0, function02, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }
}
