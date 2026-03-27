package ry0;

import F0.n;
import M1.g;
import Qf0.t;
import R1.i;
import U0.D0;
import U0.l1;
import V1.V;
import a2.E;
import a2.p;
import a2.z;
import ag0.A;
import ag0.D;
import ag0.H;
import ag0.N;
import ag0.O;
import ag0.f;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.layout.K0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.m;
import androidx.compose.foundation.layout.q;
import androidx.compose.foundation.layout.t0;
import androidx.compose.foundation.layout.w0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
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
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.X;
import androidx.lifecycle.s;
import androidx.navigation.e;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeItemEntity;
import g2.k;
import iq.EnumC2825b;
import j2.h;
import java.util.List;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.u;
import o1.c;
import rx0.a;
import ry0.C0761g;
import ry0.C0967p;
import ry0.C1578a;
import ry0.InterfaceC0941a;
import v1.v0;
import z0.I;

/* JADX INFO: renamed from: Q80.p, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a;\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t\u001a\u001f\u0010\r\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011²\u0006\u000e\u0010\u0010\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, d2 = {"LQ80/a;", "uiState", "Landroidx/navigation/e;", "navController", "Lkotlin/Function0;", "", "onClickNavigation", "onClickToLogin", "e", "(LQ80/a;Landroidx/navigation/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "", "count", "text", "c", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/l;I)V", "", "tooltipShow", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0967p {

    /* JADX INFO: renamed from: Q80.p$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreenKt$SameCiAnotherAccountNonMaskingTalkScreen$1$1", f = "SameCiAnotherAccountNonMaskingTalkScreen.kt", l = {74}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ Z80.b E;

        /* JADX INFO: renamed from: Q80.p$a$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreenKt$SameCiAnotherAccountNonMaskingTalkScreen$1$1$1", f = "SameCiAnotherAccountNonMaskingTalkScreen.kt", l = {}, m = "invokeSuspend")
        public static final class C0128a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Z80.b D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0128a(Z80.b bVar, Continuation<? super C0128a> continuation) {
                super(2, continuation);
                this.D = bVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0128a(this.D, continuation);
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
        public M(s sVar, Z80.b bVar, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = bVar;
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
                C0128a c0128a = new C0128a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0128a, this) == objF) {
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

    /* JADX INFO: renamed from: Q80.p$b */
    /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Z80.b C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ Function0<Unit> E;
        public final /* synthetic */ InterfaceC0941a F;
        public final /* synthetic */ e G;

        /* JADX INFO: renamed from: Q80.p$b$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreenKt$SameCiAnotherAccountNonMaskingTalkScreen$2$1$1", f = "SameCiAnotherAccountNonMaskingTalkScreen.kt", l = {96, 98}, m = "invokeSuspend")
        public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ N D;
            public final /* synthetic */ p0<Boolean> E;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(N n, p0<Boolean> p0Var, Continuation<? super M> continuation) {
                super(2, continuation);
                this.D = n;
                this.E = p0Var;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new M(this.D, this.E, continuation);
            }

            /* JADX WARN: Code restructure failed: missing block: B:13:0x002e, code lost:
            
                if (r5.v(r4) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
            
                if (r5.h(r4) == r0) goto L17;
             */
            /* JADX WARN: Code restructure failed: missing block: B:17:0x003b, code lost:
            
                return r0;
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
                    if (r1 == 0) goto L1b
                    if (r1 == r3) goto L17
                    if (r1 != r2) goto Lf
                    goto L17
                Lf:
                    java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                    java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                    r4.<init>(r5)
                    throw r4
                L17:
                    kotlin.ResultKt.b(r5)
                    goto L3c
                L1b:
                    kotlin.ResultKt.b(r5)
                    androidx.compose.runtime.p0<java.lang.Boolean> r5 = r4.E
                    boolean r5 = ry0.C0967p.b.b(r5)
                    if (r5 == 0) goto L31
                    ag0.N r5 = r4.D
                    r4.C = r3
                    java.lang.Object r4 = r5.v(r4)
                    if (r4 != r0) goto L3c
                    goto L3b
                L31:
                    ag0.N r5 = r4.D
                    r4.C = r2
                    java.lang.Object r4 = r5.h(r4)
                    if (r4 != r0) goto L3c
                L3b:
                    return r0
                L3c:
                    kotlin.Unit r4 = kotlin.Unit.a
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: ry0.C0967p.b.M.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Q80.p$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class C0129b implements Function2<l, Integer, Unit> {
            public final /* synthetic */ Z80.b C;
            public final /* synthetic */ Function0<Unit> D;

            public C0129b(Z80.b bVar, Function0<Unit> function0) {
                this.C = bVar;
                this.D = function0;
            }

            public final void a(l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-885022923, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreen.<anonymous>.<anonymous> (SameCiAnotherAccountNonMaskingTalkScreen.kt:104)");
                }
                u.d(this.C, true, false, this.D, null, lVar, 54, 20);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                a((l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: Q80.p$b$c */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class c implements Function2<l, Integer, Unit> {
            public final /* synthetic */ N C;
            public final /* synthetic */ Context D;
            public final /* synthetic */ Function0<Unit> E;
            public final /* synthetic */ Z80.b F;

            public c(N n, Context context, Function0<Unit> function0, Z80.b bVar) {
                this.C = n;
                this.D = context;
                this.E = function0;
                this.F = bVar;
            }

            public static final Unit c(Context context, Z80.b bVar, Function0 function0) {
                Toast.makeText(context, C0761g.W0, 1).show();
                bVar.r();
                function0.invoke();
                return Unit.a;
            }

            public final void b(l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1357020332, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreen.<anonymous>.<anonymous> (SameCiAnotherAccountNonMaskingTalkScreen.kt:140)");
                }
                androidx.compose.ui.d dVarB = K0.b(A.k(y0.h(i0.i(androidx.compose.ui.d.z0, h.g(16)), 0.0f, 1, (Object) null), this.C));
                String strA = i.a(C0761g.K0, lVar, 0);
                t.f fVar = new t.f((t.d) null, 1, (DefaultConstructorMarker) null);
                lVar.s(560283266);
                boolean zP = lVar.P(this.D) | lVar.r(this.E);
                final Context context = this.D;
                final Z80.b bVar = this.F;
                final Function0<Unit> function0 = this.E;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: Q80.r
                        public final Object invoke() {
                            return C0967p.b.c.c(context, bVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                Qf0.l.y((Function0) objN, fVar, dVarB, (String) null, (n) null, (I) null, (z1.b) null, strA, 0, false, false, lVar, 0, 0, 1912);
                String strA2 = i.a(C0761g.e0, lVar, 0);
                N n = this.C;
                f fVar2 = f.a;
                int i2 = f.d;
                ag0.t.x(strA2, n, (androidx.compose.ui.d) null, (Function0) null, (o2.s) null, fVar2.h(0.0f, 0.0f, 0.0f, 0.0f, lVar, i2 << 12, 15), fVar2.a(0L, 0L, 0L, 0L, lVar, i2 << 12, 15), (V) null, (k0) null, (Function3) null, (Function3) null, lVar, 0, 0, 1948);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                b((l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }
        }

        /* JADX INFO: renamed from: Q80.p$b$d */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingTalkScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class d implements Function3<k0, l, Integer, Unit> {
            public final /* synthetic */ InterfaceC0941a C;
            public final /* synthetic */ e D;
            public final /* synthetic */ p0<Boolean> E;
            public final /* synthetic */ Context F;
            public final /* synthetic */ Z80.b G;

            public d(InterfaceC0941a interfaceC0941a, e eVar, p0<Boolean> p0Var, Context context, Z80.b bVar) {
                this.C = interfaceC0941a;
                this.D = eVar;
                this.E = p0Var;
                this.F = context;
                this.G = bVar;
            }

            public static final Unit c(Context context, String str, InterfaceC0941a interfaceC0941a, Z80.b bVar, p0 p0Var, int i) {
                b.k(p0Var, false);
                C1578a.a(context, new Pair(str, ((InterfaceC0941a.Success) interfaceC0941a).getSameCiAccountMeEntity().c().get(i).getDisplayId()));
                bVar.p();
                return Unit.a;
            }

            public final void b(k0 k0Var, l lVar, int i) {
                X xH;
                l lVar2 = lVar;
                Intrinsics.j(k0Var, "it");
                if ((i & 17) == 16 && lVar2.c()) {
                    lVar2.m();
                    return;
                }
                if (o.L()) {
                    o.U(-2063675812, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreen.<anonymous>.<anonymous> (SameCiAnotherAccountNonMaskingTalkScreen.kt:111)");
                }
                final InterfaceC0941a interfaceC0941a = this.C;
                e eVar = this.D;
                final p0<Boolean> p0Var = this.E;
                final Context context = this.F;
                final Z80.b bVar = this.G;
                d.a aVar = androidx.compose.ui.d.z0;
                K1.I iA = q.a(androidx.compose.foundation.layout.f.a.h(), o1.c.a.k(), lVar2, 0);
                int iA2 = j.a(lVar2, 0);
                x xVarF = lVar2.f();
                androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar2, aVar);
                g.a aVar2 = g.c0;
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
                androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.a;
                lVar2.s(-1578684483);
                if (interfaceC0941a instanceof InterfaceC0941a.Success) {
                    androidx.navigation.d dVarK = eVar.K();
                    if (dVarK != null && (xH = dVarK.h()) != null) {
                        xH.n("secure_me", ((InterfaceC0941a.Success) interfaceC0941a).getSameCiAccountMeEntity());
                    }
                    androidx.compose.ui.d dVarM = i0.m(i0.k(aVar, h.g(24), 0.0f, 2, (Object) null), 0.0f, h.g(16), 0.0f, 0.0f, 13, (Object) null);
                    String strA = i.a(C0761g.c0, lVar2, 0);
                    bg0.q qVar = bg0.q.a;
                    int i2 = bg0.q.b;
                    l1.b(strA, dVarM, qVar.a(lVar2, i2).m(), 0L, (z) null, E.D.e(), (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar2, i2).k(), lVar, 196656, 0, 65496);
                    lVar2 = lVar;
                    final String strA2 = i.a(C0761g.p0, lVar2, 0);
                    List<SameCiAccountMeItemEntity> listC = ((InterfaceC0941a.Success) interfaceC0941a).getSameCiAccountMeEntity().c();
                    lVar2.s(-1578653700);
                    boolean zR = lVar2.r(p0Var) | lVar2.P(context) | lVar2.r(strA2) | lVar2.P(interfaceC0941a);
                    Object objN = lVar2.N();
                    if (zR || objN == l.a.a()) {
                        Function1 function1 = new Function1() { // from class: Q80.s
                            public final Object invoke(Object obj) {
                                return C0967p.b.d.c(context, strA2, interfaceC0941a, bVar, p0Var, ((Integer) obj).intValue());
                            }
                        };
                        lVar2.H(function1);
                        objN = function1;
                    }
                    lVar2.p();
                    kotlin.e.c(null, listC, (Function1) objN, lVar2, 0, 1);
                    C0967p.c("1", "", lVar2, 54);
                    C0967p.c("2", i.a(C0761g.d0, lVar2, 0), lVar2, 6);
                    C0967p.c("3", i.a(C0761g.b0, lVar2, 0), lVar2, 6);
                }
                lVar2.p();
                lVar2.i();
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                b((k0) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public b(Z80.b bVar, Function0<Unit> function0, Function0<Unit> function02, InterfaceC0941a interfaceC0941a, e eVar) {
            this.C = bVar;
            this.D = function0;
            this.E = function02;
            this.F = interfaceC0941a;
            this.G = eVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final p0 i() {
            return j1.j(Boolean.TRUE, (i1) null, 2, (Object) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean j(p0<Boolean> p0Var) {
            return ((Boolean) p0Var.getValue()).booleanValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void k(p0<Boolean> p0Var, boolean z) {
            p0Var.setValue(Boolean.valueOf(z));
        }

        public final void d(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-571955973, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreen.<anonymous> (SameCiAnotherAccountNonMaskingTalkScreen.kt:79)");
            }
            Object[] objArr = new Object[0];
            lVar.s(1230576125);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: Q80.q
                    public final Object invoke() {
                        return C0967p.b.i();
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            p0 p0Var = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN, lVar, 3072, 6);
            Context context = (Context) lVar.F(AndroidCompositionLocals_androidKt.g());
            N nB = O.b(new ag0.c(D.Top, ag0.g.Center, (ag0.d) null, (H) null, 12, (DefaultConstructorMarker) null), false, false, lVar, 432, 0);
            Boolean boolValueOf = Boolean.valueOf(j(p0Var));
            lVar.s(1230589417);
            boolean zR = lVar.r(p0Var) | lVar.r(nB);
            Object objN2 = lVar.N();
            if (zR || objN2 == aVar.a()) {
                objN2 = new M(nB, p0Var, null);
                lVar.H(objN2);
            }
            lVar.p();
            androidx.compose.runtime.O.g(boolValueOf, (Function2) objN2, lVar, 0);
            bg0.k.b(A.m(androidx.compose.ui.d.z0, new N[]{nB}), (D0) null, j1.c.e(-885022923, true, new C0129b(this.C, this.D), lVar, 54), j1.c.e(-1357020332, true, new c(nB, context, this.E, this.C), lVar, 54), (Function3) null, (Function2) null, 0, false, (Function3) null, false, (v0) null, 0.0f, 0L, 0L, 0L, 0L, 0L, j1.c.e(-2063675812, true, new d(this.F, this.G, p0Var, context, this.C), lVar, 54), lVar, 3456, 12582912, 131058);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            d((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void c(final String str, String str2, l lVar, final int i) {
        int i2;
        l lVar2;
        final String str3;
        l lVarA = lVar.A(-2140529511);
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
                o.U(-2140529511, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.RowItemTalk (SameCiAnotherAccountNonMaskingTalkScreen.kt:166)");
            }
            d.a aVar = d.z0;
            float f = 32;
            float fG = h.g(f);
            float fG2 = h.g(f);
            float f2 = 16;
            d dVarM = i0.m(aVar, fG, h.g(f2), fG2, 0.0f, 8, (Object) null);
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.f.a;
            f.e eVarG = fVar.g();
            c.a aVar2 = c.a;
            K1.I iB = t0.b(eVarG, aVar2.l(), lVarA, 0);
            int iA = j.a(lVarA, 0);
            x xVarF = lVarA.f();
            d dVarE = androidx.compose.ui.c.e(lVarA, dVarM);
            g.a aVar3 = g.c0;
            Function0 function0A = aVar3.a();
            if (lVarA.B() == null) {
                j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A);
            } else {
                lVarA.g();
            }
            l lVarA2 = z1.a(lVarA);
            z1.c(lVarA2, iB, aVar3.c());
            z1.c(lVarA2, xVarF, aVar3.e());
            Function2 function2B = aVar3.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA))) {
                lVarA2.H(Integer.valueOf(iA));
                lVarA2.d(Integer.valueOf(iA), function2B);
            }
            z1.c(lVarA2, dVarE, aVar3.d());
            w0 w0Var = w0.a;
            float f3 = 2;
            d dVarS = y0.s(i0.m(aVar, 0.0f, h.g(f3), 0.0f, 0.0f, 13, (Object) null), h.g(20));
            bg0.q qVar = bg0.q.a;
            int i3 = bg0.q.b;
            d dVarC = androidx.compose.foundation.a.c(dVarS, bg0.d.x(qVar.a(lVarA, i3), lVarA, 0), L0.g.f());
            K1.I iH = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
            int iA2 = j.a(lVarA, 0);
            x xVarF2 = lVarA.f();
            d dVarE2 = androidx.compose.ui.c.e(lVarA, dVarC);
            Function0 function0A2 = aVar3.a();
            if (lVarA.B() == null) {
                j.c();
            }
            lVarA.k();
            if (lVarA.z()) {
                lVarA.T(function0A2);
            } else {
                lVarA.g();
            }
            l lVarA3 = z1.a(lVarA);
            z1.c(lVarA3, iH, aVar3.c());
            z1.c(lVarA3, xVarF2, aVar3.e());
            Function2 function2B2 = aVar3.b();
            if (lVarA3.z() || !Intrinsics.e(lVarA3.N(), Integer.valueOf(iA2))) {
                lVarA3.H(Integer.valueOf(iA2));
                lVarA3.d(Integer.valueOf(iA2), function2B2);
            }
            z1.c(lVarA3, dVarE2, aVar3.d());
            int i4 = i2;
            l1.b(str, m.a.i(aVar, aVar2.e()), qVar.a(lVarA, i3).p(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, g2.j.h(g2.j.b.a()), 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVarA, i3).f(), lVarA, i2 & 14, 0, 65016);
            lVarA.i();
            if (Intrinsics.e(str, "1")) {
                lVarA.s(-869728385);
                d dVarM2 = i0.m(aVar, h.g(f2), 0.0f, 0.0f, 0.0f, 14, (Object) null);
                K1.I iA3 = q.a(fVar.b(), aVar2.k(), lVarA, 6);
                int iA4 = j.a(lVarA, 0);
                x xVarF3 = lVarA.f();
                d dVarE3 = androidx.compose.ui.c.e(lVarA, dVarM2);
                Function0 function0A3 = aVar3.a();
                if (lVarA.B() == null) {
                    j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A3);
                } else {
                    lVarA.g();
                }
                l lVarA4 = z1.a(lVarA);
                z1.c(lVarA4, iA3, aVar3.c());
                z1.c(lVarA4, xVarF3, aVar3.e());
                Function2 function2B3 = aVar3.b();
                if (lVarA4.z() || !Intrinsics.e(lVarA4.N(), Integer.valueOf(iA4))) {
                    lVarA4.H(Integer.valueOf(iA4));
                    lVarA4.d(Integer.valueOf(iA4), function2B3);
                }
                z1.c(lVarA4, dVarE3, aVar3.d());
                androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.a;
                K1.I iB2 = t0.b(fVar.g(), aVar2.i(), lVarA, 48);
                int iA5 = j.a(lVarA, 0);
                x xVarF4 = lVarA.f();
                d dVarE4 = androidx.compose.ui.c.e(lVarA, aVar);
                Function0 function0A4 = aVar3.a();
                if (lVarA.B() == null) {
                    j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A4);
                } else {
                    lVarA.g();
                }
                l lVarA5 = z1.a(lVarA);
                z1.c(lVarA5, iB2, aVar3.c());
                z1.c(lVarA5, xVarF4, aVar3.e());
                Function2 function2B4 = aVar3.b();
                if (lVarA5.z() || !Intrinsics.e(lVarA5.N(), Integer.valueOf(iA5))) {
                    lVarA5.H(Integer.valueOf(iA5));
                    lVarA5.d(Integer.valueOf(iA5), function2B4);
                }
                z1.c(lVarA5, dVarE4, aVar3.d());
                d dVarF = z0.h.f(aVar, h.g(1), bg0.d.s(qVar.a(lVarA, i3), lVarA, 0), L0.g.c(h.g(f2)));
                K1.I iH2 = androidx.compose.foundation.layout.j.h(aVar2.o(), false);
                int iA6 = j.a(lVarA, 0);
                x xVarF5 = lVarA.f();
                d dVarE5 = androidx.compose.ui.c.e(lVarA, dVarF);
                Function0 function0A5 = aVar3.a();
                if (lVarA.B() == null) {
                    j.c();
                }
                lVarA.k();
                if (lVarA.z()) {
                    lVarA.T(function0A5);
                } else {
                    lVarA.g();
                }
                l lVarA6 = z1.a(lVarA);
                z1.c(lVarA6, iH2, aVar3.c());
                z1.c(lVarA6, xVarF5, aVar3.e());
                Function2 function2B5 = aVar3.b();
                if (lVarA6.z() || !Intrinsics.e(lVarA6.N(), Integer.valueOf(iA6))) {
                    lVarA6.H(Integer.valueOf(iA6));
                    lVarA6.d(Integer.valueOf(iA6), function2B5);
                }
                z1.c(lVarA6, dVarE5, aVar3.d());
                l1.b(i.a(C0761g.W, lVarA, 0), i0.j(aVar, h.g(10), h.g(f3)), qVar.a(lVarA, i3).m(), 0L, (z) null, E.D.e(), (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVarA, i3).a(), lVarA, 196656, 0, 65496);
                lVarA.i();
                l1.b(i.a(C0761g.Z, lVarA, 0), i0.m(aVar, h.g(6), 0.0f, 0.0f, 0.0f, 14, (Object) null), qVar.a(lVarA, i3).m(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVarA, i3).d(), lVarA, 48, 0, 65528);
                lVarA.i();
                l1.b(i.a(C0761g.a0, lVarA, 0), (d) null, qVar.a(lVarA, i3).m(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVarA, i3).d(), lVarA, 0, 0, 65530);
                lVarA.i();
                lVarA.p();
                str3 = str2;
                lVar2 = lVarA;
            } else {
                lVarA.s(-868202441);
                lVar2 = lVarA;
                str3 = str2;
                l1.b(str3, i0.m(aVar, h.g(f2), 0.0f, 0.0f, 0.0f, 14, (Object) null), qVar.a(lVarA, i3).m(), 0L, (z) null, (E) null, (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVarA, i3).d(), lVar2, ((i4 >> 3) & 14) | 48, 0, 65528);
                lVar2.p();
            }
            lVar2.i();
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: Q80.o
                public final Object invoke(Object obj, Object obj2) {
                    return C0967p.d(str, str3, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit d(String str, String str2, int i, l lVar, int i2) {
        c(str, str2, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final void e(InterfaceC0941a interfaceC0941a, e eVar, Function0<Unit> function0, Function0<Unit> function02, l lVar, final int i) {
        int i2;
        Function0<Unit> function03;
        final Function0<Unit> function04;
        final InterfaceC0941a interfaceC0941a2;
        final e eVar2;
        Intrinsics.j(interfaceC0941a, "uiState");
        Intrinsics.j(eVar, "navController");
        Intrinsics.j(function0, "onClickNavigation");
        Intrinsics.j(function02, "onClickToLogin");
        l lVarA = lVar.A(1865383350);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? lVarA.r(interfaceC0941a) : lVarA.P(interfaceC0941a) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(eVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(function0) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function02) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            interfaceC0941a2 = interfaceC0941a;
            eVar2 = eVar;
            function03 = function0;
            function04 = function02;
        } else {
            if (o.L()) {
                o.U(1865383350, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingTalkScreen (SameCiAnotherAccountNonMaskingTalkScreen.kt:66)");
            }
            lVarA.s(-1389315973);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Z80.b();
                lVarA.H(objN);
            }
            Z80.b bVar = (Z80.b) objN;
            lVarA.p();
            s lifecycle = ((B) lVarA.F(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit = Unit.a;
            lVarA.s(-1389310655);
            boolean zP = lVarA.P(lifecycle);
            Object objN2 = lVarA.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new M(lifecycle, bVar, null);
                lVarA.H(objN2);
            }
            lVarA.p();
            androidx.compose.runtime.O.g(unit, (Function2) objN2, lVarA, 6);
            function03 = function0;
            function04 = function02;
            interfaceC0941a2 = interfaceC0941a;
            eVar2 = eVar;
            kotlin.Function0.b(j1.c.e(-571955973, true, new b(bVar, function03, function02, interfaceC0941a, eVar), lVarA, 54), lVarA, 6);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            final Function0<Unit> function05 = function03;
            s0C.a(new Function2() { // from class: Q80.n
                public final Object invoke(Object obj, Object obj2) {
                    return C0967p.f(interfaceC0941a2, eVar2, function05, function04, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit f(InterfaceC0941a interfaceC0941a, e eVar, Function0 function0, Function0 function02, int i, l lVar, int i2) {
        e(interfaceC0941a, eVar, function0, function02, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
