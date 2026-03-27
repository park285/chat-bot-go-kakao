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
import androidx.compose.foundation.layout.K0;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.q;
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
import j1.c;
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
import ry0.C0761g;
import ry0.C0953g;
import ry0.C1578a;
import ry0.InterfaceC0941a;
import v1.v0;
import z0.I;
import z1.b;

/* JADX INFO: renamed from: Q80.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a;\u0010\b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\f²\u0006\u000e\u0010\u000b\u001a\u00020\n8\n@\nX\u008a\u008e\u0002"}, d2 = {"LQ80/a;", "uiState", "Landroidx/navigation/e;", "navController", "Lkotlin/Function0;", "", "onClickToLogin", "onClickNavigation", "b", "(LQ80/a;Landroidx/navigation/e;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "", "tooltipShow", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0953g {

    /* JADX INFO: renamed from: Q80.g$a */
    /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class a implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Z80.a C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ Function0<Unit> E;
        public final /* synthetic */ InterfaceC0941a F;
        public final /* synthetic */ androidx.navigation.e G;

        /* JADX INFO: renamed from: Q80.g$a$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreenKt$SameCiAnotherAccountNonMaskingPayScreen$1$1$1", f = "SameCiAnotherAccountNonMaskingPayScreen.kt", l = {75, 77}, m = "invokeSuspend")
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
                    boolean r5 = ry0.C0953g.a.b(r5)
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
                throw new UnsupportedOperationException("Method not decompiled: ry0.C0953g.a.M.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
                return create(m, continuation).invokeSuspend(Unit.a);
            }
        }

        /* JADX INFO: renamed from: Q80.g$a$b, reason: from Kotlin metadata and case insensitive filesystem */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreenKt$SameCiAnotherAccountNonMaskingPayScreen$1$2$1", f = "SameCiAnotherAccountNonMaskingPayScreen.kt", l = {83}, m = "invokeSuspend")
        public static final class C0954b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ s D;
            public final /* synthetic */ Z80.a E;

            /* JADX INFO: renamed from: Q80.g$a$b$a, reason: from Kotlin metadata and collision with other inner class name */
            /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreenKt$SameCiAnotherAccountNonMaskingPayScreen$1$2$1$1", f = "SameCiAnotherAccountNonMaskingPayScreen.kt", l = {}, m = "invokeSuspend")
            public static final class C0125a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
                public int C;
                public final /* synthetic */ Z80.a D;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C0125a(Z80.a aVar, Continuation<? super C0125a> continuation) {
                    super(2, continuation);
                    this.D = aVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0125a(this.D, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    rx0.a.f();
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
            public C0954b(s sVar, Z80.a aVar, Continuation<? super C0954b> continuation) {
                super(2, continuation);
                this.D = sVar;
                this.E = aVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0954b(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    s sVar = this.D;
                    s.b bVar = s.b.RESUMED;
                    C0125a c0125a = new C0125a(this.E, null);
                    this.C = 1;
                    if (U.a(sVar, bVar, c0125a, this) == objF) {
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

        /* JADX INFO: renamed from: Q80.g$a$c */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        public static final class c implements Function2<l, Integer, Unit> {
            public final /* synthetic */ Z80.a C;
            public final /* synthetic */ Function0<Unit> D;

            public c(Z80.a aVar, Function0<Unit> function0) {
                this.C = aVar;
                this.D = function0;
            }

            public final void a(l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1190227795, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreen.<anonymous>.<anonymous> (SameCiAnotherAccountNonMaskingPayScreen.kt:90)");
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

        /* JADX INFO: renamed from: Q80.g$a$d */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class d implements Function2<l, Integer, Unit> {
            public final /* synthetic */ N C;
            public final /* synthetic */ Function0<Unit> D;
            public final /* synthetic */ Z80.a E;

            public d(N n, Function0<Unit> function0, Z80.a aVar) {
                this.C = n;
                this.D = function0;
                this.E = aVar;
            }

            public static final Unit c(Z80.a aVar, Function0 function0) {
                aVar.r();
                function0.invoke();
                return Unit.a;
            }

            public final void b(l lVar, int i) {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1056640884, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreen.<anonymous>.<anonymous> (SameCiAnotherAccountNonMaskingPayScreen.kt:123)");
                }
                float f = 16;
                androidx.compose.ui.d dVarK = A.k(K0.b(y0.h(i0.m(androidx.compose.ui.d.z0, h.g(f), 0.0f, h.g(f), h.g(f), 2, (Object) null), 0.0f, 1, (Object) null)), this.C);
                String strA = i.a(C0761g.V, lVar, 0);
                t.f fVar = new t.f((t.d) null, 1, (DefaultConstructorMarker) null);
                lVar.s(1382290336);
                boolean zR = lVar.r(this.D);
                final Z80.a aVar = this.E;
                final Function0<Unit> function0 = this.D;
                Object objN = lVar.N();
                if (zR || objN == l.a.a()) {
                    objN = new Function0() { // from class: Q80.h
                        public final Object invoke() {
                            return C0953g.a.d.c(aVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                Qf0.l.y((Function0) objN, fVar, dVarK, (String) null, (n) null, (I) null, (b) null, strA, 0, false, false, lVar, 0, 0, 1912);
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

        /* JADX INFO: renamed from: Q80.g$a$e */
        /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingPayScreen.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class e implements Function3<k0, l, Integer, Unit> {
            public final /* synthetic */ InterfaceC0941a C;
            public final /* synthetic */ androidx.navigation.e D;
            public final /* synthetic */ Context E;
            public final /* synthetic */ p0<Boolean> F;
            public final /* synthetic */ Z80.a G;

            public e(InterfaceC0941a interfaceC0941a, androidx.navigation.e eVar, Context context, p0<Boolean> p0Var, Z80.a aVar) {
                this.C = interfaceC0941a;
                this.D = eVar;
                this.E = context;
                this.F = p0Var;
                this.G = aVar;
            }

            public static final Unit c(Context context, String str, InterfaceC0941a interfaceC0941a, Z80.a aVar, p0 p0Var, int i) {
                C1578a.a(context, new Pair(str, ((InterfaceC0941a.Success) interfaceC0941a).getSameCiAccountMeEntity().c().get(i).getDisplayId()));
                a.k(p0Var, false);
                aVar.p();
                return Unit.a;
            }

            public final void b(k0 k0Var, l lVar, int i) {
                X xH;
                Intrinsics.j(k0Var, "it");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(122510740, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreen.<anonymous>.<anonymous> (SameCiAnotherAccountNonMaskingPayScreen.kt:97)");
                }
                final InterfaceC0941a interfaceC0941a = this.C;
                androidx.navigation.e eVar = this.D;
                final Context context = this.E;
                final p0<Boolean> p0Var = this.F;
                final Z80.a aVar = this.G;
                d.a aVar2 = androidx.compose.ui.d.z0;
                K1.I iA = q.a(androidx.compose.foundation.layout.f.a.h(), o1.c.a.k(), lVar, 0);
                int iA2 = j.a(lVar, 0);
                x xVarF = lVar.f();
                androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar, aVar2);
                g.a aVar3 = g.c0;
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
                z1.c(lVarA, iA, aVar3.c());
                z1.c(lVarA, xVarF, aVar3.e());
                Function2 function2B = aVar3.b();
                if (lVarA.z() || !Intrinsics.e(lVarA.N(), Integer.valueOf(iA2))) {
                    lVarA.H(Integer.valueOf(iA2));
                    lVarA.d(Integer.valueOf(iA2), function2B);
                }
                z1.c(lVarA, dVarE, aVar3.d());
                androidx.compose.foundation.layout.t tVar = androidx.compose.foundation.layout.t.a;
                float f = 24;
                androidx.compose.ui.d dVarM = i0.m(aVar2, h.g(f), h.g(16), h.g(f), 0.0f, 8, (Object) null);
                String strA = i.a(C0761g.Y, lVar, 0);
                bg0.q qVar = bg0.q.a;
                int i2 = bg0.q.b;
                l1.b(strA, dVarM, qVar.a(lVar, i2).m(), 0L, (z) null, E.D.e(), (p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i2).k(), lVar, 196608, 0, 65496);
                final String strA2 = i.a(C0761g.p0, lVar, 0);
                lVar.s(-15200129);
                if (interfaceC0941a instanceof InterfaceC0941a.Success) {
                    androidx.navigation.d dVarK = eVar.K();
                    if (dVarK != null && (xH = dVarK.h()) != null) {
                        xH.n("secure_me", ((InterfaceC0941a.Success) interfaceC0941a).getSameCiAccountMeEntity());
                    }
                    List<SameCiAccountMeItemEntity> listC = ((InterfaceC0941a.Success) interfaceC0941a).getSameCiAccountMeEntity().c();
                    lVar.s(-15186476);
                    boolean zP = lVar.P(context) | lVar.r(strA2) | lVar.P(interfaceC0941a) | lVar.r(p0Var);
                    Object objN = lVar.N();
                    if (zP || objN == l.a.a()) {
                        Function1 function1 = new Function1() { // from class: Q80.i
                            public final Object invoke(Object obj) {
                                return C0953g.a.e.c(context, strA2, interfaceC0941a, aVar, p0Var, ((Integer) obj).intValue());
                            }
                        };
                        lVar.H(function1);
                        objN = function1;
                    }
                    lVar.p();
                    kotlin.e.c(null, listC, (Function1) objN, lVar, 0, 1);
                }
                lVar.p();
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

        public a(Z80.a aVar, Function0<Unit> function0, Function0<Unit> function02, InterfaceC0941a interfaceC0941a, androidx.navigation.e eVar) {
            this.C = aVar;
            this.D = function0;
            this.E = function02;
            this.F = interfaceC0941a;
            this.G = eVar;
        }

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
                o.U(61493235, i, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreen.<anonymous> (SameCiAnotherAccountNonMaskingPayScreen.kt:58)");
            }
            Object[] objArr = new Object[0];
            lVar.s(943208645);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: Q80.f
                    public final Object invoke() {
                        return C0953g.a.i();
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            p0 p0Var = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN, lVar, 3072, 6);
            Context context = (Context) lVar.F(AndroidCompositionLocals_androidKt.g());
            N nB = O.b(new ag0.c(D.Top, ag0.g.Center, (ag0.d) null, (H) null, 12, (DefaultConstructorMarker) null), false, false, lVar, 432, 0);
            Boolean boolValueOf = Boolean.valueOf(j(p0Var));
            lVar.s(943221937);
            boolean zR = lVar.r(p0Var) | lVar.r(nB);
            Object objN2 = lVar.N();
            if (zR || objN2 == aVar.a()) {
                objN2 = new M(nB, p0Var, null);
                lVar.H(objN2);
            }
            lVar.p();
            androidx.compose.runtime.O.g(boolValueOf, (Function2) objN2, lVar, 0);
            s lifecycle = ((B) lVar.F(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit = Unit.a;
            lVar.s(943229976);
            boolean zP = lVar.P(lifecycle);
            Z80.a aVar2 = this.C;
            Object objN3 = lVar.N();
            if (zP || objN3 == aVar.a()) {
                objN3 = new C0954b(lifecycle, aVar2, null);
                lVar.H(objN3);
            }
            lVar.p();
            androidx.compose.runtime.O.g(unit, (Function2) objN3, lVar, 6);
            bg0.k.b(A.m(androidx.compose.ui.d.z0, new N[]{nB}), (D0) null, j1.c.e(-1190227795, true, new c(this.C, this.D), lVar, 54), j1.c.e(-1056640884, true, new d(nB, this.E, this.C), lVar, 54), (Function3) null, (Function2) null, 0, false, (Function3) null, false, (v0) null, 0.0f, 0L, 0L, 0L, 0L, 0L, j1.c.e(122510740, true, new e(this.F, this.G, context, p0Var, this.C), lVar, 54), lVar, 3456, 12582912, 131058);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            d((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    public static final void b(InterfaceC0941a interfaceC0941a, e eVar, Function0<Unit> function0, Function0<Unit> function02, l lVar, final int i) {
        int i2;
        Function0<Unit> function03;
        final Function0<Unit> function04;
        final InterfaceC0941a interfaceC0941a2;
        final e eVar2;
        Intrinsics.j(interfaceC0941a, "uiState");
        Intrinsics.j(eVar, "navController");
        Intrinsics.j(function0, "onClickToLogin");
        Intrinsics.j(function02, "onClickNavigation");
        l lVarA = lVar.A(-1464460434);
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
            function04 = function0;
            function03 = function02;
        } else {
            if (o.L()) {
                o.U(-1464460434, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingPayScreen (SameCiAnotherAccountNonMaskingPayScreen.kt:52)");
            }
            lVarA.s(1325546690);
            Object objN = lVarA.N();
            if (objN == l.a.a()) {
                objN = new Z80.a();
                lVarA.H(objN);
            }
            lVarA.p();
            function03 = function02;
            function04 = function0;
            interfaceC0941a2 = interfaceC0941a;
            eVar2 = eVar;
            kotlin.Function0.b(c.e(61493235, true, new a((Z80.a) objN, function03, function0, interfaceC0941a, eVar), lVarA, 54), lVarA, 6);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            final Function0<Unit> function05 = function03;
            s0C.a(new Function2() { // from class: Q80.e
                public final Object invoke(Object obj, Object obj2) {
                    return C0953g.c(interfaceC0941a2, eVar2, function04, function05, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit c(InterfaceC0941a interfaceC0941a, e eVar, Function0 function0, Function0 function02, int i, l lVar, int i2) {
        b(interfaceC0941a, eVar, function0, function02, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
