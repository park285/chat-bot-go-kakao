package ry0;

import F0.n;
import K1.I;
import M1.g;
import Of0.N;
import Qf0.t;
import R1.i;
import U0.D0;
import V1.V;
import Z80.c;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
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
import androidx.compose.runtime.x;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.s;
import bg0.k;
import j2.h;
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
import kotlin.u;
import o1.c;
import rx0.a;
import ry0.C0761g;
import ry0.C0980c;
import ry0.C1578a;
import v1.v0;

/* JADX INFO: renamed from: R80.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiDeRegisterContactsScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002¨\u0006\u0003"}, d2 = {"", "b", "(Landroidx/compose/runtime/l;I)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0980c {

    /* JADX INFO: renamed from: R80.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiDeRegisterContactsScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.contacts.SameCiDeRegisterContactsScreenKt$SameCiDeRegisterContactsScreen$1$1", f = "SameCiDeRegisterContactsScreen.kt", l = {48}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ c E;

        /* JADX INFO: renamed from: R80.c$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiDeRegisterContactsScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.contacts.SameCiDeRegisterContactsScreenKt$SameCiDeRegisterContactsScreen$1$1$1", f = "SameCiDeRegisterContactsScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0132a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ c D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0132a(c cVar, Continuation<? super C0132a> continuation) {
                super(2, continuation);
                this.D = cVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0132a(this.D, continuation);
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
        public M(s sVar, c cVar, Continuation<? super M> continuation) {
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
                C0132a c0132a = new C0132a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0132a, this) == objF) {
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

    /* JADX INFO: renamed from: R80.c$b */
    /* JADX INFO: compiled from: SameCiDeRegisterContactsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function2<l, Integer, Unit> {
        public final /* synthetic */ c C;
        public final /* synthetic */ Context D;

        public b(c cVar, Context context) {
            this.C = cVar;
            this.D = context;
        }

        public static final Unit c(Context context) {
            C1578a.e(context, null, 1, null);
            return Unit.a;
        }

        public final void b(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(20681164, i, -1, "com.kakaopay.account.sameci.presentation.contacts.SameCiDeRegisterContactsScreen.<anonymous> (SameCiDeRegisterContactsScreen.kt:54)");
            }
            c cVar = this.C;
            lVar.s(-1261794215);
            boolean zP = lVar.P(this.D);
            final Context context = this.D;
            Object objN = lVar.N();
            if (zP || objN == l.a.a()) {
                objN = new Function0() { // from class: R80.d
                    public final Object invoke() {
                        return C0980c.b.c(context);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            u.d(cVar, false, true, null, (Function0) objN, lVar, 390, 10);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: R80.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SameCiDeRegisterContactsScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0133c implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Context C;
        public final /* synthetic */ c D;

        public C0133c(Context context, c cVar) {
            this.C = context;
            this.D = cVar;
        }

        public static final Unit d(c cVar, Context context) {
            cVar.p();
            context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:1644-7405")));
            return Unit.a;
        }

        public static final Unit i(c cVar, Context context) {
            cVar.r();
            C1578a.e(context, null, 1, null);
            return Unit.a;
        }

        public final void c(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(967848107, i, -1, "com.kakaopay.account.sameci.presentation.contacts.SameCiDeRegisterContactsScreen.<anonymous> (SameCiDeRegisterContactsScreen.kt:108)");
            }
            d.a aVar = d.z0;
            d dVarB = K0.b(y0.h(aVar, 0.0f, 1, (Object) null));
            c.b bVarG = o1.c.a.g();
            final Context context = this.C;
            final Z80.c cVar = this.D;
            I iA = q.a(f.a.h(), bVarG, lVar, 48);
            int iA2 = j.a(lVar, 0);
            x xVarF = lVar.f();
            d dVarE = androidx.compose.ui.c.e(lVar, dVarB);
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
            t tVar = t.a;
            d dVarH = y0.h(i0.i(aVar, h.g(16)), 0.0f, 1, (Object) null);
            String strA = i.a(C0761g.F0, lVar, 0);
            t.f fVar = new t.f((t.d) null, 1, (DefaultConstructorMarker) null);
            lVar.s(149688655);
            boolean zP = lVar.P(context);
            Object objN = lVar.N();
            if (zP || objN == l.a.a()) {
                objN = new Function0() { // from class: R80.e
                    public final Object invoke() {
                        return C0980c.C0133c.d(cVar, context);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            Qf0.l.y((Function0) objN, fVar, dVarH, (String) null, (n) null, (z0.I) null, (z1.b) null, strA, 0, false, false, lVar, 384, 0, 1912);
            d dVarM = i0.m(aVar, 0.0f, 0.0f, 0.0f, h.g(24), 7, (Object) null);
            String strA2 = i.a(C0761g.G0, lVar, 0);
            bg0.q qVar = bg0.q.a;
            int i2 = bg0.q.b;
            V vD = qVar.c(lVar, i2).d();
            long jU = qVar.a(lVar, i2).u();
            lVar.s(149707599);
            boolean zP2 = lVar.P(context);
            Object objN2 = lVar.N();
            if (zP2 || objN2 == l.a.a()) {
                objN2 = new Function0() { // from class: R80.f
                    public final Object invoke() {
                        return C0980c.C0133c.i(cVar, context);
                    }
                };
                lVar.H(objN2);
            }
            lVar.p();
            Of0.M.f(strA2, (Function0) objN2, dVarM, false, vD, (N) null, (String) null, false, true, (A1.d) null, (A1.d) null, jU, lVar, 100663680, 0, 1768);
            lVar.i();
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            c((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void b(l lVar, final int i) {
        l lVar2;
        l lVarA = lVar.A(-2039458030);
        if (i == 0 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(-2039458030, i, -1, "com.kakaopay.account.sameci.presentation.contacts.SameCiDeRegisterContactsScreen (SameCiDeRegisterContactsScreen.kt:38)");
            }
            Context context = (Context) lVarA.F(AndroidCompositionLocals_androidKt.g());
            s lifecycle = ((B) lVarA.F(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            lVarA.s(1879632570);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Z80.c();
                lVarA.H(objN);
            }
            Z80.c cVar = (Z80.c) objN;
            lVarA.p();
            Unit unit = Unit.a;
            lVarA.s(1879635498);
            boolean zP = lVarA.P(lifecycle);
            Object objN2 = lVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new M(lifecycle, cVar, null);
                lVarA.H(objN2);
            }
            lVarA.p();
            O.g(unit, (Function2) objN2, lVarA, 6);
            lVar2 = lVarA;
            k.b((d) null, (D0) null, j1.c.e(20681164, true, new b(cVar, context), lVarA, 54), j1.c.e(967848107, true, new C0133c(context, cVar), lVarA, 54), (Function3) null, (Function2) null, 0, false, (Function3) null, false, (v0) null, 0.0f, 0L, 0L, 0L, 0L, 0L, C0978a.a.a(), lVar2, 3456, 12582912, 131059);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: R80.b
                public final Object invoke(Object obj, Object obj2) {
                    return C0980c.c(i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(int i, l lVar, int i2) {
        b(lVar, G0.a(i | 1));
        return Unit.a;
    }
}
