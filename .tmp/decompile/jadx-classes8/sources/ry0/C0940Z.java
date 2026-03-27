package ry0;

import Fg0.m0;
import K1.k;
import M1.g;
import O80.SameCiAccountAuthRequestEntity;
import Qf0.t;
import R1.i;
import Z80.n;
import a1.E0;
import a2.E;
import a2.p;
import a2.z;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.e;
import androidx.compose.foundation.layout.K0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.A;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j;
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
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeItemEntity;
import com.kakaopay.fit.compose.module.bottomsheet.internal.q0;
import iq.EnumC2825b;
import j2.h;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.u;
import rx0.a;
import ry0.C0761g;
import ry0.C0771q;
import ry0.C0940Z;
import ry0.C1578a;
import v1.J;
import z0.I;

/* JADX INFO: renamed from: Q80.Z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiRegisterImpossibleScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001aM\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0019²\u0006\u000e\u0010\u0015\u001a\u00020\u00148\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0018\u001a\u00020\u00168\n@\nX\u008a\u008e\u0002"}, d2 = {"LJ80/q;", "viewModel", "Landroid/content/Intent;", "authIntent", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameCiAccountMeEntity", "Lkotlin/Function0;", "", "navigateToAnotherAccountNonMasking", "v", "(LJ80/q;Landroid/content/Intent;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "LZ80/n;", "tracker", "onClickNavigation", "onClickAuthRequest", "J", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;LZ80/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "onClickBottomSheetShow", "F", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;LZ80/n;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "", "authTransactionId", "", "bottomSheetIsShow", "kakaoTalkGuideBottomSheetIsShow", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0940Z {

    /* JADX INFO: renamed from: Q80.Z$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiRegisterImpossibleScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleScreenKt$SameCiRegisterImpossibleScreen$3$1", f = "SameCiRegisterImpossibleScreen.kt", l = {180}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ n E;

        /* JADX INFO: renamed from: Q80.Z$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiRegisterImpossibleScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleScreenKt$SameCiRegisterImpossibleScreen$3$1$1", f = "SameCiRegisterImpossibleScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0121a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ n D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0121a(n nVar, Continuation<? super C0121a> continuation) {
                super(2, continuation);
                this.D = nVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0121a(this.D, continuation);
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
        public M(s sVar, n nVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = nVar;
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
                C0121a c0121a = new C0121a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0121a, this) == objF) {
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

    /* JADX INFO: renamed from: Q80.Z$b */
    /* JADX INFO: compiled from: SameCiRegisterImpossibleScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public final /* synthetic */ n C;
        public final /* synthetic */ Function0<Unit> D;

        public b(n nVar, Function0<Unit> function0) {
            this.C = nVar;
            this.D = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1749121046, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleScreen.<anonymous> (SameCiRegisterImpossibleScreen.kt:186)");
            }
            u.d(this.C, false, true, null, this.D, lVar, 384, 10);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: Q80.Z$c */
    /* JADX INFO: compiled from: SameCiRegisterImpossibleScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function2<l, Integer, Unit> {
        public final /* synthetic */ n C;
        public final /* synthetic */ Function0<Unit> D;

        public c(n nVar, Function0<Unit> function0) {
            this.C = nVar;
            this.D = function0;
        }

        public static final Unit c(n nVar, Function0 function0) {
            nVar.p();
            function0.invoke();
            return Unit.a;
        }

        public final void b(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1807103319, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleScreen.<anonymous> (SameCiRegisterImpossibleScreen.kt:244)");
            }
            androidx.compose.ui.d dVarB = K0.b(i0.i(y0.h(androidx.compose.ui.d.z0, 0.0f, 1, (Object) null), h.g(16)));
            String strA = i.a(C0761g.l0, lVar, 0);
            t.f fVar = new t.f((t.d) null, 1, (DefaultConstructorMarker) null);
            lVar.s(-1232388549);
            boolean zR = lVar.r(this.C) | lVar.r(this.D);
            final n nVar = this.C;
            final Function0<Unit> function0 = this.D;
            Object objN = lVar.N();
            if (zR || objN == l.a.a()) {
                objN = new Function0() { // from class: Q80.a0
                    public final Object invoke() {
                        return C0940Z.c.c(nVar, function0);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            Qf0.l.y((Function0) objN, fVar, dVarB, (String) null, (F0.n) null, (I) null, (z1.b) null, strA, 0, false, false, lVar, 0, 0, 1912);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: Q80.Z$d */
    /* JADX INFO: compiled from: SameCiRegisterImpossibleScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ n C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ SameCiAccountMeEntity E;

        /* JADX INFO: renamed from: Q80.Z$d$a */
        /* JADX INFO: compiled from: SameCiRegisterImpossibleScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
            public final /* synthetic */ SameCiAccountMeEntity C;

            public a(SameCiAccountMeEntity sameCiAccountMeEntity) {
                this.C = sameCiAccountMeEntity;
            }

            public final void a(androidx.compose.foundation.layout.s sVar, l lVar, int i) {
                Intrinsics.j(sVar, "$this$FitRow2");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(1141800378, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleScreen.<anonymous>.<anonymous>.<anonymous> (SameCiRegisterImpossibleScreen.kt:230)");
                }
                Iterator<T> it = this.C.c().iterator();
                while (it.hasNext()) {
                    kotlin.l.b(null, ((SameCiAccountMeItemEntity) it.next()).getDisplayId(), lVar, 0, 1);
                }
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                a((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public d(n nVar, Function0<Unit> function0, SameCiAccountMeEntity sameCiAccountMeEntity) {
            this.C = nVar;
            this.D = function0;
            this.E = sameCiAccountMeEntity;
        }

        public static final Unit c(n nVar, Function0 function0) {
            nVar.k();
            function0.invoke();
            return Unit.a;
        }

        public final void b(k0 k0Var, l lVar, int i) {
            int i2;
            Intrinsics.j(k0Var, "it");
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
                o.U(-895787185, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleScreen.<anonymous> (SameCiRegisterImpossibleScreen.kt:193)");
            }
            d.a aVar = androidx.compose.ui.d.z0;
            androidx.compose.ui.d dVarF = e.f(i0.m(aVar, 0.0f, 0.0f, 0.0f, k0Var.a(), 7, (Object) null), e.c(0, lVar, 0, 1), false, (D0.o) null, false, 14, (Object) null);
            final n nVar = this.C;
            final Function0<Unit> function0 = this.D;
            SameCiAccountMeEntity sameCiAccountMeEntity = this.E;
            K1.I iA = q.a(f.a.h(), o1.c.a.k(), lVar, 0);
            int iA2 = j.a(lVar, 0);
            x xVarF = lVar.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar, dVarF);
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
            androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.a;
            float f = 24;
            coil.compose.c.a("https://t1.kakaocdn.net/pay_resource_center/kp_service_graphic_thinking_3D.png", (String) null, y0.s(i0.m(aVar, h.g(f), h.g(6), 0.0f, 0.0f, 12, (Object) null), h.g(100)), (Function1) null, (Function1) null, (o1.c) null, (k) null, 0.0f, (J) null, 0, lVar, 438, 1016);
            float f2 = 12;
            androidx.compose.ui.d dVarM = i0.m(aVar, h.g(f), h.g(f2), h.g(f), 0.0f, 8, (Object) null);
            String strA = i.a(C0761g.n0, lVar, 0);
            bg0.q qVar = bg0.q.a;
            int i3 = bg0.q.b;
            E0.b(strA, dVarM, qVar.a(lVar, i3).m(), 0L, (z) null, E.D.e(), (p) null, 0L, (g2.k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i3).k(), lVar, 196608, 0, 65496);
            E0.b(i.a(C0761g.m0, lVar, 0), i0.m(aVar, h.g(f), h.g(f2), h.g(f), 0.0f, 8, (Object) null), qVar.a(lVar, i3).u(), 0L, (z) null, (E) null, (p) null, 0L, (g2.k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i3).d(), lVar, 0, 0, 65528);
            Jg0.e.c(androidx.compose.foundation.a.c(i0.m(aVar, h.g(f), h.g(f2), h.g(f), 0.0f, 8, (Object) null), qVar.a(lVar, i3).e(), L0.g.c(h.g(f))), (Function0) null, false, (T1.i) null, i0.b(h.g(f), h.g(4)), (F0.n) null, (I) null, (o1.c) null, (o1.c) null, (o1.c) null, (Function3) null, (Function3) null, j1.c.e(1141800378, true, new a(sameCiAccountMeEntity), lVar, 54), lVar, 24576, 384, 4078);
            androidx.compose.ui.d dVarM2 = i0.m(aVar, 0.0f, h.g(f), 0.0f, 0.0f, 13, (Object) null);
            lVar.s(1274770362);
            boolean zR = lVar.r(nVar) | lVar.r(function0);
            Object objN = lVar.N();
            if (zR || objN == l.a.a()) {
                objN = new Function0() { // from class: Q80.b0
                    public final Object invoke() {
                        return C0940Z.d.c(nVar, function0);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            kotlin.h.c(dVarM2, (Function0) objN, lVar, 6, 0);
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

    public static final String A(p0<String> p0Var) {
        return (String) p0Var.getValue();
    }

    public static final void B(p0<String> p0Var, String str) {
        p0Var.setValue(str);
    }

    public static final Unit C(C0771q c0771q, p0 p0Var, final Function0 function0, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            c0771q.v2(A(p0Var), new Function0() { // from class: Q80.U
                public final Object invoke() {
                    return C0940Z.D(function0);
                }
            });
        }
        return Unit.a;
    }

    public static final Unit D(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    public static final Unit E(Context context) {
        C1578a.e(context, null, 1, null);
        return Unit.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void F(final com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity r34, final Z80.n r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, final kotlin.jvm.functions.Function0<kotlin.Unit> r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, androidx.compose.runtime.l r39, final int r40, final int r41) {
        /*
            Method dump skipped, instruction units count: 419
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0940Z.F(com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity, Z80.n, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit G() {
        return Unit.a;
    }

    public static final Unit H() {
        return Unit.a;
    }

    public static final Unit I(SameCiAccountMeEntity sameCiAccountMeEntity, n nVar, Function0 function0, Function0 function02, Function0 function03, int i, int i2, l lVar, int i3) {
        F(sameCiAccountMeEntity, nVar, function0, function02, function03, lVar, G0.a(i | 1), i2);
        return Unit.a;
    }

    public static final void J(final SameCiAccountMeEntity sameCiAccountMeEntity, final n nVar, final Function0<Unit> function0, final Function0<Unit> function02, l lVar, final int i) {
        SameCiAccountMeEntity sameCiAccountMeEntity2;
        int i2;
        n nVar2;
        l lVarA = lVar.A(-1915527143);
        if ((i & 6) == 0) {
            sameCiAccountMeEntity2 = sameCiAccountMeEntity;
            i2 = (lVarA.P(sameCiAccountMeEntity2) ? 4 : 2) | i;
        } else {
            sameCiAccountMeEntity2 = sameCiAccountMeEntity;
            i2 = i;
        }
        if ((i & 48) == 0) {
            nVar2 = nVar;
            i2 |= lVarA.r(nVar2) ? 32 : 16;
        } else {
            nVar2 = nVar;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(function0) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function02) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(-1915527143, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterPossibleSheetLayout (SameCiRegisterImpossibleScreen.kt:110)");
            }
            final q0 q0VarG = m0.G(false, lVarA, 0, 1);
            Object[] objArr = new Object[0];
            lVarA.s(271118483);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: Q80.V
                    public final Object invoke() {
                        return C0940Z.K();
                    }
                };
                lVarA.H(objN);
            }
            lVarA.p();
            final p0 p0Var = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN, lVarA, 3072, 6);
            final q0 q0VarG2 = m0.G(false, lVarA, 0, 1);
            Object[] objArr2 = new Object[0];
            lVarA.s(271123731);
            Object objN2 = lVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: Q80.W
                    public final Object invoke() {
                        return C0940Z.N();
                    }
                };
                lVarA.H(objN2);
            }
            lVarA.p();
            final p0 p0Var2 = (p0) l1.c.e(objArr2, (l1.k) null, (String) null, (Function0) objN2, lVarA, 3072, 6);
            Object objN3 = lVarA.N();
            if (objN3 == aVar.a()) {
                A a = new A(O.k(EmptyCoroutineContext.C, lVarA));
                lVarA.H(a);
                objN3 = a;
            }
            final ry0.M mA = ((A) objN3).a();
            lVarA.s(271132844);
            boolean zR = lVarA.r(p0Var2);
            Object objN4 = lVarA.N();
            if (zR || objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: Q80.X
                    public final Object invoke() {
                        return C0940Z.Q(p0Var2);
                    }
                };
                lVarA.H(objN4);
            }
            Function0 function03 = (Function0) objN4;
            lVarA.p();
            lVarA.s(271135934);
            boolean zR2 = lVarA.r(p0Var);
            Object objN5 = lVarA.N();
            if (zR2 || objN5 == aVar.a()) {
                objN5 = new Function0() { // from class: Q80.Y
                    public final Object invoke() {
                        return C0940Z.R(p0Var);
                    }
                };
                lVarA.H(objN5);
            }
            lVarA.p();
            F(sameCiAccountMeEntity2, nVar2, function0, function03, (Function0) objN5, lVarA, i2 & 1022, 0);
            lVarA = lVarA;
            lVarA.s(271138651);
            if (O(p0Var2)) {
                if (El0.d.a.f() == El0.f.TALK) {
                    lVarA.s(271145225);
                    boolean zR3 = lVarA.r(q0VarG2) | lVarA.P(mA) | lVarA.r(p0Var2);
                    Object objN6 = lVarA.N();
                    if (zR3 || objN6 == aVar.a()) {
                        objN6 = new Function0() { // from class: Q80.E
                            public final Object invoke() {
                                return C0940Z.S(q0VarG2, mA, p0Var2);
                            }
                        };
                        lVarA.H(objN6);
                    }
                    Function0 function04 = (Function0) objN6;
                    lVarA.p();
                    lVarA.s(271152406);
                    boolean zR4 = ((i2 & 7168) == 2048) | lVarA.r(q0VarG2) | lVarA.P(mA) | lVarA.r(p0Var2);
                    Object objN7 = lVarA.N();
                    if (zR4 || objN7 == aVar.a()) {
                        objN7 = new Function0() { // from class: Q80.F
                            public final Object invoke() {
                                return C0940Z.U(q0VarG2, mA, function02, p0Var2);
                            }
                        };
                        lVarA.H(objN7);
                    }
                    lVarA.p();
                    C0973v.c(q0VarG2, function04, (Function0) objN7, lVarA, 0, 0);
                    lVarA = lVarA;
                } else {
                    P(p0Var2, false);
                    function02.invoke();
                }
            }
            lVarA.p();
            if (L(p0Var)) {
                lVarA.s(271168450);
                boolean zR5 = lVarA.r(q0VarG) | lVarA.P(mA) | lVarA.r(p0Var);
                Object objN8 = lVarA.N();
                if (zR5 || objN8 == aVar.a()) {
                    objN8 = new Function0() { // from class: Q80.G
                        public final Object invoke() {
                            return C0940Z.W(q0VarG, mA, p0Var);
                        }
                    };
                    lVarA.H(objN8);
                }
                lVarA.p();
                C0910C.d(q0VarG, (Function0) objN8, lVarA, 0, 0);
            }
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: Q80.H
                public final Object invoke(Object obj, Object obj2) {
                    return C0940Z.Y(sameCiAccountMeEntity, nVar, function0, function02, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final p0 K() {
        return j1.j(Boolean.FALSE, (i1) null, 2, (Object) null);
    }

    public static final boolean L(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void M(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final p0 N() {
        return j1.j(Boolean.FALSE, (i1) null, 2, (Object) null);
    }

    public static final boolean O(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void P(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final Unit Q(p0 p0Var) {
        P(p0Var, true);
        return Unit.a;
    }

    public static final Unit R(p0 p0Var) {
        M(p0Var, true);
        return Unit.a;
    }

    public static final Unit S(q0 q0Var, ry0.M m, final p0 p0Var) {
        C1578a.c(q0Var, m).p(new Function1() { // from class: Q80.L
            public final Object invoke(Object obj) {
                return C0940Z.T(p0Var, (Throwable) obj);
            }
        });
        return Unit.a;
    }

    public static final Unit T(p0 p0Var, Throwable th) {
        P(p0Var, false);
        return Unit.a;
    }

    public static final Unit U(q0 q0Var, ry0.M m, final Function0 function0, final p0 p0Var) {
        C1578a.c(q0Var, m).p(new Function1() { // from class: Q80.J
            public final Object invoke(Object obj) {
                return C0940Z.V(function0, p0Var, (Throwable) obj);
            }
        });
        return Unit.a;
    }

    public static final Unit V(Function0 function0, p0 p0Var, Throwable th) {
        P(p0Var, false);
        function0.invoke();
        return Unit.a;
    }

    public static final Unit W(q0 q0Var, ry0.M m, final p0 p0Var) {
        C1578a.c(q0Var, m).p(new Function1() { // from class: Q80.K
            public final Object invoke(Object obj) {
                return C0940Z.X(p0Var, (Throwable) obj);
            }
        });
        return Unit.a;
    }

    public static final Unit X(p0 p0Var, Throwable th) {
        M(p0Var, false);
        return Unit.a;
    }

    public static final Unit Y(SameCiAccountMeEntity sameCiAccountMeEntity, n nVar, Function0 function0, Function0 function02, int i, l lVar, int i2) {
        J(sameCiAccountMeEntity, nVar, function0, function02, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final void v(final C0771q c0771q, final Intent intent, final SameCiAccountMeEntity sameCiAccountMeEntity, final Function0<Unit> function0, l lVar, final int i) {
        int i2;
        int i3;
        Intrinsics.j(c0771q, "viewModel");
        Intrinsics.j(intent, "authIntent");
        Intrinsics.j(sameCiAccountMeEntity, "sameCiAccountMeEntity");
        Intrinsics.j(function0, "navigateToAnotherAccountNonMasking");
        l lVarA = lVar.A(-140569262);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(c0771q) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(intent) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(sameCiAccountMeEntity) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(-140569262, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiRegisterImpossibleRoute (SameCiRegisterImpossibleScreen.kt:61)");
            }
            final Context context = (Context) lVarA.F(AndroidCompositionLocals_androidKt.g());
            lVarA.s(-1969255767);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new n();
                lVarA.H(objN);
            }
            n nVar = (n) objN;
            lVarA.p();
            Object[] objArr = new Object[0];
            lVarA.s(-1969252244);
            Object objN2 = lVarA.N();
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: Q80.D
                    public final Object invoke() {
                        return C0940Z.z();
                    }
                };
                lVarA.H(objN2);
            }
            lVarA.p();
            final p0 p0Var = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN2, lVarA, 3072, 6);
            r.k kVar = new r.k();
            lVarA.s(-1969247181);
            int i4 = i2 & 7168;
            boolean zP = lVarA.P(c0771q) | lVarA.r(p0Var) | (i4 == 2048);
            Object objN3 = lVarA.N();
            if (zP || objN3 == aVar.a()) {
                objN3 = new Function1() { // from class: Q80.O
                    public final Object invoke(Object obj) {
                        return C0940Z.C(c0771q, p0Var, function0, (ActivityResult) obj);
                    }
                };
                lVarA.H(objN3);
            }
            lVarA.p();
            final o.h hVarA = o.c.a(kVar, (Function1) objN3, lVarA, 0);
            lVarA.s(-1969234087);
            boolean zP2 = lVarA.P(context);
            Object objN4 = lVarA.N();
            if (zP2 || objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: Q80.Q
                    public final Object invoke() {
                        return C0940Z.E(context);
                    }
                };
                lVarA.H(objN4);
            }
            Function0 function02 = (Function0) objN4;
            lVarA.p();
            lVarA.s(-1969231146);
            boolean zP3 = lVarA.P(c0771q) | lVarA.r(p0Var) | (i4 == 2048) | lVarA.P(hVarA) | lVarA.P(intent);
            Object objN5 = lVarA.N();
            if (zP3 || objN5 == aVar.a()) {
                i3 = i2;
                Function0 function03 = new Function0() { // from class: Q80.S
                    public final Object invoke() {
                        return C0940Z.w(c0771q, function0, hVarA, intent, p0Var);
                    }
                };
                lVarA.H(function03);
                objN5 = function03;
            } else {
                i3 = i2;
            }
            lVarA.p();
            J(sameCiAccountMeEntity, nVar, function02, (Function0) objN5, lVarA, ((i3 >> 6) & 14) | 48);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: Q80.T
                public final Object invoke(Object obj, Object obj2) {
                    return C0940Z.y(c0771q, intent, sameCiAccountMeEntity, function0, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit w(C0771q c0771q, final Function0 function0, final o.h hVar, final Intent intent, final p0 p0Var) {
        c0771q.u2(new Function1() { // from class: Q80.I
            public final Object invoke(Object obj) {
                return C0940Z.x(function0, hVar, intent, p0Var, (SameCiAccountAuthRequestEntity) obj);
            }
        });
        return Unit.a;
    }

    public static final Unit x(Function0 function0, o.h hVar, Intent intent, p0 p0Var, SameCiAccountAuthRequestEntity sameCiAccountAuthRequestEntity) {
        Intrinsics.j(sameCiAccountAuthRequestEntity, "it");
        B(p0Var, sameCiAccountAuthRequestEntity.getAuthTransactionId());
        if (sameCiAccountAuthRequestEntity.getCompleted()) {
            function0.invoke();
        } else {
            intent.putExtra("transaction_uuid", A(p0Var));
            hVar.b(intent);
        }
        return Unit.a;
    }

    public static final Unit y(C0771q c0771q, Intent intent, SameCiAccountMeEntity sameCiAccountMeEntity, Function0 function0, int i, l lVar, int i2) {
        v(c0771q, intent, sameCiAccountMeEntity, function0, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final p0 z() {
        return j1.j("", (i1) null, 2, (Object) null);
    }
}
