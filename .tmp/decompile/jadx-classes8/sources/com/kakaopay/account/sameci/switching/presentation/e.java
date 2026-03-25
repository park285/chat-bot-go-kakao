package com.kakaopay.account.sameci.switching.presentation;

import D0.D;
import F0.n;
import G1.F;
import G1.O;
import K1.I;
import M1.g;
import V1.B;
import V1.M;
import V1.V;
import V1.d;
import a1.E0;
import a1.G;
import a1.T;
import a2.A;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.s;
import androidx.compose.foundation.layout.v0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import com.kakaopay.account.sameci.switching.presentation.e;
import com.kakaopay.account.sameci.switching.presentation.f;
import dg0.r0;
import g2.j;
import g2.q;
import g2.t;
import iq.EnumC2825b;
import j2.w;
import java.util.Map;
import jg0.m;
import jg0.q;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import kotlin.text.StringsKt__StringsKt;
import o1.c;
import ry0.C0759e;
import ry0.C0761g;
import v1.J;
import v1.t0;
import vg0.k;
import w6.i;

/* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\u001aS\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0001¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\u0011\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a1\u0010\u0018\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0019\u0010\u001a\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001aQ\u0010\u001e\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u000e\b\u0002\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006#²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\"\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/f$a;", "uiState", "Lkotlin/Function0;", "", "onLoginWithCurrentAccount", "onLoginWithExistAccount", "onClose", "LY80/i;", "tiaraTracker", "C", "(Lcom/kakaopay/account/sameci/switching/presentation/f$a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;LY80/i;Landroidx/compose/runtime/l;II)V", "", "title", "account", "profileUrl", "label", "onClick", "t", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "Landroidx/compose/ui/d;", "modifier", "La1/k0;", "sheetState", "onDismissRequest", "x", "(Landroidx/compose/ui/d;La1/k0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "z", "(Landroidx/compose/ui/d;Landroidx/compose/runtime/l;II)V", "onContinue", "onCancel", "R", "(Landroidx/compose/ui/d;La1/k0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "", "showGuideSheet", "showTalkGuideSheet", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class e {

    /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function3<s, l, Integer, Unit> {
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ String E;
        public final /* synthetic */ String F;

        public a(String str, String str2, String str3, String str4) {
            this.C = str;
            this.D = str2;
            this.E = str3;
            this.F = str4;
        }

        public final void a(s sVar, l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitRow");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1581163756, i, -1, "com.kakaopay.account.sameci.switching.presentation.Account.<anonymous> (PayAccountSwitchingIntroScreen.kt:280)");
            }
            String str = this.C;
            j.a aVar = j.b;
            j jVarH = j.h(aVar.f());
            k kVar = k.a;
            int i2 = k.b;
            V vD = kVar.c(lVar, i2).d();
            long jK0 = kVar.a(lVar, i2).K0();
            Bg0.c cVar = Bg0.c.a;
            long jD = cVar.d();
            Bg0.b bVar = Bg0.b.a;
            E0.b(str, (androidx.compose.ui.d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, jVarH, 0L, 0, false, 0, 0, (Function1) null, V.e(vD, jK0, 0L, bVar.c(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, jD, (q) null, (B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null), lVar, 0, 0, 65022);
            d.a aVar2 = androidx.compose.ui.d.z0;
            A0.a(y0.i(aVar2, j2.h.g(4)), lVar, 6);
            androidx.compose.ui.d dVarK = i0.k(aVar2, 0.0f, j2.h.g(10), 1, (Object) null);
            f.e eVarG = androidx.compose.foundation.layout.f.a.g();
            c.c cVarI = o1.c.a.i();
            String str2 = this.D;
            String str3 = this.E;
            String str4 = this.F;
            I iB = androidx.compose.foundation.layout.t0.b(eVarG, cVarI, lVar, 54);
            int iA = androidx.compose.runtime.j.a(lVar, 0);
            x xVarF = lVar.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar, dVarK);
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
            l lVarA = z1.a(lVar);
            z1.c(lVarA, iB, aVar3.c());
            z1.c(lVarA, xVarF, aVar3.e());
            Function2 function2B = aVar3.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                lVarA.H(Integer.valueOf(iA));
                lVarA.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA, dVarE, aVar3.d());
            w0 w0Var = w0.a;
            i.a aVarE = new i.a((Context) lVar.F(AndroidCompositionLocals_androidKt.g())).f(str2).e(true);
            int i3 = C0759e.a;
            coil.compose.c.a(aVarE.r(i3).k(i3).c(), "", s1.f.a(y0.s(aVar2, j2.h.g(32)), kVar.b(lVar, i2).a()), (Function1) null, (Function1) null, (o1.c) null, K1.k.a.e(), 0.0f, (J) null, 0, lVar, 1572912, 952);
            float f = 12;
            A0.a(y0.x(aVar2, j2.h.g(f)), lVar, 6);
            E0.b(str3, v0.d(w0Var, aVar2, 1.0f, false, 2, (Object) null), 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, j.h(aVar.f()), 0L, t.a.b(), false, 0, 0, (Function1) null, V.e(kVar.c(lVar, i2).b(), kVar.a(lVar, i2).o1(), 0L, bVar.b(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, cVar.b(), (q) null, (B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null), lVar, 0, 48, 62972);
            A0.a(y0.x(aVar2, j2.h.g(f)), lVar, 6);
            lVar.s(788317775);
            if (!StringsKt__StringsKt.z0(str4)) {
                hg0.s.k(str4, (androidx.compose.ui.d) null, hg0.j.XSmall, hg0.k.FilledSecondary, hg0.o.GREY, 0L, 0L, 0L, 0.0f, (Function2) null, (Function2) null, lVar, 28032, 0, 2018);
            }
            lVar.p();
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;

        /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
            public final /* synthetic */ Function0<Unit> C;

            public a(Function0<Unit> function0) {
                this.C = function0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit d(final Function0 function0) {
                Gl0.k.a.b(400L, new Function0() { // from class: X80.I0
                    public final Object invoke() {
                        return e.b.a.i(function0);
                    }
                });
                return Unit.a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit i(Function0 function0) {
                function0.invoke();
                return Unit.a;
            }

            public final void c(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
                Intrinsics.j(lVar, "$this$FitFloatingButton");
                if ((i & 17) == 16 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(-2121888523, i, -1, "com.kakaopay.account.sameci.switching.presentation.KakaoAccountGuideBottomSheet.<anonymous>.<anonymous> (PayAccountSwitchingIntroScreen.kt:352)");
                }
                androidx.compose.ui.d dVarH = y0.h(androidx.compose.ui.d.z0, 0.0f, 1, (Object) null);
                String strA = R1.i.a(C0761g.q0, lVar2, 0);
                q.c cVar = q.c.a;
                m.b bVar = m.b.a;
                lVar2.s(1954382702);
                boolean zR = lVar2.r(this.C);
                final Function0<Unit> function0 = this.C;
                Object objN = lVar2.N();
                if (zR || objN == l.a.a()) {
                    objN = new Function0() { // from class: X80.H0
                        public final Object invoke() {
                            return e.b.a.d(function0);
                        }
                    };
                    lVar2.H(objN);
                }
                lVar2.p();
                jg0.k.u(strA, (Function0) objN, dVarH, (String) null, false, 0, 0, false, 0, (n) null, (z0.I) null, false, cVar, bVar, false, (V) null, lVar2, 384, 3456, 53240);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                c((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public b(Function0<Unit> function0) {
            this.C = function0;
        }

        public final void a(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
            Intrinsics.j(lVar, "$this$FitModalBottomSheet");
            if ((i & 17) == 16 && lVar2.c()) {
                lVar2.m();
                return;
            }
            if (o.L()) {
                o.U(37691382, i, -1, "com.kakaopay.account.sameci.switching.presentation.KakaoAccountGuideBottomSheet.<anonymous> (PayAccountSwitchingIntroScreen.kt:351)");
            }
            kg0.d.c((androidx.compose.ui.d) null, (kg0.f) null, false, 0L, (kg0.a) null, (k0) null, j1.c.e(-2121888523, true, new a(this.C), lVar2, 54), lVar2, 1572864, 63);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"LG1/F;", "", "<anonymous>", "(LG1/F;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingIntroScreenKt$KakaoCsGuide$1$1$1", f = "PayAccountSwitchingIntroScreen.kt", l = {496}, m = "invokeSuspend")
    @SourceDebugExtension
    public static final class c extends SuspendLambda implements Function2<F, Continuation<? super Unit>, Object> {
        public int C;
        public /* synthetic */ Object D;
        public final /* synthetic */ p0<M> E;
        public final /* synthetic */ V1.d F;
        public final /* synthetic */ Context G;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(p0<M> p0Var, V1.d dVar, Context context, Continuation<? super c> continuation) {
            super(2, continuation);
            this.E = p0Var;
            this.F = dVar;
            this.G = context;
        }

        public static final Unit b(p0 p0Var, V1.d dVar, Context context, u1.g gVar) {
            M m = (M) p0Var.getValue();
            if (m != null) {
                int iX = m.x(gVar.v());
                d.c cVar = (d.c) CollectionsKt.firstOrNull(dVar.j("PHONE_CLICK", iX, iX));
                if (cVar != null) {
                    context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse((String) cVar.g())));
                }
            }
            return Unit.a;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            c cVar = new c(this.E, this.F, this.G, continuation);
            cVar.D = obj;
            return cVar;
        }

        public final Object invoke(F f, Continuation<? super Unit> continuation) {
            return create(f, continuation).invokeSuspend(Unit.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                F f = (F) this.D;
                final p0<M> p0Var = this.E;
                final V1.d dVar = this.F;
                final Context context = this.G;
                Function1 function1 = new Function1() { // from class: X80.J0
                    public final Object invoke(Object obj2) {
                        return e.c.b(p0Var, dVar, context, (u1.g) obj2);
                    }
                };
                this.C = 1;
                if (D.k(f, (Function1) null, (Function1) null, (Function3) null, function1, this, 7, (Object) null) == objF) {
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
    }

    /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingIntroScreenKt$PayAccountSwitchingIntroScreen$4$1", f = "PayAccountSwitchingIntroScreen.kt", l = {100}, m = "invokeSuspend")
    public static final class d extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ androidx.lifecycle.B D;
        public final /* synthetic */ Y80.i E;

        /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingIntroScreenKt$PayAccountSwitchingIntroScreen$4$1$1", f = "PayAccountSwitchingIntroScreen.kt", l = {}, m = "invokeSuspend")
        public static final class a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Y80.i D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Y80.i iVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.D = iVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.D, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                rx0.a.f();
                if (this.C != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.b(obj);
                Y80.i iVar = this.D;
                if (iVar != null) {
                    iVar.a();
                }
                return Unit.a;
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(androidx.lifecycle.B b, Y80.i iVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.D = b;
            this.E = iVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                androidx.lifecycle.B b = this.D;
                s.b bVar = s.b.RESUMED;
                a aVar = new a(this.E, null);
                this.C = 1;
                if (U.b(b, bVar, aVar, this) == objF) {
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

    /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0335e implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Y80.i C;
        public final /* synthetic */ Function0<Unit> D;

        /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.e$e$a */
        /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<v0, l, Integer, Unit> {
            public final /* synthetic */ Y80.i C;
            public final /* synthetic */ Function0<Unit> D;

            public a(Y80.i iVar, Function0<Unit> function0) {
                this.C = iVar;
                this.D = function0;
            }

            public static final Unit d(final Y80.i iVar, final Function0 function0) {
                Gl0.k.a.b(400L, new Function0() { // from class: X80.L0
                    public final Object invoke() {
                        return e.C0335e.a.i(iVar, function0);
                    }
                });
                return Unit.a;
            }

            public static final Unit i(Y80.i iVar, Function0 function0) {
                if (iVar != null) {
                    iVar.b();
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
                    o.U(-1619888691, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingIntroScreen.<anonymous>.<anonymous> (PayAccountSwitchingIntroScreen.kt:110)");
                }
                lVar.s(1469836381);
                boolean zP = lVar.P(this.C) | lVar.r(this.D);
                final Y80.i iVar = this.C;
                final Function0<Unit> function0 = this.D;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: X80.K0
                        public final Object invoke() {
                            return e.C0335e.a.d(iVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                a1.F.a((Function0) objN, (androidx.compose.ui.d) null, false, (a1.D) null, (n) null, com.kakaopay.account.sameci.switching.presentation.a.a.g(), lVar, 196608, 30);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                c((v0) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public C0335e(Y80.i iVar, Function0<Unit> function0) {
            this.C = iVar;
            this.D = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(857286271, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingIntroScreen.<anonymous> (PayAccountSwitchingIntroScreen.kt:106)");
            }
            com.kakaopay.account.sameci.switching.presentation.a aVar = com.kakaopay.account.sameci.switching.presentation.a.a;
            fg0.i.f(aVar.a(), (androidx.compose.ui.d) null, aVar.f(), j1.c.e(-1619888691, true, new a(this.C, this.D), lVar, 54), aVar.h(), 0.0f, (G0) null, (fg0.b) null, (V) null, lVar, 28038, 482);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ f.Available C;
        public final /* synthetic */ Y80.i D;
        public final /* synthetic */ p0<Boolean> E;
        public final /* synthetic */ Function0<Unit> F;
        public final /* synthetic */ p0<Boolean> G;
        public final /* synthetic */ Function0<Unit> H;

        public f(f.Available available, Y80.i iVar, p0<Boolean> p0Var, Function0<Unit> function0, p0<Boolean> p0Var2, Function0<Unit> function02) {
            this.C = available;
            this.D = iVar;
            this.E = p0Var;
            this.F = function0;
            this.G = p0Var2;
            this.H = function02;
        }

        public static final Unit j(final Y80.i iVar, final p0 p0Var) {
            Gl0.k.a.b(400L, new Function0() { // from class: X80.P0
                public final Object invoke() {
                    return e.f.k(iVar, p0Var);
                }
            });
            return Unit.a;
        }

        public static final Unit k(Y80.i iVar, p0 p0Var) {
            if (iVar != null) {
                iVar.c();
            }
            e.Q(p0Var, true);
            return Unit.a;
        }

        public static final Unit l(Y80.i iVar, Function0 function0) {
            if (iVar != null) {
                iVar.f();
            }
            function0.invoke();
            return Unit.a;
        }

        public static final Unit m(Y80.i iVar, Function0 function0, p0 p0Var) {
            if (iVar != null) {
                iVar.e();
            }
            if (El0.d.a.f() == El0.f.TALK) {
                if (iVar != null) {
                    iVar.g();
                }
                e.G(p0Var, true);
            } else {
                function0.invoke();
            }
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
                o.U(504617418, i2, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingIntroScreen.<anonymous> (PayAccountSwitchingIntroScreen.kt:128)");
            }
            d.a aVar = androidx.compose.ui.d.z0;
            androidx.compose.ui.d dVarF = androidx.compose.foundation.e.f(i0.h(y0.h(aVar, 0.0f, 1, (Object) null), k0Var), androidx.compose.foundation.e.c(0, lVar, 0, 1), false, (D0.o) null, false, 14, (Object) null);
            f.Available available = this.C;
            final Y80.i iVar = this.D;
            final p0<Boolean> p0Var = this.E;
            final Function0<Unit> function0 = this.F;
            final p0<Boolean> p0Var2 = this.G;
            final Function0<Unit> function02 = this.H;
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.f.a;
            f.m mVarH = fVar.h();
            c.a aVar2 = o1.c.a;
            I iA = androidx.compose.foundation.layout.q.a(mVarH, aVar2.k(), lVar, 0);
            int iA2 = androidx.compose.runtime.j.a(lVar, 0);
            x xVarF = lVar.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar, dVarF);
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
            l lVarA = z1.a(lVar);
            z1.c(lVarA, iA, aVar3.c());
            z1.c(lVarA, xVarF, aVar3.e());
            Function2 function2B = aVar3.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA2))) {
                lVarA.H(Integer.valueOf(iA2));
                lVarA.d(Integer.valueOf(iA2), function2B);
            }
            z1.c(lVarA, dVarE, aVar3.d());
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.a;
            i.a aVarE = new i.a((Context) lVar.F(AndroidCompositionLocals_androidKt.g())).f(available.getToAccountProfileUrl()).e(true);
            int i3 = C0759e.a;
            w6.i iVarC = aVarE.r(i3).k(i3).c();
            K1.k kVarE = K1.k.a.e();
            float f = 24;
            androidx.compose.ui.d dVarS = y0.s(i0.k(aVar, j2.h.g(f), 0.0f, 2, (Object) null), j2.h.g(72));
            k kVar = k.a;
            int i4 = k.b;
            coil.compose.c.a(iVarC, "", s1.f.a(dVarS, kVar.b(lVar, i4).a()), (Function1) null, (Function1) null, (o1.c) null, kVarE, 0.0f, (J) null, 0, lVar, 1572912, 952);
            A0.a(y0.i(aVar, j2.h.g(12)), lVar, 6);
            androidx.compose.ui.d dVarK = i0.k(aVar, j2.h.g(f), 0.0f, 2, (Object) null);
            String strA = R1.i.a(C0761g.y, lVar, 0);
            int iF = j.b.f();
            V vJ = kVar.c(lVar, i4).j();
            long jO1 = kVar.a(lVar, i4).o1();
            Bg0.c cVar = Bg0.c.a;
            E0.b(strA, dVarK, 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, j.h(iF), 0L, 0, false, 0, 0, (Function1) null, V.e(vJ, jO1, 0L, Bg0.b.a.c(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, cVar.g(), (g2.q) null, (B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null), lVar, 48, 0, 65020);
            androidx.compose.ui.d dVarK2 = i0.k(aVar, j2.h.g(f), 0.0f, 2, (Object) null);
            lVar.s(1469903893);
            boolean zP = lVar.P(iVar) | lVar.r(p0Var);
            Object objN = lVar.N();
            if (zP || objN == l.a.a()) {
                objN = new Function0() { // from class: X80.M0
                    public final Object invoke() {
                        return e.f.j(iVar, p0Var);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            androidx.compose.ui.d dVarD = androidx.compose.foundation.b.d(dVarK2, false, (String) null, (T1.i) null, (Function0) objN, 7, (Object) null);
            I iB = androidx.compose.foundation.layout.t0.b(fVar.g(), aVar2.i(), lVar, 48);
            int iA3 = androidx.compose.runtime.j.a(lVar, 0);
            x xVarF2 = lVar.f();
            androidx.compose.ui.d dVarE2 = androidx.compose.ui.c.e(lVar, dVarD);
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
            z1.c(lVarA2, iB, aVar3.c());
            z1.c(lVarA2, xVarF2, aVar3.e());
            Function2 function2B2 = aVar3.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA3))) {
                lVarA2.H(Integer.valueOf(iA3));
                lVarA2.d(Integer.valueOf(iA3), function2B2);
            }
            z1.c(lVarA2, dVarE2, aVar3.d());
            w0 w0Var = w0.a;
            G.a(r0.a(dg0.a.a), (String) null, y0.s(aVar, j2.h.g(16)), kVar.a(lVar, i4).x(), lVar, 432, 0);
            A0.a(y0.x(aVar, j2.h.g(2)), lVar, 6);
            E0.b(R1.i.a(C0761g.u, lVar, 0), (androidx.compose.ui.d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, V.e(kVar.c(lVar, i4).b(), kVar.a(lVar, i4).x(), 0L, E.D.d(), (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, cVar.b(), (g2.q) null, (B) null, (g2.h) null, 0, 0, (g2.s) null, 16646138, (Object) null), lVar, 0, 0, 65534);
            lVar.i();
            A0.a(y0.i(aVar, j2.h.g(40)), lVar, 6);
            String strA2 = R1.i.a(C0761g.v, lVar, 0);
            String toAccount = available.getToAccount();
            String toAccountProfileUrl = available.getToAccountProfileUrl();
            lVar.s(1469946802);
            boolean zP2 = lVar.P(iVar) | lVar.r(function0);
            Object objN2 = lVar.N();
            if (zP2 || objN2 == l.a.a()) {
                objN2 = new Function0() { // from class: X80.N0
                    public final Object invoke() {
                        return e.f.l(iVar, function0);
                    }
                };
                lVar.H(objN2);
            }
            lVar.p();
            e.t(strA2, toAccount, toAccountProfileUrl, null, (Function0) objN2, lVar, 0, 8);
            A0.a(y0.i(aVar, j2.h.g(8)), lVar, 6);
            lVar.s(1469953588);
            if (!available.getIsKakaoForceDeactivated()) {
                String strA3 = R1.i.a(C0761g.w, lVar, 0);
                String fromAccount = available.getFromAccount();
                String fromAccountProfileUrl = available.getFromAccountProfileUrl();
                String strA4 = R1.i.a(C0761g.x, lVar, 0);
                lVar.s(1469966017);
                boolean zP3 = lVar.P(iVar) | lVar.r(p0Var2) | lVar.r(function02);
                Object objN3 = lVar.N();
                if (zP3 || objN3 == l.a.a()) {
                    objN3 = new Function0() { // from class: X80.O0
                        public final Object invoke() {
                            return e.f.m(iVar, function02, p0Var2);
                        }
                    };
                    lVar.H(objN3);
                }
                lVar.p();
                e.t(strA3, fromAccount, fromAccountProfileUrl, strA4, (Function0) objN3, lVar, 0, 0);
            }
            lVar.p();
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            i((k0) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ Function0<Unit> E;

        /* JADX INFO: compiled from: PayAccountSwitchingIntroScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
            public final /* synthetic */ Function0<Unit> C;
            public final /* synthetic */ Function0<Unit> D;
            public final /* synthetic */ Function0<Unit> E;

            public a(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
                this.C = function0;
                this.D = function02;
                this.E = function03;
            }

            public static final Unit j(final Function0 function0, final Function0 function02) {
                Gl0.k.a.b(400L, new Function0() { // from class: X80.S0
                    public final Object invoke() {
                        return e.g.a.k(function0, function02);
                    }
                });
                return Unit.a;
            }

            public static final Unit k(Function0 function0, Function0 function02) {
                function0.invoke();
                function02.invoke();
                return Unit.a;
            }

            public static final Unit l(final Function0 function0, final Function0 function02) {
                Gl0.k.a.b(400L, new Function0() { // from class: X80.T0
                    public final Object invoke() {
                        return e.g.a.m(function0, function02);
                    }
                });
                return Unit.a;
            }

            public static final Unit m(Function0 function0, Function0 function02) {
                function0.invoke();
                function02.invoke();
                return Unit.a;
            }

            public final void i(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
                Intrinsics.j(lVar, "$this$FitFloatingButton");
                if ((i & 17) == 16 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1891056677, i, -1, "com.kakaopay.account.sameci.switching.presentation.TalkGuideBottomSheet.<anonymous>.<anonymous> (PayAccountSwitchingIntroScreen.kt:534)");
                }
                final Function0<Unit> function0 = this.C;
                final Function0<Unit> function02 = this.D;
                final Function0<Unit> function03 = this.E;
                d.a aVar = androidx.compose.ui.d.z0;
                I iB = androidx.compose.foundation.layout.t0.b(androidx.compose.foundation.layout.f.a.g(), o1.c.a.l(), lVar2, 0);
                int iA = androidx.compose.runtime.j.a(lVar2, 0);
                x xVarF = lVar2.f();
                androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar2, aVar);
                g.a aVar2 = M1.g.c0;
                Function0 function0A = aVar2.a();
                if (lVar2.B() == null) {
                    androidx.compose.runtime.j.c();
                }
                lVar2.k();
                if (lVar2.z()) {
                    lVar2.T(function0A);
                } else {
                    lVar2.g();
                }
                l lVarA = z1.a(lVar2);
                z1.c(lVarA, iB, aVar2.c());
                z1.c(lVarA, xVarF, aVar2.e());
                Function2 function2B = aVar2.b();
                if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                    lVarA.H(Integer.valueOf(iA));
                    lVarA.d(Integer.valueOf(iA), function2B);
                }
                z1.c(lVarA, dVarE, aVar2.d());
                w0 w0Var = w0.a;
                androidx.compose.ui.d dVarD = v0.d(w0Var, aVar, 1.0f, false, 2, (Object) null);
                String strA = R1.i.a(C0761g.o0, lVar2, 0);
                q.a aVar3 = q.a.a;
                m.b bVar = m.b.a;
                lVar2.s(-1966512214);
                boolean zR = lVar2.r(function0) | lVar2.r(function02);
                Object objN = lVar2.N();
                if (zR || objN == l.a.a()) {
                    objN = new Function0() { // from class: X80.Q0
                        public final Object invoke() {
                            return e.g.a.j(function0, function02);
                        }
                    };
                    lVar2.H(objN);
                }
                lVar2.p();
                jg0.k.u(strA, (Function0) objN, dVarD, (String) null, false, 0, 0, false, 0, (n) null, (z0.I) null, false, aVar3, bVar, false, (V) null, lVar2, 0, 3456, 53240);
                A0.a(y0.x(aVar, j2.h.g(8)), lVar2, 6);
                androidx.compose.ui.d dVarD2 = v0.d(w0Var, aVar, 1.0f, false, 2, (Object) null);
                String strA2 = R1.i.a(C0761g.r0, lVar2, 0);
                q.c cVar = q.c.a;
                lVar2.s(-1966491892);
                boolean zR2 = lVar2.r(function0) | lVar2.r(function03);
                Object objN2 = lVar2.N();
                if (zR2 || objN2 == l.a.a()) {
                    objN2 = new Function0() { // from class: X80.R0
                        public final Object invoke() {
                            return e.g.a.l(function0, function03);
                        }
                    };
                    lVar2.H(objN2);
                }
                lVar2.p();
                jg0.k.u(strA2, (Function0) objN2, dVarD2, (String) null, false, 0, 0, false, 0, (n) null, (z0.I) null, false, cVar, bVar, false, (V) null, lVar2, 0, 3456, 53240);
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

        public g(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03) {
            this.C = function0;
            this.D = function02;
            this.E = function03;
        }

        public final void a(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
            Intrinsics.j(lVar, "$this$FitModalBottomSheet");
            if ((i & 17) == 16 && lVar2.c()) {
                lVar2.m();
                return;
            }
            if (o.L()) {
                o.U(-415244964, i, -1, "com.kakaopay.account.sameci.switching.presentation.TalkGuideBottomSheet.<anonymous> (PayAccountSwitchingIntroScreen.kt:533)");
            }
            kg0.d.c((androidx.compose.ui.d) null, (kg0.f) null, false, 0L, (kg0.a) null, (k0) null, j1.c.e(-1891056677, true, new a(this.C, this.D, this.E), lVar2, 54), lVar2, 1572864, 63);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public static final Unit A(p0 p0Var, M m) {
        Intrinsics.j(m, "it");
        p0Var.setValue(m);
        return Unit.a;
    }

    public static final Unit B(androidx.compose.ui.d dVar, int i, int i2, l lVar, int i3) {
        z(dVar, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0177  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void C(final com.kakaopay.account.sameci.switching.presentation.f.Available r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, kotlin.jvm.functions.Function0<kotlin.Unit> r33, Y80.i r34, androidx.compose.runtime.l r35, final int r36, final int r37) {
        /*
            Method dump skipped, instruction units count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.e.C(com.kakaopay.account.sameci.switching.presentation.f$a, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, Y80.i, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit D() {
        return Unit.a;
    }

    public static final p0 E() {
        return j1.j(Boolean.FALSE, (i1) null, 2, (Object) null);
    }

    public static final boolean F(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void G(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final Unit H(Y80.i iVar, Function0 function0) {
        if (iVar != null) {
            iVar.h();
        }
        function0.invoke();
        return Unit.a;
    }

    public static final Unit I(Y80.i iVar) {
        if (iVar != null) {
            iVar.d();
        }
        return Unit.a;
    }

    public static final Unit J(p0 p0Var) {
        G(p0Var, false);
        return Unit.a;
    }

    public static final Unit K(p0 p0Var) {
        Q(p0Var, false);
        return Unit.a;
    }

    public static final Unit L(f.Available available, Function0 function0, Function0 function02, Function0 function03, Y80.i iVar, int i, int i2, l lVar, int i3) {
        C(available, function0, function02, function03, iVar, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final Unit M() {
        return Unit.a;
    }

    public static final Unit N() {
        return Unit.a;
    }

    public static final p0 O() {
        return j1.j(Boolean.FALSE, (i1) null, 2, (Object) null);
    }

    public static final boolean P(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void Q(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0184  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void R(androidx.compose.ui.d r19, a1.k0 r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, final kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.l r24, final int r25, final int r26) {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.e.R(androidx.compose.ui.d, a1.k0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit S() {
        return Unit.a;
    }

    public static final Unit T() {
        return Unit.a;
    }

    public static final Unit U(androidx.compose.ui.d dVar, a1.k0 k0Var, Function0 function0, Function0 function02, Function0 function03, int i, int i2, l lVar, int i3) {
        R(dVar, k0Var, function0, function02, function03, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void t(final java.lang.String r26, final java.lang.String r27, final java.lang.String r28, java.lang.String r29, final kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.l r31, final int r32, final int r33) {
        /*
            Method dump skipped, instruction units count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kakaopay.account.sameci.switching.presentation.e.t(java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit u(final Function0 function0) {
        Gl0.k.a.b(400L, new Function0() { // from class: X80.x0
            public final Object invoke() {
                return e.v(function0);
            }
        });
        return Unit.a;
    }

    public static final Unit v(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    public static final Unit w(String str, String str2, String str3, String str4, Function0 function0, int i, int i2, l lVar, int i3) {
        t(str, str2, str3, str4, function0, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void x(androidx.compose.ui.d dVar, a1.k0 k0Var, final Function0<Unit> function0, l lVar, final int i, final int i2) {
        androidx.compose.ui.d dVar2;
        int i3;
        a1.k0 k0VarL;
        androidx.compose.ui.d dVar3;
        final androidx.compose.ui.d dVar4;
        final a1.k0 k0Var2;
        l lVarA = lVar.A(-679196919);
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
        if ((i & 48) == 0) {
            if ((i2 & 2) == 0) {
                k0VarL = k0Var;
                int i5 = lVarA.r(k0VarL) ? 32 : 16;
                i3 |= i5;
            } else {
                k0VarL = k0Var;
            }
            i3 |= i5;
        } else {
            k0VarL = k0Var;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= lVarA.P(function0) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            dVar4 = dVar2;
            k0Var2 = k0VarL;
        } else {
            lVarA.Q();
            if ((i & 1) == 0 || lVarA.n()) {
                dVar3 = i4 != 0 ? androidx.compose.ui.d.z0 : dVar2;
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                    k0VarL = T.l(true, (Function1) null, lVarA, 6, 2);
                }
            } else {
                lVarA.m();
                if ((i2 & 2) != 0) {
                    i3 &= -113;
                }
                dVar3 = dVar2;
            }
            lVarA.I();
            if (o.L()) {
                o.U(-679196919, i3, -1, "com.kakaopay.account.sameci.switching.presentation.KakaoAccountGuideBottomSheet (PayAccountSwitchingIntroScreen.kt:342)");
            }
            int i6 = i3 << 3;
            dVar4 = dVar3;
            k0Var2 = k0VarL;
            ig0.h.g(function0, dVar4, k0Var2, 0.0f, 0.0f, false, 0L, true, false, false, j1.c.e(37691382, true, new b(function0), lVarA, 54), com.kakaopay.account.sameci.switching.presentation.a.a.b(), lVarA, ((i3 >> 6) & 14) | 113442816 | (i6 & 112) | (i6 & 896), 54, 600);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: X80.p0
                public final Object invoke(Object obj, Object obj2) {
                    return e.y(dVar4, k0Var2, function0, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit y(androidx.compose.ui.d dVar, a1.k0 k0Var, Function0 function0, int i, int i2, l lVar, int i3) {
        x(dVar, k0Var, function0, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void z(androidx.compose.ui.d dVar, l lVar, final int i, final int i2) {
        androidx.compose.ui.d dVar2;
        int i3;
        final androidx.compose.ui.d dVar3;
        l lVar2;
        l lVarA = lVar.A(-324334884);
        int i4 = i2 & 1;
        if (i4 != 0) {
            i3 = i | 6;
            dVar2 = dVar;
        } else if ((i & 6) == 0) {
            dVar2 = dVar;
            i3 = i | (lVarA.r(dVar2) ? 4 : 2);
        } else {
            dVar2 = dVar;
            i3 = i;
        }
        if ((i3 & 3) == 2 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar3 = dVar2;
        } else {
            androidx.compose.ui.d dVar4 = i4 != 0 ? androidx.compose.ui.d.z0 : dVar2;
            if (o.L()) {
                o.U(-324334884, i3, -1, "com.kakaopay.account.sameci.switching.presentation.KakaoCsGuide (PayAccountSwitchingIntroScreen.kt:442)");
            }
            Context context = (Context) lVarA.F(AndroidCompositionLocals_androidKt.g());
            String strA = R1.i.a(C0761g.q, lVarA, 0);
            String strA2 = R1.i.a(C0761g.r, lVarA, 0);
            k kVar = k.a;
            int i5 = k.b;
            long jX = kVar.a(lVarA, i5).x();
            long jW = kVar.a(lVarA, i5).w();
            lVarA.s(1519581206);
            boolean zR = lVarA.r(strA) | lVarA.r(strA2);
            Object objN = lVarA.N();
            androidx.compose.ui.d dVar5 = dVar4;
            if (zR || objN == l.a.a()) {
                d.a aVar = new d.a(0, 1, (DefaultConstructorMarker) null);
                int iQ = aVar.q(new V1.D(jX, w.h(14), (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (V1.A) null, (x1.g) null, 65532, (DefaultConstructorMarker) null));
                try {
                    aVar.j(strA + " ");
                    Unit unit = Unit.a;
                    aVar.m(iQ);
                    aVar.o("PHONE_CLICK", "tel:" + strA2);
                    iQ = aVar.q(new V1.D(jW, w.h(14), (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (V1.A) null, (x1.g) null, 65532, (DefaultConstructorMarker) null));
                    try {
                        aVar.j(strA2);
                        aVar.m(iQ);
                        aVar.l();
                        objN = aVar.r();
                        lVarA.H(objN);
                    } finally {
                    }
                } finally {
                }
            }
            V1.d dVar6 = (V1.d) objN;
            lVarA.p();
            androidx.compose.ui.d dVarH = y0.h(androidx.compose.ui.d.z0, 0.0f, 1, (Object) null);
            I iB = androidx.compose.foundation.layout.t0.b(androidx.compose.foundation.layout.f.a.g(), o1.c.a.l(), lVarA, 48);
            int iA = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVarH);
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
            V vB = kVar.c(lVarA, i5).b();
            long jX2 = kVar.a(lVarA, i5).x();
            Bg0.c cVar = Bg0.c.a;
            E0.b("* ", (androidx.compose.ui.d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Function1) null, V.e(vB, jX2, 0L, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, cVar.b(), (g2.q) null, (B) null, (g2.h) null, 0, 0, (g2.s) null, 16646142, (Object) null), lVarA, 6, 0, 65534);
            lVarA.s(496968299);
            Object objN2 = lVarA.N();
            l.a aVar3 = l.a;
            if (objN2 == aVar3.a()) {
                objN2 = j1.j((Object) null, (i1) null, 2, (Object) null);
                lVarA.H(objN2);
            }
            final p0 p0Var = (p0) objN2;
            lVarA.p();
            V vE = V.e(kVar.c(lVarA, i5).b(), 0L, 0L, (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (t0) null, (x1.g) null, 0, 0, cVar.b(), (g2.q) null, (B) null, (g2.h) null, 0, 0, (g2.s) null, 16646143, (Object) null);
            Unit unit2 = Unit.a;
            lVarA.s(496979977);
            boolean zR2 = lVarA.r(dVar6) | lVarA.P(context);
            Object objN3 = lVarA.N();
            if (zR2 || objN3 == aVar3.a()) {
                objN3 = new c(p0Var, dVar6, context, null);
                lVarA.H(objN3);
            }
            lVarA.p();
            dVar3 = dVar5;
            androidx.compose.ui.d dVarD = O.d(dVar3, unit2, (Function2) objN3);
            lVarA.s(496976658);
            Object objN4 = lVarA.N();
            if (objN4 == aVar3.a()) {
                objN4 = new Function1() { // from class: X80.t0
                    public final Object invoke(Object obj) {
                        return e.A(p0Var, (M) obj);
                    }
                };
                lVarA.H(objN4);
            }
            lVarA.p();
            E0.c(dVar6, dVarD, 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (j) null, 0L, 0, false, 0, 0, (Map) null, (Function1) objN4, vE, lVarA, 0, 1572864, 65532);
            lVar2 = lVarA;
            lVar2.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: X80.u0
                public final Object invoke(Object obj, Object obj2) {
                    return e.B(dVar3, i, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
