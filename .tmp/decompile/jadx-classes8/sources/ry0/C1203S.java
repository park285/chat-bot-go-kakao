package ry0;

import Bg0.c;
import F0.n;
import Gl0.k;
import M1.g;
import R1.i;
import V1.B;
import V1.V;
import a1.D;
import a1.E0;
import a1.F;
import a2.A;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.l;
import androidx.compose.foundation.layout.t;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import c2.e;
import g2.h;
import g2.j;
import g2.s;
import iq.EnumC2825b;
import jg0.m;
import jg0.q;
import kotlin.Metadata;
import kotlin.Pair;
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
import ry0.C0761g;
import ry0.C1203S;
import ry0.C1578a;
import ug0.x;
import v1.t0;
import z0.I;
import z0.P;

/* JADX INFO: renamed from: X80.S, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001aC\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0019²\u0006\u000e\u0010\u0018\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, d2 = {"LX80/i;", "uiState", "LY80/e;", "tiaraTracker", "Lkotlin/Function0;", "", "onClick", "onClose", "k", "(LX80/i;LY80/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "", "count", "text", "r", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/l;I)V", "Landroidx/compose/ui/d;", "modifier", "displayId", "lastAccessAt", "Lkotlin/Function1;", "onCopy", "h", "(Landroidx/compose/ui/d;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;II)V", "", "tooltipShow", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1203S {

    /* JADX INFO: renamed from: X80.S$a */
    /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function3<l, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ Function1<String, Unit> C;
        public final /* synthetic */ String D;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super String, Unit> function1, String str) {
            this.C = function1;
            this.D = str;
        }

        public static final Unit d(final Function1 function1, final String str) {
            k.a.b(400L, new Function0() { // from class: X80.Q
                public final Object invoke() {
                    return C1203S.a.i(function1, str);
                }
            });
            return Unit.a;
        }

        public static final Unit i(Function1 function1, String str) {
            function1.invoke(str);
            return Unit.a;
        }

        public final void c(l lVar, androidx.compose.runtime.l lVar2, int i) {
            Intrinsics.j(lVar, "$this$FitRow2");
            if ((i & 17) == 16 && lVar2.c()) {
                lVar2.m();
                return;
            }
            if (o.L()) {
                o.U(269241053, i, -1, "com.kakaopay.account.sameci.switching.presentation.ExistProfile.<anonymous>.<anonymous> (PayAccountSwitchingExistAccountLoginGuideScreen.kt:288)");
            }
            String strA = i.a(C0761g.W, lVar2, 0);
            q.f fVar = q.f.a;
            m.e eVar = m.e.a;
            vg0.k kVar = vg0.k.a;
            int i2 = vg0.k.b;
            V vE = V.e(kVar.c(lVar2, i2).b(), kVar.a(lVar2, i2).o1(), 0L, Bg0.b.a.c(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, c.a.b(), (g2.q) null, (B) null, (h) null, 0, 0, (s) null, 16646138, (Object) null);
            lVar2.s(1696561917);
            boolean zR = lVar2.r(this.C) | lVar2.r(this.D);
            final Function1<String, Unit> function1 = this.C;
            final String str = this.D;
            Object objN = lVar2.N();
            if (zR || objN == androidx.compose.runtime.l.a.a()) {
                objN = new Function0() { // from class: X80.P
                    public final Object invoke() {
                        return C1203S.a.d(function1, str);
                    }
                };
                lVar2.H(objN);
            }
            lVar2.p();
            jg0.k.u(strA, (Function0) objN, (d) null, (String) null, false, 0, 0, false, 0, (n) null, (I) null, false, fVar, eVar, false, vE, lVar2, 0, 3456, 20476);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            c((l) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: X80.S$b */
    /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function3<androidx.compose.foundation.layout.s, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;

        public b(String str, String str2) {
            this.C = str;
            this.D = str2;
        }

        public final void a(androidx.compose.foundation.layout.s sVar, androidx.compose.runtime.l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitRow2");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(103482613, i, -1, "com.kakaopay.account.sameci.switching.presentation.ExistProfile.<anonymous>.<anonymous> (PayAccountSwitchingExistAccountLoginGuideScreen.kt:306)");
            }
            vg0.k kVar = vg0.k.a;
            int i2 = vg0.k.b;
            E0.b(this.C, (d) null, kVar.a(lVar, i2).o1(), 0L, (z) null, E.D.e(), (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVar, i2).d(), lVar, 196608, 0, 65498);
            E0.b(i.a(C0761g.X, lVar, 0) + " " + this.D, i0.m(d.z0, 0.0f, j2.h.g(4), 0.0f, 0.0f, 13, (Object) null), kVar.a(lVar, i2).x(), 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVar, i2).a(), lVar, 48, 0, 65528);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.s) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: X80.S$c, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreenKt$PayAccountSwitchingExistAccountLoginGuideScreen$3$1", f = "PayAccountSwitchingExistAccountLoginGuideScreen.kt", l = {68}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ androidx.lifecycle.B D;

        /* JADX INFO: renamed from: X80.S$c$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreenKt$PayAccountSwitchingExistAccountLoginGuideScreen$3$1$1", f = "PayAccountSwitchingExistAccountLoginGuideScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0184a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;

            public C0184a(Continuation<? super C0184a> continuation) {
                super(2, continuation);
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0184a(continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(androidx.lifecycle.B b, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = b;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                androidx.lifecycle.B b = this.D;
                s.b bVar = s.b.RESUMED;
                C0184a c0184a = new C0184a(null);
                this.C = 1;
                if (U.b(b, bVar, c0184a, this) == objF) {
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

    /* JADX INFO: renamed from: X80.S$d, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreenKt$PayAccountSwitchingExistAccountLoginGuideScreen$4$1", f = "PayAccountSwitchingExistAccountLoginGuideScreen.kt", l = {87}, m = "invokeSuspend")
    public static final class C1204d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ androidx.lifecycle.B D;
        public final /* synthetic */ Y80.e E;

        /* JADX INFO: renamed from: X80.S$d$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreenKt$PayAccountSwitchingExistAccountLoginGuideScreen$4$1$1", f = "PayAccountSwitchingExistAccountLoginGuideScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0185a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Y80.e D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0185a(Y80.e eVar, Continuation<? super C0185a> continuation) {
                super(2, continuation);
                this.D = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0185a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Y80.e eVar = this.D;
                if (eVar != null) {
                    eVar.a();
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1204d(androidx.lifecycle.B b, Y80.e eVar, Continuation<? super C1204d> continuation) {
            super(2, continuation);
            this.D = b;
            this.E = eVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1204d(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                androidx.lifecycle.B b = this.D;
                s.b bVar = s.b.RESUMED;
                C0185a c0185a = new C0185a(this.E, null);
                this.C = 1;
                if (U.b(b, bVar, c0185a, this) == objF) {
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

    /* JADX INFO: renamed from: X80.S$e, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreenKt$PayAccountSwitchingExistAccountLoginGuideScreen$5$1", f = "PayAccountSwitchingExistAccountLoginGuideScreen.kt", l = {94}, m = "invokeSuspend")
    public static final class C1205e extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ ug0.A D;
        public final /* synthetic */ p0<Boolean> E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1205e(ug0.A a, p0<Boolean> p0Var, Continuation<? super C1205e> continuation) {
            super(2, continuation);
            this.D = a;
            this.E = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1205e(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                if (C1203S.p(this.E)) {
                    ug0.A a = this.D;
                    this.C = 1;
                    if (z0.f.d(a, (P) null, this, 1, (Object) null) == objF) {
                        return objF;
                    }
                } else {
                    this.D.dismiss();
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

    /* JADX INFO: renamed from: X80.S$f */
    /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class f implements Function2<androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ Y80.e C;
        public final /* synthetic */ ug0.A D;
        public final /* synthetic */ Function0<Unit> E;

        /* JADX INFO: renamed from: X80.S$f$a */
        /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<androidx.compose.runtime.l, Integer, Unit> {
            public final /* synthetic */ Y80.e C;
            public final /* synthetic */ ug0.A D;
            public final /* synthetic */ Function0<Unit> E;

            public a(Y80.e eVar, ug0.A a, Function0<Unit> function0) {
                this.C = eVar;
                this.D = a;
                this.E = function0;
            }

            public static final Unit d(final Y80.e eVar, final ug0.A a, final Function0 function0) {
                k.a.b(400L, new Function0() { // from class: X80.U
                    public final Object invoke() {
                        return C1203S.f.a.i(eVar, a, function0);
                    }
                });
                return Unit.a;
            }

            public static final Unit i(Y80.e eVar, ug0.A a, Function0 function0) {
                if (eVar != null) {
                    eVar.c();
                }
                a.c();
                function0.invoke();
                return Unit.a;
            }

            public final void c(androidx.compose.runtime.l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(850257158, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreen.<anonymous>.<anonymous> (PayAccountSwitchingExistAccountLoginGuideScreen.kt:106)");
                }
                lVar.s(-387803208);
                boolean zP = lVar.P(this.C) | lVar.r(this.D) | lVar.r(this.E);
                final Y80.e eVar = this.C;
                final ug0.A a = this.D;
                final Function0<Unit> function0 = this.E;
                Object objN = lVar.N();
                if (zP || objN == androidx.compose.runtime.l.a.a()) {
                    objN = new Function0() { // from class: X80.T
                        public final Object invoke() {
                            return C1203S.f.a.d(eVar, a, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                F.a((Function0) objN, (d) null, false, (D) null, (n) null, C1222a.a.b(), lVar, 196608, 30);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                c((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        public f(Y80.e eVar, ug0.A a2, Function0<Unit> function0) {
            this.C = eVar;
            this.D = a2;
            this.E = function0;
        }

        public final void a(androidx.compose.runtime.l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1391343755, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreen.<anonymous> (PayAccountSwitchingExistAccountLoginGuideScreen.kt:101)");
            }
            C1222a c1222a = C1222a.a;
            fg0.i.f(c1222a.a(), (d) null, j1.c.e(850257158, true, new a(this.C, this.D, this.E), lVar, 54), c1222a.c(), c1222a.d(), 0.0f, (G0) null, (fg0.b) null, (V) null, lVar, 28038, 482);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: X80.S$g */
    /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class g implements Function3<k0, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ ExistAccountUiState C;
        public final /* synthetic */ p0<Boolean> D;
        public final /* synthetic */ Y80.e E;
        public final /* synthetic */ Context F;
        public final /* synthetic */ ug0.A G;
        public final /* synthetic */ Function0<Unit> H;

        /* JADX INFO: renamed from: X80.S$g$a */
        /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class a implements Function3<l, androidx.compose.runtime.l, Integer, Unit> {
            public final /* synthetic */ ug0.A C;
            public final /* synthetic */ ExistAccountUiState D;
            public final /* synthetic */ Y80.e E;
            public final /* synthetic */ Context F;
            public final /* synthetic */ Function0<Unit> G;

            /* JADX INFO: renamed from: X80.S$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PayAccountSwitchingExistAccountLoginGuideScreen.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0186a implements Function2<androidx.compose.runtime.l, Integer, Unit> {
                public final /* synthetic */ ExistAccountUiState C;
                public final /* synthetic */ Y80.e D;
                public final /* synthetic */ Context E;
                public final /* synthetic */ Function0<Unit> F;

                public C0186a(ExistAccountUiState existAccountUiState, Y80.e eVar, Context context, Function0<Unit> function0) {
                    this.C = existAccountUiState;
                    this.D = eVar;
                    this.E = context;
                    this.F = function0;
                }

                public static final Unit d(final Y80.e eVar, final Context context, final Function0 function0) {
                    k.a.b(400L, new Function0() { // from class: X80.X
                        public final Object invoke() {
                            return C1203S.g.a.C0186a.i(eVar, context, function0);
                        }
                    });
                    return Unit.a;
                }

                public static final Unit i(Y80.e eVar, Context context, Function0 function0) {
                    if (eVar != null) {
                        eVar.clickConfirm();
                    }
                    Toast.makeText(context, C0761g.W0, 1).show();
                    function0.invoke();
                    return Unit.a;
                }

                public final void c(androidx.compose.runtime.l lVar, int i) {
                    if ((i & 3) == 2 && lVar.c()) {
                        lVar.m();
                        return;
                    }
                    if (o.L()) {
                        o.U(961962904, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingExistAccountLoginGuideScreen.kt:182)");
                    }
                    d dVarH = y0.h(i0.m(d.z0, 0.0f, j2.h.g(4), 0.0f, 0.0f, 13, (Object) null), 0.0f, 1, (Object) null);
                    String strA = i.a(this.C.getButtonRes(), lVar, 0);
                    q.c cVar = q.c.a;
                    m.b bVar = m.b.a;
                    lVar.s(1563442361);
                    boolean zP = lVar.P(this.D) | lVar.P(this.E) | lVar.r(this.F);
                    final Y80.e eVar = this.D;
                    final Context context = this.E;
                    final Function0<Unit> function0 = this.F;
                    Object objN = lVar.N();
                    if (zP || objN == androidx.compose.runtime.l.a.a()) {
                        objN = new Function0() { // from class: X80.W
                            public final Object invoke() {
                                return C1203S.g.a.C0186a.d(eVar, context, function0);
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
                    c((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
                    return Unit.a;
                }
            }

            public a(ug0.A a, ExistAccountUiState existAccountUiState, Y80.e eVar, Context context, Function0<Unit> function0) {
                this.C = a;
                this.D = existAccountUiState;
                this.E = eVar;
                this.F = context;
                this.G = function0;
            }

            public final void a(l lVar, androidx.compose.runtime.l lVar2, int i) {
                int i2;
                Intrinsics.j(lVar, "$this$FitFloatingButton");
                if ((i & 6) == 0) {
                    i2 = i | (lVar2.r(lVar) ? 4 : 2);
                } else {
                    i2 = i;
                }
                if ((i2 & 19) == 18 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1748899001, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreen.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingExistAccountLoginGuideScreen.kt:171)");
                }
                x.p(C1222a.a.e(), lVar.i(d.z0, o1.c.a.b()), this.C, (ug0.z) null, ug0.e.a.b(0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, lVar2, 0, ug0.e.e, 1023), (ug0.a) null, 0.0f, 0.0f, ug0.c.TopCenter, (ug0.B) null, (ug0.F) null, false, false, (Function0) null, (Function1) null, (Function1) null, j1.c.e(961962904, true, new C0186a(this.D, this.E, this.F, this.G), lVar2, 54), lVar2, 100663302, 1572864, 65256);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((l) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public g(ExistAccountUiState existAccountUiState, p0<Boolean> p0Var, Y80.e eVar, Context context, ug0.A a2, Function0<Unit> function0) {
            this.C = existAccountUiState;
            this.D = p0Var;
            this.E = eVar;
            this.F = context;
            this.G = a2;
            this.H = function0;
        }

        public static final Unit c(Y80.e eVar, Context context, String str, p0 p0Var, String str2) {
            Intrinsics.j(str2, "displayId");
            C1203S.q(p0Var, false);
            if (eVar != null) {
                eVar.copy();
            }
            C1578a.a(context, new Pair(str, str2));
            return Unit.a;
        }

        public final void b(k0 k0Var, androidx.compose.runtime.l lVar, int i) {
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
                o.U(-672811296, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingExistAccountLoginGuideScreen.<anonymous> (PayAccountSwitchingExistAccountLoginGuideScreen.kt:128)");
            }
            d.a aVar = d.z0;
            d dVarH = i0.h(y0.f(aVar, 0.0f, 1, (Object) null), k0Var);
            ExistAccountUiState existAccountUiState = this.C;
            final p0<Boolean> p0Var = this.D;
            final Y80.e eVar = this.E;
            final Context context = this.F;
            ug0.A a2 = this.G;
            Function0<Unit> function0 = this.H;
            c.a aVar2 = o1.c.a;
            K1.I iH = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
            int iA = androidx.compose.runtime.j.a(lVar, 0);
            androidx.compose.runtime.x xVarF = lVar.f();
            d dVarE = androidx.compose.ui.c.e(lVar, dVarH);
            g.a aVar3 = M1.g.c0;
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
            androidx.compose.runtime.l lVarA = z1.a(lVar);
            z1.c(lVarA, iH, aVar3.c());
            z1.c(lVarA, xVarF, aVar3.e());
            Function2 function2B = aVar3.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                lVarA.H(Integer.valueOf(iA));
                lVarA.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA, dVarE, aVar3.d());
            androidx.compose.foundation.layout.m mVar = androidx.compose.foundation.layout.m.a;
            d dVarM = i0.m(androidx.compose.foundation.e.f(y0.f(aVar, 0.0f, 1, (Object) null), androidx.compose.foundation.e.c(0, lVar, 0, 1), false, (D0.o) null, false, 14, (Object) null), 0.0f, 0.0f, 0.0f, j2.h.g(200), 7, (Object) null);
            K1.I iA2 = androidx.compose.foundation.layout.q.a(androidx.compose.foundation.layout.f.a.h(), aVar2.k(), lVar, 0);
            int iA3 = androidx.compose.runtime.j.a(lVar, 0);
            androidx.compose.runtime.x xVarF2 = lVar.f();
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
            androidx.compose.runtime.l lVarA2 = z1.a(lVar);
            z1.c(lVarA2, iA2, aVar3.c());
            z1.c(lVarA2, xVarF2, aVar3.e());
            Function2 function2B2 = aVar3.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA3))) {
                lVarA2.H(Integer.valueOf(iA3));
                lVarA2.d(Integer.valueOf(iA3), function2B2);
            }
            z1.c(lVarA2, dVarE2, aVar3.d());
            t tVar = t.a;
            float f = 16;
            d dVarM2 = i0.m(i0.k(aVar, j2.h.g(24), 0.0f, 2, (Object) null), 0.0f, j2.h.g(f), 0.0f, 0.0f, 13, (Object) null);
            String strA = i.a(existAccountUiState.getTitleRes(), lVar, 0);
            vg0.k kVar = vg0.k.a;
            int i3 = vg0.k.b;
            E0.b(strA, dVarM2, kVar.a(lVar, i3).o1(), 0L, (z) null, E.D.e(), (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVar, i3).j(), lVar, 196656, 0, 65496);
            final String strA2 = i.a(C0761g.p0, lVar, 0);
            String displayId = existAccountUiState.getDisplayId();
            String lastAccessAt = existAccountUiState.getLastAccessAt();
            lVar.s(958782184);
            boolean zR = lVar.r(p0Var) | lVar.P(eVar) | lVar.P(context) | lVar.r(strA2);
            Object objN = lVar.N();
            if (zR || objN == androidx.compose.runtime.l.a.a()) {
                objN = new Function1() { // from class: X80.V
                    public final Object invoke(Object obj) {
                        return C1203S.g.c(eVar, context, strA2, p0Var, (String) obj);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            C1203S.h(null, displayId, lastAccessAt, (Function1) objN, lVar, 0, 1);
            lVar.s(958790805);
            if (existAccountUiState.getIsTalk()) {
                C1203S.r("1", "", lVar, 54);
                C1203S.r("2", i.a(C0761g.d0, lVar, 0), lVar, 6);
                C1203S.r("3", i.a(C0761g.b0, lVar, 0), lVar, 6);
            }
            lVar.p();
            lVar.i();
            kg0.d.c(mVar.i(aVar, aVar2.b()), (kg0.f) null, false, 0L, (kg0.a) null, i0.e(j2.h.g(f), 0.0f, j2.h.g(f), j2.h.g(f), 2, (Object) null), j1.c.e(-1748899001, true, new a(a2, existAccountUiState, eVar, context, function0), lVar, 54), lVar, 1769472, 30);
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            b((k0) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public static final void h(d dVar, final String str, final String str2, final Function1<? super String, Unit> function1, androidx.compose.runtime.l lVar, final int i, final int i2) {
        d dVar2;
        int i3;
        final d dVar3;
        androidx.compose.runtime.l lVar2;
        androidx.compose.runtime.l lVarA = lVar.A(318274473);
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
            i3 |= lVarA.r(str) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= lVarA.r(str2) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
        } else if ((i & 3072) == 0) {
            i3 |= lVarA.P(function1) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar3 = dVar2;
        } else {
            dVar3 = i4 != 0 ? d.z0 : dVar2;
            if (o.L()) {
                o.U(318274473, i3, -1, "com.kakaopay.account.sameci.switching.presentation.ExistProfile (PayAccountSwitchingExistAccountLoginGuideScreen.kt:273)");
            }
            float f2 = 24;
            d dVarC = androidx.compose.foundation.a.c(i0.m(i0.k(dVar3, j2.h.g(f2), 0.0f, 2, (Object) null), 0.0f, j2.h.g(f2), 0.0f, j2.h.g(8), 5, (Object) null), vg0.k.a.a(lVarA, vg0.k.b).a2(), L0.g.c(j2.h.g(16)));
            f.m mVarH = androidx.compose.foundation.layout.f.a.h();
            c.a aVar = o1.c.a;
            K1.I iA = androidx.compose.foundation.layout.q.a(mVarH, aVar.k(), lVarA, 0);
            int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
            androidx.compose.runtime.x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarC);
            g.a aVar2 = M1.g.c0;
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
            androidx.compose.runtime.l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iA, aVar2.c());
            z1.c(lVarA2, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA2))) {
                lVarA2.H(Integer.valueOf(iA2));
                lVarA2.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA2, dVarE, aVar2.d());
            t tVar = t.a;
            k0 k0VarB = i0.b(j2.h.g(f2), j2.h.g(12));
            o1.c cVarE = aVar.e();
            lVarA.s(968196514);
            Object objN = lVarA.N();
            if (objN == androidx.compose.runtime.l.a.a()) {
                objN = new Function0() { // from class: X80.N
                    public final Object invoke() {
                        return C1203S.i();
                    }
                };
                lVarA.H(objN);
            }
            lVarA.p();
            lVar2 = lVarA;
            Jg0.e.d((Function0) objN, (d) null, false, (T1.i) null, k0VarB, (n) null, (I) null, (o1.c) null, cVarE, (Function3) null, j1.c.e(269241053, true, new a(function1, str), lVarA, 54), j1.c.e(103482613, true, new b(str, str2), lVarA, 54), lVar2, 100688262, 54, 746);
            lVar2.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: X80.O
                public final Object invoke(Object obj, Object obj2) {
                    return C1203S.j(dVar3, str, str2, function1, i, i2, (androidx.compose.runtime.l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit i() {
        return Unit.a;
    }

    public static final Unit j(d dVar, String str, String str2, Function1 function1, int i, int i2, androidx.compose.runtime.l lVar, int i3) {
        h(dVar, str, str2, function1, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void k(final ry0.ExistAccountUiState r25, Y80.e r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.l r29, final int r30, final int r31) {
        /*
            Method dump skipped, instruction units count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C1203S.k(X80.i, Y80.e, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit l() {
        return Unit.a;
    }

    public static final Unit m(ExistAccountUiState existAccountUiState, Y80.e eVar, Function0 function0, Function0 function02, int i, int i2, androidx.compose.runtime.l lVar, int i3) {
        k(existAccountUiState, eVar, function0, function02, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final Unit n() {
        return Unit.a;
    }

    public static final p0 o() {
        return j1.j(Boolean.TRUE, (i1) null, 2, (Object) null);
    }

    public static final boolean p(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void q(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final void r(final String str, String str2, androidx.compose.runtime.l lVar, final int i) {
        int i2;
        androidx.compose.runtime.l lVar2;
        final String str3;
        androidx.compose.runtime.l lVarA = lVar.A(1006208780);
        if ((i & 6) == 0) {
            i2 = i | (lVarA.r(str) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.r(str2) ? 32 : 16;
        }
        if ((i2 & 19) == 18 && lVarA.c()) {
            lVarA.m();
            str3 = str2;
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(1006208780, i2, -1, "com.kakaopay.account.sameci.switching.presentation.RowItemTalk (PayAccountSwitchingExistAccountLoginGuideScreen.kt:205)");
            }
            d.a aVar = d.z0;
            float f2 = 32;
            float fG = j2.h.g(f2);
            float fG2 = j2.h.g(f2);
            float f3 = 16;
            d dVarM = i0.m(aVar, fG, j2.h.g(f3), fG2, 0.0f, 8, (Object) null);
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.f.a;
            f.e eVarG = fVar.g();
            c.a aVar2 = o1.c.a;
            K1.I iB = androidx.compose.foundation.layout.t0.b(eVarG, aVar2.l(), lVarA, 0);
            int iA = androidx.compose.runtime.j.a(lVarA, 0);
            androidx.compose.runtime.x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarM);
            g.a aVar3 = M1.g.c0;
            Function0 function0A = aVar3.a();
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
            z1.c(lVarA2, iB, aVar3.c());
            z1.c(lVarA2, xVarF, aVar3.e());
            Function2 function2B = aVar3.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar3.d());
            w0 w0Var = w0.a;
            float f4 = 2;
            d dVarS = y0.s(i0.m(aVar, 0.0f, j2.h.g(f4), 0.0f, 0.0f, 13, (Object) null), j2.h.g(20));
            vg0.k kVar = vg0.k.a;
            int i3 = vg0.k.b;
            d dVarC = androidx.compose.foundation.a.c(dVarS, kVar.a(lVarA, i3).F(), L0.g.f());
            K1.I iH = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
            int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
            androidx.compose.runtime.x xVarF2 = lVarA.f();
            d dVarE2 = androidx.compose.ui.c.e(lVarA, dVarC);
            Function0 function0A2 = aVar3.a();
            if (lVarA.B() == null) {
                androidx.compose.runtime.j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A2);
            } else {
                lVarA.g();
            }
            androidx.compose.runtime.l lVarA3 = z1.a(lVarA);
            z1.c(lVarA3, iH, aVar3.c());
            z1.c(lVarA3, xVarF2, aVar3.e());
            Function2 function2B2 = aVar3.b();
            if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA2))) {
                lVarA3.H(Integer.valueOf(iA2));
                lVarA3.d(Integer.valueOf(iA2), function2B2);
            }
            z1.c(lVarA3, dVarE2, aVar3.d());
            int i4 = i2;
            E0.b(str, androidx.compose.foundation.layout.m.a.i(aVar, aVar2.e()), kVar.a(lVarA, i3).m2(), 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, j.h(j.b.a()), 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVarA, i3).g(), lVarA, i2 & 14, 0, 65016);
            lVarA.i();
            if (Intrinsics.e(str, "1")) {
                lVarA.s(-783625066);
                d dVarM2 = i0.m(aVar, j2.h.g(f3), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                K1.I iA3 = androidx.compose.foundation.layout.q.a(fVar.b(), aVar2.k(), lVarA, 6);
                int iA4 = androidx.compose.runtime.j.a(lVarA, 0);
                androidx.compose.runtime.x xVarF3 = lVarA.f();
                d dVarE3 = androidx.compose.ui.c.e(lVarA, dVarM2);
                Function0 function0A3 = aVar3.a();
                if (lVarA.B() == null) {
                    androidx.compose.runtime.j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A3);
                } else {
                    lVarA.g();
                }
                androidx.compose.runtime.l lVarA4 = z1.a(lVarA);
                z1.c(lVarA4, iA3, aVar3.c());
                z1.c(lVarA4, xVarF3, aVar3.e());
                Function2 function2B3 = aVar3.b();
                if (lVarA4.z() || !Intrinsics.e(lVarA4.N(), Integer.valueOf(iA4))) {
                    lVarA4.H(Integer.valueOf(iA4));
                    lVarA4.d(Integer.valueOf(iA4), function2B3);
                }
                z1.c(lVarA4, dVarE3, aVar3.d());
                t tVar = t.a;
                K1.I iB2 = androidx.compose.foundation.layout.t0.b(fVar.g(), aVar2.i(), lVarA, 48);
                int iA5 = androidx.compose.runtime.j.a(lVarA, 0);
                androidx.compose.runtime.x xVarF4 = lVarA.f();
                d dVarE4 = androidx.compose.ui.c.e(lVarA, aVar);
                Function0 function0A4 = aVar3.a();
                if (lVarA.B() == null) {
                    androidx.compose.runtime.j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A4);
                } else {
                    lVarA.g();
                }
                androidx.compose.runtime.l lVarA5 = z1.a(lVarA);
                z1.c(lVarA5, iB2, aVar3.c());
                z1.c(lVarA5, xVarF4, aVar3.e());
                Function2 function2B4 = aVar3.b();
                if (lVarA5.z() || !Intrinsics.e(lVarA5.N(), Integer.valueOf(iA5))) {
                    lVarA5.H(Integer.valueOf(iA5));
                    lVarA5.d(Integer.valueOf(iA5), function2B4);
                }
                z1.c(lVarA5, dVarE4, aVar3.d());
                d dVarF = z0.h.f(aVar, j2.h.g(1), kVar.a(lVarA, i3).V1(), L0.g.c(j2.h.g(f3)));
                K1.I iH2 = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
                int iA6 = androidx.compose.runtime.j.a(lVarA, 0);
                androidx.compose.runtime.x xVarF5 = lVarA.f();
                d dVarE5 = androidx.compose.ui.c.e(lVarA, dVarF);
                Function0 function0A5 = aVar3.a();
                if (lVarA.B() == null) {
                    androidx.compose.runtime.j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A5);
                } else {
                    lVarA.g();
                }
                androidx.compose.runtime.l lVarA6 = z1.a(lVarA);
                z1.c(lVarA6, iH2, aVar3.c());
                z1.c(lVarA6, xVarF5, aVar3.e());
                Function2 function2B5 = aVar3.b();
                if (lVarA6.z() || !Intrinsics.e(lVarA6.N(), Integer.valueOf(iA6))) {
                    lVarA6.H(Integer.valueOf(iA6));
                    lVarA6.d(Integer.valueOf(iA6), function2B5);
                }
                z1.c(lVarA6, dVarE5, aVar3.d());
                E0.b(i.a(C0761g.W, lVarA, 0), i0.j(aVar, j2.h.g(10), j2.h.g(f4)), kVar.a(lVarA, i3).o1(), 0L, (z) null, E.D.e(), (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVarA, i3).a(), lVarA, 196656, 0, 65496);
                lVarA.i();
                E0.b(i.a(C0761g.Z, lVarA, 0), i0.m(aVar, j2.h.g(6), 0.0f, 0.0f, 0.0f, 14, (Object) null), kVar.a(lVarA, i3).o1(), 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVarA, i3).d(), lVarA, 48, 0, 65528);
                lVarA.i();
                E0.b(i.a(C0761g.a0, lVarA, 0), (d) null, kVar.a(lVarA, i3).o1(), 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVarA, i3).d(), lVarA, 0, 0, 65530);
                lVarA.i();
                lVarA.p();
                str3 = str2;
                lVar2 = lVarA;
            } else {
                lVarA.s(-782071005);
                lVar2 = lVarA;
                str3 = str2;
                E0.b(str3, i0.m(aVar, j2.h.g(f3), 0.0f, 0.0f, 0.0f, 14, (Object) null), kVar.a(lVarA, i3).o1(), 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, kVar.c(lVarA, i3).d(), lVar2, ((i4 >> 3) & 14) | 48, 0, 65528);
                lVar2.p();
            }
            lVar2.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: X80.M
                public final Object invoke(Object obj, Object obj2) {
                    return C1203S.s(str, str3, i, (androidx.compose.runtime.l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit s(String str, String str2, int i, androidx.compose.runtime.l lVar, int i2) {
        r(str, str2, lVar, androidx.compose.runtime.G0.a(i | 1));
        return Unit.a;
    }
}
