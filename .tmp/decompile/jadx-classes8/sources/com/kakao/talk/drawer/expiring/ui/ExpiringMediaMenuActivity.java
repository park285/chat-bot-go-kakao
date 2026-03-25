package com.kakao.talk.drawer.expiring.ui;

import K1.I;
import M1.g;
import Uf.q0;
import V1.V;
import Xf.P;
import Yf.r;
import Zf.x0;
import a1.E0;
import a2.A;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.compose.foundation.layout.A0;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.I0;
import androidx.compose.foundation.layout.J0;
import androidx.compose.foundation.layout.L0;
import androidx.compose.foundation.layout.N0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.layout.v0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.B;
import androidx.lifecycle.C;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s;
import au.EnumC1709a;
import com.kakao.talk.activity.i;
import com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity;
import com.kakao.talk.widget.compose.viewinterop.ProfileKt;
import dagger.android.DispatchingAndroidInjector;
import g2.q;
import g2.t;
import iq.EnumC2825b;
import j2.w;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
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
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import o1.c;
import ry0.C1155g;
import ry0.C2566d;
import ry0.C2635Z;
import ry0.C3093Z;
import ry0.ExpiringMediaMenuUiState;
import ry0.M;
import ry0.O;
import v1.C2950f0;
import v1.C2986z;
import v1.InterfaceC2952g0;
import v1.InterfaceC2954h0;

/* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u0000 =2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001>B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0010\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\b0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001f\u001a\u00020\b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 R\u001a\u0010&\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R(\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00130'8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u00106\u001a\u00020/8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001b\u0010<\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;¨\u0006A²\u0006\u000e\u0010\f\u001a\u0004\u0018\u00010\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u00020?8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaMenuActivity;", "Lcom/kakao/talk/activity/d;", "LWv0/b;", "Lcom/kakao/talk/activity/i;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lgu/c;", "uiState", "Lkotlin/Function1;", "Lau/a;", "onClickDebugOption", "h5", "(Lgu/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;I)V", "Ldagger/android/a;", "", "u", "()Ldagger/android/a;", "option", "p5", "(Lau/a;)V", "Landroidx/compose/ui/d;", "modifier", "e5", "(Landroidx/compose/ui/d;Lgu/c;Landroidx/compose/runtime/l;I)V", "", "text", "b5", "(Landroidx/compose/ui/d;Ljava/lang/String;Landroidx/compose/runtime/l;II)V", "Lcom/kakao/talk/activity/i$a;", "L", "Lcom/kakao/talk/activity/i$a;", "t3", "()Lcom/kakao/talk/activity/i$a;", "themeApplyType", "Ldagger/android/DispatchingAndroidInjector;", "M", "Ldagger/android/DispatchingAndroidInjector;", "m5", "()Ldagger/android/DispatchingAndroidInjector;", "setAndroidInjector", "(Ldagger/android/DispatchingAndroidInjector;)V", "androidInjector", "Landroidx/lifecycle/l0$c;", "N", "Landroidx/lifecycle/l0$c;", "o5", "()Landroidx/lifecycle/l0$c;", "setViewModelFactory", "(Landroidx/lifecycle/l0$c;)V", "viewModelFactory", "Lgu/d;", "O", "Lkotlin/Lazy;", "n5", "()Lgu/d;", "viewModel", "P", "a", "", "enableAlert", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class ExpiringMediaMenuActivity extends com.kakao.talk.activity.d implements Wv0.b, com.kakao.talk.activity.i {

    /* JADX INFO: renamed from: P, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int Q = 8;

    /* JADX INFO: renamed from: M, reason: from kotlin metadata */
    public DispatchingAndroidInjector<Object> androidInjector;

    /* JADX INFO: renamed from: N, reason: from kotlin metadata */
    public l0.c viewModelFactory;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    public final i.a themeApplyType = i.a.DARK;

    /* JADX INFO: renamed from: O, reason: from kotlin metadata */
    public final Lazy viewModel = new k0(Reflection.c(C2566d.class), new m(this), new Function0() { // from class: au.F
        public final Object invoke() {
            return ExpiringMediaMenuActivity.q5(this.C);
        }
    }, new n(null, this));

    /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/kakao/talk/drawer/expiring/ui/ExpiringMediaMenuActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "a", "(Landroid/content/Context;)Landroid/content/Intent;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context) {
            Intrinsics.j(context, "context");
            return new Intent(context, (Class<?>) ExpiringMediaMenuActivity.class);
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function2<androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ ExpiringMediaMenuUiState D;
        public final /* synthetic */ Function1<EnumC1709a, Unit> E;

        /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<v0, androidx.compose.runtime.l, Integer, Unit> {
            public final /* synthetic */ ExpiringMediaMenuUiState C;
            public final /* synthetic */ Function1<EnumC1709a, Unit> D;

            /* JADX WARN: Multi-variable type inference failed */
            public a(ExpiringMediaMenuUiState expiringMediaMenuUiState, Function1<? super EnumC1709a, Unit> function1) {
                this.C = expiringMediaMenuUiState;
                this.D = function1;
            }

            private static final boolean c(u1<Boolean> u1Var) {
                return ((Boolean) u1Var.getValue()).booleanValue();
            }

            public static final Unit d() {
                C2635Z.Companion.d0(C2635Z.INSTANCE, false, null, 3, null);
                return Unit.a;
            }

            public final void b(v0 v0Var, androidx.compose.runtime.l lVar, int i) {
                androidx.compose.runtime.l lVar2;
                u1 u1VarB;
                Intrinsics.j(v0Var, "$this$TdAppBar");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-732851439, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.ExpiringMediaMenuScreen.<anonymous>.<anonymous> (ExpiringMediaMenuActivity.kt:183)");
                }
                ExpiringMediaMenuUiState expiringMediaMenuUiState = this.C;
                uy0.g<Boolean> gVarA = expiringMediaMenuUiState != null ? expiringMediaMenuUiState.a() : null;
                lVar.s(1648642751);
                if (gVarA == null) {
                    u1VarB = null;
                    lVar2 = lVar;
                } else {
                    lVar2 = lVar;
                    u1VarB = J3.a.b(gVarA, Boolean.TRUE, (B) null, (s.b) null, (CoroutineContext) null, lVar2, 48, 14);
                }
                lVar2.p();
                lVar2.s(1648642134);
                if (u1VarB == null) {
                    lVar2.s(1648644831);
                    Object objN = lVar2.N();
                    if (objN == androidx.compose.runtime.l.a.a()) {
                        objN = j1.j(Boolean.TRUE, (i1) null, 2, (Object) null);
                        lVar2.H(objN);
                    }
                    u1VarB = (p0) objN;
                    lVar2.p();
                }
                lVar2.p();
                androidx.compose.ui.d dVarK = i0.k(androidx.compose.ui.d.z0, 0.0f, j2.h.g(16), 1, (Object) null);
                I iB = t0.b(androidx.compose.foundation.layout.f.a.o(j2.h.g(8)), o1.c.a.i(), lVar2, 54);
                int iA = androidx.compose.runtime.j.a(lVar2, 0);
                x xVarF = lVar2.f();
                androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar2, dVarK);
                g.a aVar = M1.g.c0;
                Function0 function0A = aVar.a();
                if (lVar2.B() == null) {
                    androidx.compose.runtime.j.c();
                }
                lVar2.k();
                if (lVar2.z()) {
                    lVar2.T(function0A);
                } else {
                    lVar2.g();
                }
                androidx.compose.runtime.l lVarA = z1.a(lVar2);
                z1.c(lVarA, iB, aVar.c());
                z1.c(lVarA, xVarF, aVar.e());
                Function2 function2B = aVar.b();
                if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                    lVarA.H(Integer.valueOf(iA));
                    lVarA.d(Integer.valueOf(iA), function2B);
                }
                z1.c(lVarA, dVarE, aVar.d());
                w0 w0Var = w0.a;
                lVar2.s(722932689);
                lVar2.p();
                boolean zC = c(u1VarB);
                lVar2.s(722938249);
                Object objN2 = lVar2.N();
                if (objN2 == androidx.compose.runtime.l.a.a()) {
                    objN2 = new Function0() { // from class: au.L
                        public final Object invoke() {
                            return ExpiringMediaMenuActivity.b.a.d();
                        }
                    };
                    lVar2.H(objN2);
                }
                lVar2.p();
                r.l(zC, (Function0) objN2, lVar2, 48);
                lVar2.i();
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                b((v0) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public b(ExpiringMediaMenuUiState expiringMediaMenuUiState, Function1<? super EnumC1709a, Unit> function1) {
            this.D = expiringMediaMenuUiState;
            this.E = function1;
        }

        public static final Unit c(ExpiringMediaMenuActivity expiringMediaMenuActivity) {
            expiringMediaMenuActivity.finish();
            return Unit.a;
        }

        public final void b(androidx.compose.runtime.l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1191289039, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.ExpiringMediaMenuScreen.<anonymous> (ExpiringMediaMenuActivity.kt:176)");
            }
            long jF = a1.e.a.c(lVar, a1.e.b).f();
            d.a aVar = androidx.compose.ui.d.z0;
            G0 g0E = N0.e(G0.a, lVar, 6);
            L0.a aVar2 = L0.a;
            androidx.compose.ui.d dVarD = J0.d(aVar, I0.i(g0E, L0.l(aVar2.g(), aVar2.f())));
            lVar.s(-1342086837);
            boolean zP = lVar.P(ExpiringMediaMenuActivity.this);
            final ExpiringMediaMenuActivity expiringMediaMenuActivity = ExpiringMediaMenuActivity.this;
            Object objN = lVar.N();
            if (zP || objN == androidx.compose.runtime.l.a.a()) {
                objN = new Function0() { // from class: au.K
                    public final Object invoke() {
                        return ExpiringMediaMenuActivity.b.c(expiringMediaMenuActivity);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            C2986z.p(dVarD, null, null, false, null, null, null, null, null, 0, 0L, null, (Function0) objN, null, j1.c.e(-732851439, true, new a(this.D, this.E), lVar, 54), false, v1.I.k(jF), lVar, 0, 24576, 45054);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function3<androidx.compose.foundation.layout.k0, androidx.compose.runtime.l, Integer, Unit> {
        public final /* synthetic */ ExpiringMediaMenuUiState D;

        public c(ExpiringMediaMenuUiState expiringMediaMenuUiState) {
            this.D = expiringMediaMenuUiState;
        }

        public final void a(androidx.compose.foundation.layout.k0 k0Var, androidx.compose.runtime.l lVar, int i) {
            Intrinsics.j(k0Var, "it");
            if ((i & 6) == 0) {
                i |= lVar.r(k0Var) ? 4 : 2;
            }
            if ((i & 19) == 18 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-711930494, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.ExpiringMediaMenuScreen.<anonymous> (ExpiringMediaMenuActivity.kt:201)");
            }
            ExpiringMediaMenuActivity.this.e5(y0.f(androidx.compose.foundation.e.f(i0.j(i0.h(androidx.compose.ui.d.z0, k0Var), j2.h.g(13), j2.h.g(20)), androidx.compose.foundation.e.c(0, lVar, 0, 1), false, (D0.o) null, false, 14, (Object) null), 0.0f, 1, (Object) null), this.D, lVar, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.k0) obj, (androidx.compose.runtime.l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[EnumC1709a.values().length];
            try {
                iArr[EnumC1709a.BadgeN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1709a.NotifyExpiringMedia.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC1709a.ClearCollectTime.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC1709a.ClearNotificationTime.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC1709a.ShowInfo.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC1709a.TargetUser.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC1709a.UnTargetUser.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC1709a.CollectLog.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC1709a.DeleteAllAlarmLog.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC1709a.DeletePreference.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$handleDebugActions$1", f = "ExpiringMediaMenuActivity.kt", l = {116}, m = "invokeSuspend")
    public static final class e extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1155g c1155g = C1155g.C;
                this.C = 1;
                if (c1155g.H(0L, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$handleDebugActions$2", f = "ExpiringMediaMenuActivity.kt", l = {119}, m = "invokeSuspend")
    public static final class f extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1155g c1155g = C1155g.C;
                this.C = 1;
                if (c1155g.J(0L, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$handleDebugActions$3", f = "ExpiringMediaMenuActivity.kt", l = {122}, m = "invokeSuspend")
    public static final class g extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public g(Continuation<? super g> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1155g c1155g = C1155g.C;
                this.C = 1;
                if (c1155g.G(true, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$handleDebugActions$4", f = "ExpiringMediaMenuActivity.kt", l = {126}, m = "invokeSuspend")
    public static final class h extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public h(Continuation<? super h> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1155g c1155g = C1155g.C;
                this.C = 1;
                if (c1155g.A(true, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$handleDebugActions$5", f = "ExpiringMediaMenuActivity.kt", l = {130}, m = "invokeSuspend")
    public static final class i extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public i(Continuation<? super i> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                C1155g c1155g = C1155g.C;
                this.C = 1;
                if (c1155g.A(false, this) == objF) {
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

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$handleDebugActions$6", f = "ExpiringMediaMenuActivity.kt", l = {}, m = "invokeSuspend")
    public static final class j extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public j(Continuation<? super j> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return ExpiringMediaMenuActivity.this.new j(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            rx0.a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            try {
                Object objNewInstance = Class.forName("com.kakao.talk.drawer.expiring.ExpiringLogViewer").getDeclaredConstructor(null).newInstance(null);
                Intrinsics.h(objNewInstance, "null cannot be cast to non-null type androidx.fragment.app.DialogFragment");
                ((androidx.fragment.app.l) objNewInstance).show(ExpiringMediaMenuActivity.this.getSupportFragmentManager(), "ExpiringLogViewer");
            } catch (Exception unused) {
            }
            return Unit.a;
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$handleDebugActions$7", f = "ExpiringMediaMenuActivity.kt", l = {151, 152}, m = "invokeSuspend")
    public static final class k extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;

        public k(Continuation<? super k> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new k(continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (r5.a(r4) == r0) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
            /*
                r4 = this;
                java.lang.Object r0 = rx0.a.f()
                int r1 = r4.C
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.b(r5)
                goto L43
            L12:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L1a:
                kotlin.ResultKt.b(r5)
                goto L30
            L1e:
                kotlin.ResultKt.b(r5)
                Vt.g r5 = ry0.C1155g.C
                java.util.Set r1 = kotlin.collections.A.e()
                r4.C = r3
                java.lang.Object r5 = r5.y(r1, r4)
                if (r5 != r0) goto L30
                goto L42
            L30:
                com.kakao.talk.database.SecondaryDatabase$a r5 = com.kakao.talk.database.SecondaryDatabase.INSTANCE
                com.kakao.talk.database.SecondaryDatabase r5 = r5.c()
                as.O r5 = r5.X()
                r4.C = r2
                java.lang.Object r4 = r5.a(r4)
                if (r4 != r0) goto L43
            L42:
                return r0
            L43:
                kotlin.Unit r4 = kotlin.Unit.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.k.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        public final Object invoke(M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class l implements Function2<androidx.compose.runtime.l, Integer, Unit> {

        /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<androidx.compose.runtime.l, Integer, Unit> {
            public final /* synthetic */ ExpiringMediaMenuActivity C;

            /* JADX INFO: renamed from: com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExpiringMediaMenuActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0318a extends FunctionReferenceImpl implements Function1<EnumC1709a, Unit> {
                public C0318a(Object obj) {
                    super(1, obj, ExpiringMediaMenuActivity.class, "handleDebugActions", "handleDebugActions(Lcom/kakao/talk/drawer/expiring/ui/DebugOption;)V", 0);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final void a(EnumC1709a enumC1709a) throws NoWhenBranchMatchedException {
                    Intrinsics.j(enumC1709a, "p0");
                    ((ExpiringMediaMenuActivity) ((CallableReference) this).receiver).p5(enumC1709a);
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public /* bridge */ /* synthetic */ Object invoke(Object obj) throws NoWhenBranchMatchedException {
                    a((EnumC1709a) obj);
                    return Unit.a;
                }
            }

            public a(ExpiringMediaMenuActivity expiringMediaMenuActivity) {
                this.C = expiringMediaMenuActivity;
            }

            public static final ExpiringMediaMenuUiState b(u1<ExpiringMediaMenuUiState> u1Var) {
                return (ExpiringMediaMenuUiState) u1Var.getValue();
            }

            public final void a(androidx.compose.runtime.l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-531988594, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.onCreate.<anonymous>.<anonymous> (ExpiringMediaMenuActivity.kt:98)");
                }
                u1 u1VarC = J3.a.c(this.C.n5().getUiState(), (B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7);
                ExpiringMediaMenuActivity expiringMediaMenuActivity = this.C;
                ExpiringMediaMenuUiState expiringMediaMenuUiStateB = b(u1VarC);
                ExpiringMediaMenuActivity expiringMediaMenuActivity2 = this.C;
                lVar.s(-1973229504);
                boolean zP = lVar.P(expiringMediaMenuActivity2);
                Object objN = lVar.N();
                if (zP || objN == androidx.compose.runtime.l.a.a()) {
                    objN = new C0318a(expiringMediaMenuActivity2);
                    lVar.H(objN);
                }
                lVar.p();
                expiringMediaMenuActivity.h5(expiringMediaMenuUiStateB, (Function1) ((KFunction) objN), lVar, 0);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        public l() {
        }

        public final void a(androidx.compose.runtime.l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1021902305, i, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.onCreate.<anonymous> (ExpiringMediaMenuActivity.kt:97)");
            }
            a1.m.n(null, j1.c.e(-531988594, true, new a(ExpiringMediaMenuActivity.this), lVar, 54), lVar, 48, 1);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((androidx.compose.runtime.l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class m extends Lambda implements Function0<m0> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m49invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class n extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m50invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    public static final Unit c5(ExpiringMediaMenuActivity expiringMediaMenuActivity, androidx.compose.ui.d dVar, String str, int i2, int i3, androidx.compose.runtime.l lVar, int i4) {
        expiringMediaMenuActivity.b5(dVar, str, lVar, androidx.compose.runtime.G0.a(i2 | 1), i3);
        return Unit.a;
    }

    public static final Unit d5() {
        return Unit.a;
    }

    public static final Unit f5(q0 q0Var) {
        Intrinsics.j(q0Var, "it");
        return Unit.a;
    }

    public static final Unit g5(ExpiringMediaMenuActivity expiringMediaMenuActivity, androidx.compose.ui.d dVar, ExpiringMediaMenuUiState expiringMediaMenuUiState, int i2, androidx.compose.runtime.l lVar, int i3) {
        expiringMediaMenuActivity.e5(dVar, expiringMediaMenuUiState, lVar, androidx.compose.runtime.G0.a(i2 | 1));
        return Unit.a;
    }

    public static final Unit i5(ExpiringMediaMenuActivity expiringMediaMenuActivity, ExpiringMediaMenuUiState expiringMediaMenuUiState, Function1 function1, int i2, androidx.compose.runtime.l lVar, int i3) {
        expiringMediaMenuActivity.h5(expiringMediaMenuUiState, function1, lVar, androidx.compose.runtime.G0.a(i2 | 1));
        return Unit.a;
    }

    public static final l0.c q5(ExpiringMediaMenuActivity expiringMediaMenuActivity) {
        return expiringMediaMenuActivity.o5();
    }

    public final void b5(androidx.compose.ui.d dVar, final String str, androidx.compose.runtime.l lVar, final int i2, final int i3) {
        androidx.compose.ui.d dVar2;
        int i4;
        androidx.compose.runtime.l lVar2;
        final androidx.compose.ui.d dVar3;
        androidx.compose.runtime.l lVarA = lVar.A(-698161902);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
            dVar2 = dVar;
        } else if ((i2 & 6) == 0) {
            dVar2 = dVar;
            i4 = i2 | (lVarA.r(dVar2) ? 4 : 2);
        } else {
            dVar2 = dVar;
            i4 = i2;
        }
        if ((i3 & 2) != 0) {
            i4 |= 48;
        } else if ((i2 & 48) == 0) {
            i4 |= lVarA.r(str) ? 32 : 16;
        }
        if ((i4 & 19) == 18 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
            dVar3 = dVar2;
        } else {
            androidx.compose.ui.d dVar4 = i5 != 0 ? androidx.compose.ui.d.z0 : dVar2;
            if (o.L()) {
                o.U(-698161902, i4, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.ChatRoomSideExpiringProfile (ExpiringMediaMenuActivity.kt:269)");
            }
            androidx.compose.ui.d dVarA = s1.f.a(y0.h(dVar4, 0.0f, 1, (Object) null), L0.g.c(j2.h.g(12)));
            lVarA.s(-1568262126);
            Object objN = lVarA.N();
            if (objN == androidx.compose.runtime.l.a.a()) {
                objN = new Function0() { // from class: au.I
                    public final Object invoke() {
                        return ExpiringMediaMenuActivity.d5();
                    }
                };
                lVarA.H(objN);
            }
            lVarA.p();
            androidx.compose.ui.d dVarJ = i0.j(androidx.compose.foundation.b.d(dVarA, false, (String) null, (T1.i) null, (Function0) objN, 7, (Object) null), j2.h.g(14), j2.h.g(3));
            I iB = t0.b(androidx.compose.foundation.layout.f.a.g(), o1.c.a.i(), lVarA, 48);
            int iA = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVarJ);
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
            z1.c(lVarA2, iB, aVar.c());
            z1.c(lVarA2, xVarF, aVar.e());
            Function2 function2B = aVar.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar.d());
            w0 w0Var = w0.a;
            d.a aVar2 = androidx.compose.ui.d.z0;
            ProfileKt.Profile(2131231953, y0.s(aVar2, j2.h.g(38)), lVarA, 54, 0);
            A0.a(y0.x(aVar2, j2.h.g(10)), lVarA, 6);
            lVar2 = lVarA;
            E0.b(str, (androidx.compose.ui.d) null, 0L, 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (g2.j) null, 0L, t.a.b(), false, 1, 0, (Function1) null, ((V) lVarA.F(E0.d())).M(new V(a1.e.a.c(lVarA, a1.e.b).y(), w.h(16), (E) null, (z) null, (A) null, (p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (g2.k) null, (v1.t0) null, (x1.g) null, 0, 0, 0L, (q) null, (V1.B) null, (g2.h) null, 0, 0, (g2.s) null, 16777212, (DefaultConstructorMarker) null)), lVar2, (i4 >> 3) & 14, 3120, 55294);
            lVar2.i();
            if (o.L()) {
                o.T();
            }
            dVar3 = dVar4;
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: au.J
                public final Object invoke(Object obj, Object obj2) {
                    return ExpiringMediaMenuActivity.c5(this.C, dVar3, str, i2, i3, (androidx.compose.runtime.l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void e5(final androidx.compose.ui.d dVar, final ExpiringMediaMenuUiState expiringMediaMenuUiState, androidx.compose.runtime.l lVar, final int i2) {
        int i3;
        androidx.compose.runtime.l lVarA = lVar.A(895432450);
        if ((i2 & 6) == 0) {
            i3 = (lVarA.r(dVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= lVarA.P(expiringMediaMenuUiState) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= lVarA.P(this) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 147) == 146 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(895432450, i3, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.ExpiringMediaMenuContent (ExpiringMediaMenuActivity.kt:217)");
            }
            c.a aVar = o1.c.a;
            c.b bVarG = aVar.g();
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.f.a;
            I iA = androidx.compose.foundation.layout.q.a(fVar.h(), bVarG, lVarA, 48);
            int iA2 = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF = lVarA.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVarA, dVar);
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
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.a;
            d.a aVar3 = androidx.compose.ui.d.z0;
            ProfileKt.Profile(2131231953, y0.s(aVar3, j2.h.g(80)), lVarA, 54, 0);
            A0.a(y0.i(aVar3, j2.h.g(13)), lVarA, 6);
            String expiringTitle = expiringMediaMenuUiState != null ? expiringMediaMenuUiState.getExpiringTitle() : null;
            if (expiringTitle == null) {
                expiringTitle = "";
            }
            a1.e eVar = a1.e.a;
            int i4 = a1.e.b;
            E0.b(expiringTitle, (androidx.compose.ui.d) null, eVar.c(lVarA, i4).y(), w.h(20), (z) null, E.D.a(), (p) null, 0L, (g2.k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, (V) null, lVarA, 199680, 0, 131026);
            lVarA = lVarA;
            A0.a(y0.i(aVar3, j2.h.g(26)), lVarA, 6);
            float f2 = 12;
            androidx.compose.ui.d dVarH = y0.h(s1.f.a(i0.k(androidx.compose.foundation.a.c(aVar3, eVar.c(lVarA, i4).D(), L0.g.c(j2.h.g(f2))), 0.0f, j2.h.g(10), 1, (Object) null), L0.g.c(j2.h.g(f2))), 0.0f, 1, (Object) null);
            I iA3 = androidx.compose.foundation.layout.q.a(fVar.h(), aVar.k(), lVarA, 0);
            int iA4 = androidx.compose.runtime.j.a(lVarA, 0);
            x xVarF2 = lVarA.f();
            androidx.compose.ui.d dVarE2 = androidx.compose.ui.c.e(lVarA, dVarH);
            Function0 function0A2 = aVar2.a();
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
            z1.c(lVarA3, iA3, aVar2.c());
            z1.c(lVarA3, xVarF2, aVar2.e());
            Function2 function2B2 = aVar2.b();
            if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA4))) {
                lVarA3.H(Integer.valueOf(iA4));
                lVarA3.d(Integer.valueOf(iA4), function2B2);
            }
            z1.c(lVarA3, dVarE2, aVar2.d());
            x0.z(Zf.I0.MIDDLE, false, 1, (Function2) null, lVarA, 438, 8);
            if (expiringMediaMenuUiState == null) {
                lVarA.s(-572119790);
                C2950f0.b(InterfaceC2952g0.b.a, InterfaceC2954h0.a.a, null, 0.0f, lVarA, 54, 12);
                lVarA.p();
            } else {
                lVarA.s(-571904557);
                Zf.I0 i0 = Zf.I0.ONE;
                P myProfile = expiringMediaMenuUiState.getMyProfile();
                lVarA.s(1228482822);
                Object objN = lVarA.N();
                if (objN == androidx.compose.runtime.l.a.a()) {
                    objN = new Function1() { // from class: au.G
                        public final Object invoke(Object obj) {
                            return ExpiringMediaMenuActivity.f5((q0) obj);
                        }
                    };
                    lVarA.H(objN);
                }
                lVarA.p();
                x0.N(i0, myProfile, (List) null, (Function1) objN, lVarA, 3078, 4);
                A0.a(y0.i(aVar3, j2.h.g(3)), lVarA, 6);
                String expiringTitle2 = expiringMediaMenuUiState.getExpiringTitle();
                b5(null, expiringTitle2 == null ? "" : expiringTitle2, lVarA, i3 & 896, 1);
                lVarA.p();
            }
            lVarA.i();
            lVarA.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: au.H
                public final Object invoke(Object obj, Object obj2) {
                    return ExpiringMediaMenuActivity.g5(this.C, dVar, expiringMediaMenuUiState, i2, (androidx.compose.runtime.l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final void h5(final ExpiringMediaMenuUiState expiringMediaMenuUiState, final Function1<? super EnumC1709a, Unit> function1, androidx.compose.runtime.l lVar, final int i2) {
        int i3;
        androidx.compose.runtime.l lVar2;
        Intrinsics.j(function1, "onClickDebugOption");
        androidx.compose.runtime.l lVarA = lVar.A(868322495);
        if ((i2 & 6) == 0) {
            i3 = (lVarA.P(expiringMediaMenuUiState) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= lVarA.P(function1) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= lVarA.P(this) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i3 & 147) == 146 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(868322495, i3, -1, "com.kakao.talk.drawer.expiring.ui.ExpiringMediaMenuActivity.ExpiringMediaMenuScreen (ExpiringMediaMenuActivity.kt:168)");
            }
            d.a aVar = androidx.compose.ui.d.z0;
            long jF = a1.e.a.c(lVarA, a1.e.b).f();
            G0.a aVar2 = G0.a;
            G0 g0J = I0.j(N0.g(aVar2, lVarA, 6), N0.b(aVar2, lVarA, 6));
            L0.a aVar3 = L0.a;
            lVar2 = lVarA;
            j2.d.b(aVar, j1.c.e(1191289039, true, new b(expiringMediaMenuUiState, function1), lVarA, 54), null, null, null, 0, jF, 0L, I0.i(g0J, L0.l(aVar3.f(), aVar3.e())), null, j1.c.e(-711930494, true, new c(expiringMediaMenuUiState), lVarA, 54), lVar2, 54, 6, 700);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: au.E
                public final Object invoke(Object obj, Object obj2) {
                    return ExpiringMediaMenuActivity.i5(this.C, expiringMediaMenuUiState, function1, i2, (androidx.compose.runtime.l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final DispatchingAndroidInjector<Object> m5() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.androidInjector;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.B("androidInjector");
        return null;
    }

    public final C2566d n5() {
        return (C2566d) this.viewModel.getValue();
    }

    public final l0.c o5() {
        l0.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.B("viewModelFactory");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        Wv0.a.a(this);
        super.onCreate(savedInstanceState);
        o.e.b(this, (androidx.compose.runtime.q) null, j1.c.c(-1021902305, true, new l()), 1, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Multi-variable type inference failed */
    public final void p5(EnumC1709a option) throws NoWhenBranchMatchedException {
        switch (d.a[option.ordinal()]) {
            case 1:
                n5().e2();
                Unit unit = Unit.a;
                break;
            case 2:
                Context applicationContext = getApplicationContext();
                Intrinsics.i(applicationContext, "getApplicationContext(...)");
                com.kakao.talk.notification.a.q(applicationContext);
                Unit unit2 = Unit.a;
                break;
            case 3:
                ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new e(null), 3, (Object) null);
                break;
            case 4:
                ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new f(null), 3, (Object) null);
                break;
            case 5:
                ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new g(null), 3, (Object) null);
                break;
            case 6:
                ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new h(null), 3, (Object) null);
                break;
            case 7:
                ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new i(null), 3, (Object) null);
                break;
            case 8:
                ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new j(null), 3, (Object) null);
                break;
            case 9:
                n5().d2();
                Unit unit3 = Unit.a;
                break;
            case 10:
                ry0.i.d(C.a(this), (CoroutineContext) null, (O) null, new k(null), 3, (Object) null);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        if (option.getMessage() != null) {
            C3093Z.h(option.getMessage(), 0, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: t3, reason: from getter */
    public i.a getThemeApplyType() {
        return this.themeApplyType;
    }

    public dagger.android.a<Object> u() {
        return m5();
    }
}
