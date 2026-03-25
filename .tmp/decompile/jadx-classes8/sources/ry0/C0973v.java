package ry0;

import F0.n;
import Fg0.Z;
import Fg0.m0;
import Jg0.e;
import M1.g;
import Qf0.t;
import R1.i;
import Z80.k;
import androidx.compose.foundation.layout.G0;
import androidx.compose.foundation.layout.I0;
import androidx.compose.foundation.layout.N0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.layout.v0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.runtime.j;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import com.kakaopay.fit.compose.module.bottomsheet.internal.q0;
import j2.h;
import java.util.List;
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
import rx0.a;
import ry0.C0761g;
import ry0.C0973v;
import z0.I;

/* JADX INFO: renamed from: Q80.v, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a5\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;", "sheetState", "Lkotlin/Function0;", "", "onClickHide", "onClickContinue", "c", "(Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;II)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0973v {

    /* JADX INFO: renamed from: Q80.v$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiKakaoTalkGuideBottomSheetKt$SameCiKakaoTalkGuideBottomSheet$2$1", f = "SameCiKakaoTalkGuideBottomSheet.kt", l = {48}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ k E;

        /* JADX INFO: renamed from: Q80.v$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiKakaoTalkGuideBottomSheetKt$SameCiKakaoTalkGuideBottomSheet$2$1$1", f = "SameCiKakaoTalkGuideBottomSheet.kt", l = {}, m = "invokeSuspend")
        public static final class C0130a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ k D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0130a(k kVar, Continuation<? super C0130a> continuation) {
                super(2, continuation);
                this.D = kVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0130a(this.D, continuation);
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
        public M(s sVar, k kVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = kVar;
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
                C0130a c0130a = new C0130a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0130a, this) == objF) {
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

    /* JADX INFO: renamed from: Q80.v$b */
    /* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, G0> {
        public static final b C = new b();

        public final G0 a(l lVar, int i) {
            lVar.s(-933352607);
            if (o.L()) {
                o.U(-933352607, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiKakaoTalkGuideBottomSheet.<anonymous> (SameCiKakaoTalkGuideBottomSheet.kt:56)");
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

    /* JADX INFO: renamed from: Q80.v$c */
    /* JADX INFO: compiled from: SameCiKakaoTalkGuideBottomSheet.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class c implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;
        public final /* synthetic */ q0 D;
        public final /* synthetic */ k E;
        public final /* synthetic */ Function0<Unit> F;

        public c(Function0<Unit> function0, q0 q0Var, k kVar, Function0<Unit> function02) {
            this.C = function0;
            this.D = q0Var;
            this.E = kVar;
            this.F = function02;
        }

        public static final Unit i(k kVar, Function0 function0) {
            kVar.r();
            function0.invoke();
            return Unit.a;
        }

        public static final Unit j(k kVar, Function0 function0) {
            kVar.p();
            function0.invoke();
            return Unit.a;
        }

        public static final Unit k(k kVar, Function0 function0) {
            kVar.l();
            function0.invoke();
            return Unit.a;
        }

        public final void d(androidx.compose.foundation.layout.s sVar, l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitModalBottomSheet");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(436753175, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiKakaoTalkGuideBottomSheet.<anonymous> (SameCiKakaoTalkGuideBottomSheet.kt:59)");
            }
            lVar.s(1128603404);
            boolean zR = lVar.r(this.C);
            final k kVar = this.E;
            final Function0<Unit> function0 = this.C;
            Object objN = lVar.N();
            if (zR || objN == l.a.a()) {
                objN = new Function0() { // from class: Q80.w
                    public final Object invoke() {
                        return C0973v.c.i(kVar, function0);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            m0.u((Function0) objN, this.D, (d) null, lVar, 0, 4);
            m0.y((d) null, new V1.d(i.a(C0761g.J0, lVar, 0), (List) null, (List) null, 6, (DefaultConstructorMarker) null), (z1.b) null, 0L, (V1.d) null, (z1.b) null, 0L, (Function3) null, lVar, 0, 253);
            C0943b c0943b = C0943b.a;
            e.c((d) null, (Function0) null, false, (T1.i) null, (k0) null, (n) null, (I) null, (o1.c) null, (o1.c) null, (o1.c) null, c0943b.a(), (Function3) null, c0943b.b(), lVar, 0, 390, 3071);
            d.a aVar = d.z0;
            d dVarI = i0.i(aVar, h.g(16));
            final Function0<Unit> function02 = this.C;
            final Function0<Unit> function03 = this.F;
            final k kVar2 = this.E;
            K1.I iB = t0.b(f.a.g(), o1.c.a.l(), lVar, 0);
            int iA = j.a(lVar, 0);
            x xVarF = lVar.f();
            d dVarE = androidx.compose.ui.c.e(lVar, dVarI);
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
            z1.c(lVarA, iB, aVar2.c());
            z1.c(lVarA, xVarF, aVar2.e());
            Function2 function2B = aVar2.b();
            if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA))) {
                lVarA.H(Integer.valueOf(iA));
                lVarA.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA, dVarE, aVar2.d());
            w0 w0Var = w0.a;
            float f = 4;
            d dVarD = v0.d(w0Var, i0.m(aVar, 0.0f, 0.0f, h.g(f), 0.0f, 11, (Object) null), 1.0f, false, 2, (Object) null);
            String strA = i.a(C0761g.o0, lVar, 0);
            t.g gVar = new t.g((t.d) null, 1, (DefaultConstructorMarker) null);
            lVar.s(-1421398812);
            boolean zR2 = lVar.r(function02);
            Object objN2 = lVar.N();
            if (zR2 || objN2 == l.a.a()) {
                objN2 = new Function0() { // from class: Q80.x
                    public final Object invoke() {
                        return C0973v.c.j(kVar2, function02);
                    }
                };
                lVar.H(objN2);
            }
            lVar.p();
            Qf0.l.y((Function0) objN2, gVar, dVarD, (String) null, (n) null, (I) null, (z1.b) null, strA, 0, false, false, lVar, 0, 0, 1912);
            d dVarD2 = v0.d(w0Var, i0.m(aVar, h.g(f), 0.0f, 0.0f, 0.0f, 14, (Object) null), 1.0f, false, 2, (Object) null);
            t.f fVar = new t.f((t.d) null, 1, (DefaultConstructorMarker) null);
            String strA2 = i.a(C0761g.r0, lVar, 0);
            lVar.s(-1421384687);
            boolean zR3 = lVar.r(function03);
            Object objN3 = lVar.N();
            if (zR3 || objN3 == l.a.a()) {
                objN3 = new Function0() { // from class: Q80.y
                    public final Object invoke() {
                        return C0973v.c.k(kVar2, function03);
                    }
                };
                lVar.H(objN3);
            }
            lVar.p();
            Qf0.l.y((Function0) objN3, fVar, dVarD2, (String) null, (n) null, (I) null, (z1.b) null, strA2, 0, false, false, lVar, 0, 0, 1912);
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            d((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void c(final com.kakaopay.fit.compose.module.bottomsheet.internal.q0 r23, final kotlin.jvm.functions.Function0<kotlin.Unit> r24, kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.l r26, final int r27, final int r28) {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ry0.C0973v.c(com.kakaopay.fit.compose.module.bottomsheet.internal.q0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.l, int, int):void");
    }

    public static final Unit d() {
        return Unit.a;
    }

    public static final Unit e(q0 q0Var, Function0 function0, Function0 function02, int i, int i2, l lVar, int i3) {
        c(q0Var, function0, function02, lVar, androidx.compose.runtime.G0.a(i | 1), i2);
        return Unit.a;
    }
}
