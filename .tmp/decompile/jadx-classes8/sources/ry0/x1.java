package ry0;

import F0.n;
import Gl0.k;
import K1.I;
import M1.g;
import V1.B;
import V1.V;
import V1.d;
import a1.D;
import a1.E0;
import a1.F;
import a2.A;
import a2.E;
import a2.p;
import a2.z;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.j;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.m;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.v0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import c2.e;
import fg0.i;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import o1.c;
import rx0.a;
import ry0.C0761g;
import ry0.x1;
import v1.J;
import v1.t0;

/* JADX INFO: compiled from: PayAccountSwitchingUnavailableScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001aE\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/ui/d;", "modifier", "LY80/c;", "tiaraTracker", "Lkotlin/Function0;", "", "onClick", "onClose", "d", "(Landroidx/compose/ui/d;LY80/c;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class x1 {

    /* JADX INFO: renamed from: X80.x1$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PayAccountSwitchingUnavailableScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableScreenKt$PayAccountSwitchingUnavailableScreen$3$1", f = "PayAccountSwitchingUnavailableScreen.kt", l = {56}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ Y80.c E;

        /* JADX INFO: renamed from: X80.x1$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: PayAccountSwitchingUnavailableScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableScreenKt$PayAccountSwitchingUnavailableScreen$3$1$1", f = "PayAccountSwitchingUnavailableScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0193a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Y80.c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0193a(Y80.c cVar, Continuation<? super C0193a> continuation) {
                super(2, continuation);
                this.D = cVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0193a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Y80.c cVar = this.D;
                if (cVar != null) {
                    cVar.a();
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(s sVar, Y80.c cVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = cVar;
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
                C0193a c0193a = new C0193a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0193a, this) == objF) {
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

    /* JADX INFO: compiled from: PayAccountSwitchingUnavailableScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Y80.c C;
        public final /* synthetic */ Function0<Unit> D;

        /* JADX INFO: compiled from: PayAccountSwitchingUnavailableScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<v0, l, Integer, Unit> {
            public final /* synthetic */ Y80.c C;
            public final /* synthetic */ Function0<Unit> D;

            public a(Y80.c cVar, Function0<Unit> function0) {
                this.C = cVar;
                this.D = function0;
            }

            public static final Unit d(final Y80.c cVar, final Function0 function0) {
                k.a.b(400L, new Function0() { // from class: X80.z1
                    public final Object invoke() {
                        return x1.b.a.i(cVar, function0);
                    }
                });
                return Unit.a;
            }

            public static final Unit i(Y80.c cVar, Function0 function0) {
                if (cVar != null) {
                    cVar.b();
                }
                function0.invoke();
                return Unit.a;
            }

            public final void c(v0 v0Var, l lVar, int i) {
                Intrinsics.j(v0Var, "$this$FitTopAppBar");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(2008217843, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableScreen.<anonymous>.<anonymous> (PayAccountSwitchingUnavailableScreen.kt:67)");
                }
                lVar.s(-1890561183);
                boolean zP = lVar.P(this.C) | lVar.r(this.D);
                final Y80.c cVar = this.C;
                final Function0<Unit> function0 = this.D;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: X80.y1
                        public final Object invoke() {
                            return x1.b.a.d(cVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                F.a((Function0) objN, (d) null, false, (D) null, (n) null, C1242h.a.b(), lVar, 196608, 30);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                c((v0) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public b(Y80.c cVar, Function0<Unit> function0) {
            this.C = cVar;
            this.D = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(911355429, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableScreen.<anonymous> (PayAccountSwitchingUnavailableScreen.kt:63)");
            }
            C1242h c1242h = C1242h.a;
            i.f(c1242h.a(), (d) null, (Function2) null, j1.c.e(2008217843, true, new a(this.C, this.D), lVar, 54), c1242h.c(), 0.0f, (G0) null, (fg0.b) null, (V) null, lVar, 27654, 486);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingUnavailableScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ Y80.c C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ Function0<Unit> E;

        public c(Y80.c cVar, Function0<Unit> function0, Function0<Unit> function02) {
            this.C = cVar;
            this.D = function0;
            this.E = function02;
        }

        public static final Unit j(final Y80.c cVar, final Function0 function0) {
            k.a.b(400L, new Function0() { // from class: X80.C1
                public final Object invoke() {
                    return x1.c.k(cVar, function0);
                }
            });
            return Unit.a;
        }

        public static final Unit k(Y80.c cVar, Function0 function0) {
            if (cVar != null) {
                cVar.c();
            }
            function0.invoke();
            return Unit.a;
        }

        public static final Unit l(final Y80.c cVar, final Function0 function0) {
            k.a.b(400L, new Function0() { // from class: X80.D1
                public final Object invoke() {
                    return x1.c.m(cVar, function0);
                }
            });
            return Unit.a;
        }

        public static final Unit m(Y80.c cVar, Function0 function0) {
            if (cVar != null) {
                cVar.d();
            }
            function0.invoke();
            return Unit.a;
        }

        public final void i(k0 k0Var, l lVar, int i) {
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
                o.U(-764987344, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingUnavailableScreen.<anonymous> (PayAccountSwitchingUnavailableScreen.kt:86)");
            }
            d.a aVar = d.z0;
            d dVarH = i0.h(y0.f(aVar, 0.0f, 1, (Object) null), k0Var);
            final Y80.c cVar = this.C;
            final Function0<Unit> function0 = this.D;
            final Function0<Unit> function02 = this.E;
            c.a aVar2 = o1.c.a;
            I iH = j.h(aVar2.o(), false);
            int iA = androidx.compose.runtime.j.a(lVar, 0);
            x xVarF = lVar.f();
            d dVarE = androidx.compose.ui.c.e(lVar, dVarH);
            g.a aVar3 = g.c0;
            Function0 function0A = aVar3.a();
            if (lVar.B() == null) {
                androidx.compose.runtime.j.c();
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
            m mVar = m.a;
            d dVarM = i0.m(y0.f(aVar, 0.0f, 1, (Object) null), 0.0f, 0.0f, 0.0f, h.g(200), 7, (Object) null);
            c.b bVarG = aVar2.g();
            f fVar = f.a;
            I iA2 = q.a(fVar.h(), bVarG, lVar, 48);
            int iA3 = androidx.compose.runtime.j.a(lVar, 0);
            x xVarF2 = lVar.f();
            d dVarE2 = androidx.compose.ui.c.e(lVar, dVarM);
            Function0 function0A2 = aVar3.a();
            if (lVar.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVar.k();
            if (lVar.z()) {
                lVar.T(function0A2);
            } else {
                lVar.g();
            }
            l lVarA2 = z1.a(lVar);
            z1.c(lVarA2, iA2, aVar3.c());
            z1.c(lVarA2, xVarF2, aVar3.e());
            Function2 function2B2 = aVar3.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA3))) {
                lVarA2.H(Integer.valueOf(iA3));
                lVarA2.d(Integer.valueOf(iA3), function2B2);
            }
            z1.c(lVarA2, dVarE2, aVar3.d());
            t tVar = t.a;
            A0.a(y0.i(aVar, h.g(56)), lVar, 6);
            String strA = R1.i.a(C0761g.H0, lVar, 0);
            vg0.k kVar = vg0.k.a;
            int i3 = vg0.k.b;
            V vJ = kVar.c(lVar, i3).j();
            long jO1 = kVar.a(lVar, i3).o1();
            E e = E.D.e();
            j.a aVar4 = g2.j.b;
            E0.b(strA, (d) null, jO1, 0L, (z) null, e, (p) null, 0L, (g2.k) null, g2.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Function1) null, vJ, lVar, 196608, 0, 64986);
            A0.a(y0.i(aVar, h.g(6)), lVar, 6);
            lVar.s(769356653);
            d.a aVar5 = new d.a(0, 1, (DefaultConstructorMarker) null);
            lVar.s(769357270);
            int iQ = aVar5.q(new V1.D(kVar.a(lVar, i3).x(), 0L, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (g2.k) null, (t0) null, (V1.A) null, (x1.g) null, 65534, (DefaultConstructorMarker) null));
            try {
                aVar5.j(R1.i.a(C0761g.K, lVar, 0) + " ");
                Unit unit = Unit.a;
                aVar5.m(iQ);
                lVar.p();
                lVar.s(769365062);
                iQ = aVar5.q(new V1.D(kVar.a(lVar, i3).w(), 0L, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (g2.k) null, (t0) null, (V1.A) null, (x1.g) null, 65534, (DefaultConstructorMarker) null));
                try {
                    aVar5.j(R1.i.a(C0761g.L, lVar, 0));
                    aVar5.m(iQ);
                    lVar.p();
                    lVar.s(769372374);
                    iQ = aVar5.q(new V1.D(kVar.a(lVar, i3).x(), 0L, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (g2.k) null, (t0) null, (V1.A) null, (x1.g) null, 65534, (DefaultConstructorMarker) null));
                    try {
                        aVar5.j(R1.i.a(C0761g.M, lVar, 0) + " ");
                        aVar5.m(iQ);
                        lVar.p();
                        lVar.s(769380166);
                        iQ = aVar5.q(new V1.D(kVar.a(lVar, i3).w(), 0L, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (g2.k) null, (t0) null, (V1.A) null, (x1.g) null, 65534, (DefaultConstructorMarker) null));
                        try {
                            aVar5.j(R1.i.a(C0761g.N, lVar, 0));
                            aVar5.m(iQ);
                            lVar.p();
                            lVar.s(769387472);
                            iQ = aVar5.q(new V1.D(kVar.a(lVar, i3).x(), 0L, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (g2.k) null, (t0) null, (V1.A) null, (x1.g) null, 65534, (DefaultConstructorMarker) null));
                            try {
                                aVar5.j(R1.i.a(C0761g.O, lVar, 0));
                                aVar5.m(iQ);
                                lVar.p();
                                V1.d dVarR = aVar5.r();
                                lVar.p();
                                E0.c(dVarR, (androidx.compose.ui.d) null, kVar.a(lVar, i3).x(), 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, g2.j.h(aVar4.a()), 0L, 0, false, 0, 0, (Map) null, (Function1) null, kVar.c(lVar, i3).d(), lVar, 0, 0, 130554);
                                A0.a(y0.i(aVar, h.g(38)), lVar, 6);
                                coil.compose.c.a("https://t1.kakaocdn.net/pay_resource_center/kp_service_graphic_chat-round_3D.png", (String) null, y0.s(aVar, h.g(160)), (Function1) null, (Function1) null, (o1.c) null, (K1.k) null, 0.0f, (J) null, 0, lVar, 438, 1016);
                                lVar.i();
                                float f = 16;
                                androidx.compose.ui.d dVarM2 = i0.m(i0.k(y0.h(mVar.i(aVar, aVar2.b()), 0.0f, 1, (Object) null), h.g(24), 0.0f, 2, (Object) null), 0.0f, 0.0f, 0.0f, h.g(f), 7, (Object) null);
                                I iA4 = q.a(fVar.h(), aVar2.g(), lVar, 48);
                                int iA5 = androidx.compose.runtime.j.a(lVar, 0);
                                x xVarF3 = lVar.f();
                                androidx.compose.ui.d dVarE3 = androidx.compose.ui.c.e(lVar, dVarM2);
                                Function0 function0A3 = aVar3.a();
                                if (lVar.B() == null) {
                                    androidx.compose.runtime.j.c();
                                }
                                lVar.k();
                                if (lVar.z()) {
                                    lVar.T(function0A3);
                                } else {
                                    lVar.g();
                                }
                                l lVarA3 = z1.a(lVar);
                                z1.c(lVarA3, iA4, aVar3.c());
                                z1.c(lVarA3, xVarF3, aVar3.e());
                                Function2 function2B3 = aVar3.b();
                                if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA5))) {
                                    lVarA3.H(Integer.valueOf(iA5));
                                    lVarA3.d(Integer.valueOf(iA5), function2B3);
                                }
                                z1.c(lVarA3, dVarE3, aVar3.d());
                                androidx.compose.ui.d dVarH2 = y0.h(aVar, 0.0f, 1, (Object) null);
                                String strA2 = R1.i.a(C0761g.F0, lVar, 0);
                                q.c cVar2 = q.c.a;
                                m.b bVar = m.b.a;
                                lVar.s(769435485);
                                boolean zP = lVar.P(cVar) | lVar.r(function0);
                                Object objN = lVar.N();
                                if (zP || objN == l.a.a()) {
                                    objN = new Function0() { // from class: X80.A1
                                        public final Object invoke() {
                                            return x1.c.l(cVar, function0);
                                        }
                                    };
                                    lVar.H(objN);
                                }
                                lVar.p();
                                jg0.k.u(strA2, (Function0) objN, dVarH2, (String) null, false, 0, 0, false, 0, (n) null, (z0.I) null, false, cVar2, bVar, false, (V) null, lVar, 384, 3456, 53240);
                                A0.a(y0.i(aVar, h.g(f)), lVar, 6);
                                String strA3 = R1.i.a(C0761g.G0, lVar, 0);
                                lg0.g gVar = lg0.g.Large;
                                V vE = V.e(kVar.c(lVar, i3).d(), kVar.a(lVar, i3).x(), 0L, Bg0.b.a.c(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, Bg0.c.a.d(), (g2.q) null, (B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null);
                                lVar.s(769465025);
                                boolean zP2 = lVar.P(cVar) | lVar.r(function02);
                                Object objN2 = lVar.N();
                                if (zP2 || objN2 == l.a.a()) {
                                    objN2 = new Function0() { // from class: X80.B1
                                        public final Object invoke() {
                                            return x1.c.j(cVar, function02);
                                        }
                                    };
                                    lVar.H(objN2);
                                }
                                lVar.p();
                                lg0.e.f(strA3, (Function0) objN2, (androidx.compose.ui.d) null, gVar, vE, (String) null, false, true, (Function2) null, (Function2) null, 0L, lVar, 12585984, 0, 1892);
                                lVar.i();
                                lVar.i();
                                if (o.L()) {
                                    o.T();
                                }
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            i((k0) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void d(androidx.compose.ui.d r21, Y80.c r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.l r25, final int r26, final int r27) {
        /*
            Method dump skipped, instruction units count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.x1.d(androidx.compose.ui.d, Y80.c, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit e() {
        return Unit.a;
    }

    public static final Unit f() {
        return Unit.a;
    }

    public static final Unit g(androidx.compose.ui.d dVar, Y80.c cVar, Function0 function0, Function0 function02, int i, int i2, l lVar, int i3) {
        d(dVar, cVar, function0, function02, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }
}
