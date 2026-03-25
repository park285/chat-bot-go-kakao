package com.kakaopay.account.sameci.switching.presentation;

import Y80.j;
import Y80.r;
import android.content.Context;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.compose.animation.c;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.B;
import androidx.lifecycle.s;
import androidx.navigation.n;
import androidx.navigation.q;
import com.kakaopay.account.sameci.PaySameCiActivity;
import com.kakaopay.account.sameci.switching.presentation.c;
import com.kakaopay.account.sameci.switching.presentation.d;
import com.kakaopay.account.sameci.switching.presentation.f;
import com.kakaopay.auth.PayAuthActivity;
import d5.p;
import iq.EnumC2825b;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import r.k;
import ry0.C1203S;
import ry0.C1216X0;
import ry0.C1224a1;
import ry0.C1227b1;
import ry0.C1230c1;
import ry0.C1232d0;
import ry0.C1233d1;
import ry0.C1236e1;
import ry0.ExistAccountUiState;
import ry0.M;
import ry0.SwitchingLoadingUiState;
import y0.D;

/* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001al\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042!\u0010\u000e\u001a\u001d\u0012\u0013\u0012\u00110\n¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u00050\tH\u0003¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0014²\u0006\f\u0010\u0001\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00128\nX\u008a\u0084\u0002²\u0006\f\u0010\u0001\u001a\u00020\u00138\nX\u008a\u0084\u0002"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/f$a;", "uiState", "Lcom/kakaopay/account/sameci/switching/presentation/h;", "viewModel", "Lkotlin/Function0;", "", "onSwitchingCompleted", "onSwitchingCanceled", "onLoginWithExistId", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "tokenTransactionId", "onDuplicatedAccountCompleted", "j", "(Lcom/kakaopay/account/sameci/switching/presentation/f$a;Lcom/kakaopay/account/sameci/switching/presentation/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;I)V", "Lcom/kakaopay/account/sameci/switching/presentation/i;", "LX80/F1;", "LX80/i;", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class c {

    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivityKt$Available$1$1", f = "PayAccountSwitchingActivity.kt", l = {211}, m = "invokeSuspend")
    public static final class a extends SuspendLambda implements Function2<M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ h D;
        public final /* synthetic */ Context E;
        public final /* synthetic */ o.h<Intent, ActivityResult> F;
        public final /* synthetic */ o.h<Intent, ActivityResult> G;
        public final /* synthetic */ p H;

        /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.c$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class C0332a<T> implements uy0.h {
            public final /* synthetic */ Context C;
            public final /* synthetic */ o.h<Intent, ActivityResult> D;
            public final /* synthetic */ o.h<Intent, ActivityResult> E;
            public final /* synthetic */ p F;

            public C0332a(Context context, o.h<Intent, ActivityResult> hVar, o.h<Intent, ActivityResult> hVar2, p pVar) {
                this.C = context;
                this.D = hVar;
                this.E = hVar2;
                this.F = pVar;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(com.kakaopay.account.sameci.switching.presentation.d dVar, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
                if (dVar instanceof d.StratAuthForCurrentAccount) {
                    this.D.b(PayAuthActivity.a.f(PayAuthActivity.X, this.C, ((d.StratAuthForCurrentAccount) dVar).getAuthTransactionId(), (String) null, (String) null, (String) null, false, 0L, false, false, false, 1020, (Object) null));
                } else if (dVar instanceof d.StratAuthForExistAccount) {
                    this.E.b(PayAuthActivity.a.f(PayAuthActivity.X, this.C, ((d.StratAuthForExistAccount) dVar).getAuthTransactionId(), (String) null, (String) null, (String) null, false, 0L, false, false, false, 1020, (Object) null));
                } else if (Intrinsics.e(dVar, d.c.a)) {
                    androidx.navigation.e.b0(this.F, C1233d1.a.a(), (n) null, (q.a) null, 6, (Object) null);
                } else if (Intrinsics.e(dVar, d.a.a)) {
                    androidx.navigation.e.b0(this.F, C1230c1.a.a(), (n) null, (q.a) null, 6, (Object) null);
                } else if (Intrinsics.e(dVar, d.b.a)) {
                    androidx.navigation.e.b0(this.F, C1227b1.a.a(), (n) null, (q.a) null, 6, (Object) null);
                } else if (Intrinsics.e(dVar, d.C0334d.a)) {
                    androidx.navigation.e.b0(this.F, C1236e1.a.a(), (n) null, (q.a) null, 6, (Object) null);
                } else {
                    if (!Intrinsics.e(dVar, d.e.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Boxing.a(this.F.f0());
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, Context context, o.h<Intent, ActivityResult> hVar2, o.h<Intent, ActivityResult> hVar3, p pVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.D = hVar;
            this.E = context;
            this.F = hVar2;
            this.G = hVar3;
            this.H = pVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.D, this.E, this.F, this.G, this.H, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = rx0.a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                uy0.g<com.kakaopay.account.sameci.switching.presentation.d> gVarB = this.D.b();
                C0332a c0332a = new C0332a(this.E, this.F, this.G, this.H);
                this.C = 1;
                if (gVarB.collect(c0332a, this) == objF) {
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

    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
        public final /* synthetic */ f.Available C;
        public final /* synthetic */ h D;
        public final /* synthetic */ Function0<Unit> E;

        public b(f.Available available, h hVar, Function0<Unit> function0) {
            this.C = available;
            this.D = hVar;
            this.E = function0;
        }

        public static final Unit i(h hVar) {
            hVar.u2();
            return Unit.a;
        }

        public static final Unit j(h hVar) {
            hVar.v2();
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit k(Function0 function0) {
            function0.invoke();
            return Unit.a;
        }

        public final void d(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$composable");
            Intrinsics.j(dVar, "it");
            if (o.L()) {
                o.U(1075738849, i, -1, "com.kakaopay.account.sameci.switching.presentation.Available.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingActivity.kt:284)");
            }
            lVar.s(-1062642098);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new j();
                lVar.H(objN);
            }
            j jVar = (j) objN;
            lVar.p();
            f.Available available = this.C;
            lVar.s(-1062632541);
            boolean zP = lVar.P(this.D);
            final h hVar = this.D;
            Object objN2 = lVar.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: X80.z
                    public final Object invoke() {
                        return c.b.i(hVar);
                    }
                };
                lVar.H(objN2);
            }
            Function0 function0 = (Function0) objN2;
            lVar.p();
            lVar.s(-1062636383);
            boolean zP2 = lVar.P(this.D);
            final h hVar2 = this.D;
            Object objN3 = lVar.N();
            if (zP2 || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: X80.A
                    public final Object invoke() {
                        return c.b.j(hVar2);
                    }
                };
                lVar.H(objN3);
            }
            Function0 function02 = (Function0) objN3;
            lVar.p();
            lVar.s(-1062629228);
            boolean zR = lVar.r(this.E);
            final Function0<Unit> function03 = this.E;
            Object objN4 = lVar.N();
            if (zR || objN4 == aVar.a()) {
                objN4 = new Function0() { // from class: X80.B
                    public final Object invoke() {
                        return c.b.k(function03);
                    }
                };
                lVar.H(objN4);
            }
            lVar.p();
            com.kakaopay.account.sameci.switching.presentation.e.C(available, function0, function02, (Function0) objN4, jVar, lVar, 0, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            d((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class C0333c implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
        public final /* synthetic */ h C;
        public final /* synthetic */ p D;

        public C0333c(h hVar, p pVar) {
            this.C = hVar;
            this.D = pVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(h hVar) {
            hVar.t2();
            return Unit.a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(p pVar) {
            pVar.f0();
            return Unit.a;
        }

        public final void c(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$composable");
            Intrinsics.j(dVar, "it");
            if (o.L()) {
                o.U(1397227352, i, -1, "com.kakaopay.account.sameci.switching.presentation.Available.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingActivity.kt:302)");
            }
            lVar.s(-1062621778);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Y80.h();
                lVar.H(objN);
            }
            Y80.h hVar = (Y80.h) objN;
            lVar.p();
            lVar.s(-1062616182);
            boolean zP = lVar.P(this.C);
            final h hVar2 = this.C;
            Object objN2 = lVar.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: X80.C
                    public final Object invoke() {
                        return c.C0333c.d(hVar2);
                    }
                };
                lVar.H(objN2);
            }
            Function0 function0 = (Function0) objN2;
            lVar.p();
            lVar.s(-1062612645);
            boolean zP2 = lVar.P(this.D);
            final p pVar = this.D;
            Object objN3 = lVar.N();
            if (zP2 || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: X80.D
                    public final Object invoke() {
                        return c.C0333c.i(pVar);
                    }
                };
                lVar.H(objN3);
            }
            lVar.p();
            C1232d0.j(hVar, function0, (Function0) objN3, lVar, 0, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            c((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class d implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
        public final /* synthetic */ h C;
        public final /* synthetic */ p D;
        public final /* synthetic */ Context E;
        public final /* synthetic */ o.h<Intent, ActivityResult> F;

        public d(h hVar, p pVar, Context context, o.h<Intent, ActivityResult> hVar2) {
            this.C = hVar;
            this.D = pVar;
            this.E = context;
            this.F = hVar2;
        }

        public static final UnavailableConditionUiState d(u1<UnavailableConditionUiState> u1Var) {
            return (UnavailableConditionUiState) u1Var.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit i(p pVar) {
            pVar.f0();
            return Unit.a;
        }

        public static final Unit j(Context context, h hVar, o.h hVar2) {
            hVar2.b(PaySameCiActivity.INSTANCE.c(context, hVar.getTokenTransactionId(), PayAuthActivity.a.f(PayAuthActivity.X, context, "", (String) null, (String) null, (String) null, false, 0L, false, false, false, 1020, (Object) null)));
            return Unit.a;
        }

        public final void c(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$composable");
            Intrinsics.j(dVar, "it");
            if (o.L()) {
                o.U(1455209625, i, -1, "com.kakaopay.account.sameci.switching.presentation.Available.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingActivity.kt:316)");
            }
            u1 u1VarC = J3.a.c(this.C.o2(), (B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7);
            lVar.s(-1062603212);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new r();
                lVar.H(objN);
            }
            r rVar = (r) objN;
            lVar.p();
            UnavailableConditionUiState unavailableConditionUiStateD = d(u1VarC);
            lVar.s(-1062595909);
            boolean zP = lVar.P(this.D);
            final p pVar = this.D;
            Object objN2 = lVar.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: X80.E
                    public final Object invoke() {
                        return c.d.i(pVar);
                    }
                };
                lVar.H(objN2);
            }
            Function0 function0 = (Function0) objN2;
            lVar.p();
            lVar.s(-1062592293);
            boolean zP2 = lVar.P(this.E) | lVar.P(this.C) | lVar.P(this.F);
            final Context context = this.E;
            final h hVar = this.C;
            final o.h<Intent, ActivityResult> hVar2 = this.F;
            Object objN3 = lVar.N();
            if (zP2 || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: X80.F
                    public final Object invoke() {
                        return c.d.j(context, hVar, hVar2);
                    }
                };
                lVar.H(objN3);
            }
            lVar.p();
            g.f(unavailableConditionUiStateD, rVar, function0, (Function0) objN3, lVar, 0, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            c((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class e implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
        public final /* synthetic */ h C;
        public final /* synthetic */ Function0<Unit> D;

        public e(h hVar, Function0<Unit> function0) {
            this.C = hVar;
            this.D = function0;
        }

        public static final SwitchingLoadingUiState c(u1<SwitchingLoadingUiState> u1Var) {
            return (SwitchingLoadingUiState) u1Var.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(Function0 function0) {
            function0.invoke();
            return Unit.a;
        }

        public final void b(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$composable");
            Intrinsics.j(dVar, "it");
            if (o.L()) {
                o.U(1513191898, i, -1, "com.kakaopay.account.sameci.switching.presentation.Available.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingActivity.kt:339)");
            }
            u1 u1VarC = J3.a.c(this.C.m2(), (B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7);
            lVar.s(-1062571408);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Y80.l();
                lVar.H(objN);
            }
            Y80.l lVar2 = (Y80.l) objN;
            lVar.p();
            lVar.s(-1062568430);
            Object objN2 = lVar.N();
            if (objN2 == aVar.a()) {
                objN2 = new Y80.b();
                lVar.H(objN2);
            }
            Y80.b bVar2 = (Y80.b) objN2;
            lVar.p();
            SwitchingLoadingUiState switchingLoadingUiStateC = c(u1VarC);
            lVar.s(-1062559691);
            boolean zR = lVar.r(this.D);
            final Function0<Unit> function0 = this.D;
            Object objN3 = lVar.N();
            if (zR || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: X80.G
                    public final Object invoke() {
                        return c.e.d(function0);
                    }
                };
                lVar.H(objN3);
            }
            lVar.p();
            C1216X0.d(null, switchingLoadingUiStateC, lVar2, bVar2, (Function0) objN3, lVar, 0, 1);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            b((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f implements Function4<x0.b, androidx.navigation.d, l, Integer, Unit> {
        public final /* synthetic */ h C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ p E;

        public f(h hVar, Function0<Unit> function0, p pVar) {
            this.C = hVar;
            this.D = function0;
            this.E = pVar;
        }

        public static final ExistAccountUiState c(u1<ExistAccountUiState> u1Var) {
            return (ExistAccountUiState) u1Var.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit d(p pVar) {
            androidx.navigation.e.j0(pVar, C1224a1.a.a(), false, false, 4, (Object) null);
            return Unit.a;
        }

        public final void b(x0.b bVar, androidx.navigation.d dVar, l lVar, int i) {
            Intrinsics.j(bVar, "$this$composable");
            Intrinsics.j(dVar, "it");
            if (o.L()) {
                o.U(1571174171, i, -1, "com.kakaopay.account.sameci.switching.presentation.Available.<anonymous>.<anonymous>.<anonymous> (PayAccountSwitchingActivity.kt:354)");
            }
            u1 u1VarC = J3.a.c(this.C.j2(), (B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7);
            lVar.s(-1062550765);
            Object objN = lVar.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Y80.f();
                lVar.H(objN);
            }
            Y80.f fVar = (Y80.f) objN;
            lVar.p();
            ExistAccountUiState existAccountUiStateC = c(u1VarC);
            Function0<Unit> function0 = this.D;
            lVar.s(-1062541823);
            boolean zP = lVar.P(this.E);
            final p pVar = this.E;
            Object objN2 = lVar.N();
            if (zP || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: X80.H
                    public final Object invoke() {
                        return c.f.d(pVar);
                    }
                };
                lVar.H(objN2);
            }
            lVar.p();
            C1203S.k(existAccountUiStateC, fVar, function0, (Function0) objN2, lVar, 0, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            b((x0.b) obj, (androidx.navigation.d) obj2, (l) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
    }

    public static final void j(final f.Available available, final h hVar, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function1<? super String, Unit> function1, l lVar, final int i) {
        int i2;
        p pVar;
        int i3;
        int i4;
        boolean z;
        Context context;
        l lVar2;
        final h hVar2 = hVar;
        l lVarA = lVar.A(-414683521);
        if ((i & 6) == 0) {
            i2 = (lVarA.r(available) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(hVar2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(function0) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function02) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= lVarA.P(function03) ? Op.c.DELETED_ALL_CHAT_TYPE : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= lVarA.P(function1) ? 131072 : 65536;
        }
        if ((74899 & i2) == 74898 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(-414683521, i2, -1, "com.kakaopay.account.sameci.switching.presentation.Available (PayAccountSwitchingActivity.kt:181)");
            }
            p pVarD = f5.j.d(new q[0], lVarA, 0);
            Context context2 = (Context) lVarA.F(AndroidCompositionLocals_androidKt.g());
            k kVar = new k();
            lVarA.s(640598175);
            boolean zP = lVarA.P(hVar2);
            Object objN = lVarA.N();
            if (zP || objN == l.a.a()) {
                objN = new Function1() { // from class: X80.q
                    public final Object invoke(Object obj) {
                        return c.k(hVar2, (ActivityResult) obj);
                    }
                };
                lVarA.H(objN);
            }
            lVarA.p();
            o.h hVarA = o.c.a(kVar, (Function1) objN, lVarA, 0);
            k kVar2 = new k();
            lVarA.s(640609181);
            boolean zP2 = lVarA.P(hVar2);
            Object objN2 = lVarA.N();
            if (zP2 || objN2 == l.a.a()) {
                objN2 = new Function1() { // from class: X80.r
                    public final Object invoke(Object obj) {
                        return c.q(hVar2, (ActivityResult) obj);
                    }
                };
                lVarA.H(objN2);
            }
            lVarA.p();
            o.h hVarA2 = o.c.a(kVar2, (Function1) objN2, lVarA, 0);
            k kVar3 = new k();
            lVarA.s(640620125);
            boolean z2 = (458752 & i2) == 131072;
            Object objN3 = lVarA.N();
            if (z2 || objN3 == l.a.a()) {
                objN3 = new Function1() { // from class: X80.s
                    public final Object invoke(Object obj) {
                        return c.r(function1, (ActivityResult) obj);
                    }
                };
                lVarA.H(objN3);
            }
            lVarA.p();
            final o.h hVarA3 = o.c.a(kVar3, (Function1) objN3, lVarA, 0);
            lVarA.s(640633942);
            boolean zP3 = lVarA.P(hVar2) | lVarA.P(context2) | lVarA.P(hVarA) | lVarA.P(hVarA2) | lVarA.P(pVarD);
            Object objN4 = lVarA.N();
            if (zP3 || objN4 == l.a.a()) {
                pVar = pVarD;
                i3 = i2;
                i4 = Op.c.DELETED_ALL_CHAT_TYPE;
                z = false;
                objN4 = new a(hVar, context2, hVarA, hVarA2, pVar, null);
                hVar2 = hVar;
                context = context2;
                lVarA.H(objN4);
            } else {
                i3 = i2;
                context = context2;
                i4 = Op.c.DELETED_ALL_CHAT_TYPE;
                z = false;
                pVar = pVarD;
            }
            lVarA.p();
            O.g(hVar2, (Function2) objN4, lVarA, (i3 >> 3) & 14);
            String strA = C1224a1.a.a();
            lVarA.s(640694638);
            Object objN5 = lVarA.N();
            l.a aVar = l.a;
            if (objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: X80.t
                    public final Object invoke(Object obj) {
                        return c.s((androidx.compose.animation.c) obj);
                    }
                };
                lVarA.H(objN5);
            }
            Function1 function12 = (Function1) objN5;
            lVarA.p();
            lVarA.s(640701711);
            Object objN6 = lVarA.N();
            if (objN6 == aVar.a()) {
                objN6 = new Function1() { // from class: X80.u
                    public final Object invoke(Object obj) {
                        return c.l((androidx.compose.animation.c) obj);
                    }
                };
                lVarA.H(objN6);
            }
            Function1 function13 = (Function1) objN6;
            lVarA.p();
            lVarA.s(640709100);
            Object objN7 = lVarA.N();
            if (objN7 == aVar.a()) {
                objN7 = new Function1() { // from class: X80.v
                    public final Object invoke(Object obj) {
                        return c.m((androidx.compose.animation.c) obj);
                    }
                };
                lVarA.H(objN7);
            }
            Function1 function14 = (Function1) objN7;
            lVarA.p();
            lVarA.s(640716365);
            Object objN8 = lVarA.N();
            if (objN8 == aVar.a()) {
                objN8 = new Function1() { // from class: X80.w
                    public final Object invoke(Object obj) {
                        return c.n((androidx.compose.animation.c) obj);
                    }
                };
                lVarA.H(objN8);
            }
            Function1 function15 = (Function1) objN8;
            lVarA.p();
            lVarA.s(640725625);
            boolean zP4 = ((i3 & 14) == 4 ? true : z) | lVarA.P(hVar2) | ((i3 & 7168) == 2048 ? true : z) | lVarA.P(pVar) | lVarA.P(context) | lVarA.P(hVarA3) | ((i3 & 896) == 256 ? true : z) | ((57344 & i3) != i4 ? z : true);
            Object objN9 = lVarA.N();
            if (zP4 || objN9 == aVar.a()) {
                final p pVar2 = pVar;
                final Context context3 = context;
                Function1 function16 = new Function1() { // from class: X80.x
                    public final Object invoke(Object obj) {
                        return c.o(available, hVar2, function02, pVar2, context3, hVarA3, function0, function03, (d5.o) obj);
                    }
                };
                pVar = pVar2;
                lVarA.H(function16);
                objN9 = function16;
            }
            lVarA.p();
            lVar2 = lVarA;
            f5.k.b(pVar, strA, (androidx.compose.ui.d) null, (o1.c) null, (String) null, function12, function13, function14, function15, (Function1) objN9, lVar2, 115015728, 28);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: X80.y
                public final Object invoke(Object obj, Object obj2) {
                    return c.p(available, hVar, function0, function02, function03, function1, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit k(h hVar, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            String stringExtra = intentA != null ? intentA.getStringExtra("RESULT_AUTH_TRANSACTION_UUID") : null;
            if (stringExtra == null) {
                stringExtra = "";
            }
            hVar.p2(stringExtra);
        }
        return Unit.a;
    }

    public static final androidx.compose.animation.h l(androidx.compose.animation.c cVar) {
        Intrinsics.j(cVar, "$this$NavHost");
        return androidx.compose.animation.c.e(cVar, c.a.a.e(), y0.j.n(300, 0, (D) null, 6, (Object) null), (Function1) null, 4, (Object) null);
    }

    public static final androidx.compose.animation.g m(androidx.compose.animation.c cVar) {
        Intrinsics.j(cVar, "$this$NavHost");
        return androidx.compose.animation.c.c(cVar, c.a.a.b(), y0.j.n(300, 0, (D) null, 6, (Object) null), (Function1) null, 4, (Object) null);
    }

    public static final androidx.compose.animation.h n(androidx.compose.animation.c cVar) {
        Intrinsics.j(cVar, "$this$NavHost");
        return androidx.compose.animation.c.e(cVar, c.a.a.b(), y0.j.n(300, 0, (D) null, 6, (Object) null), (Function1) null, 4, (Object) null);
    }

    public static final Unit o(f.Available available, h hVar, Function0 function0, p pVar, Context context, o.h hVar2, Function0 function02, Function0 function03, d5.o oVar) {
        Intrinsics.j(oVar, "$this$NavHost");
        f5.i.b(oVar, C1224a1.a.a(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(1075738849, true, new b(available, hVar, function0)), 126, (Object) null);
        f5.i.b(oVar, C1233d1.a.a(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(1397227352, true, new C0333c(hVar, pVar)), 126, (Object) null);
        f5.i.b(oVar, C1236e1.a.a(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(1455209625, true, new d(hVar, pVar, context, hVar2)), 126, (Object) null);
        f5.i.b(oVar, C1227b1.a.a(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(1513191898, true, new e(hVar, function02)), 126, (Object) null);
        f5.i.b(oVar, C1230c1.a.a(), (List) null, (List) null, (Function1) null, (Function1) null, (Function1) null, (Function1) null, j1.c.c(1571174171, true, new f(hVar, function03, pVar)), 126, (Object) null);
        return Unit.a;
    }

    public static final Unit p(f.Available available, h hVar, Function0 function0, Function0 function02, Function0 function03, Function1 function1, int i, l lVar, int i2) {
        j(available, hVar, function0, function02, function03, function1, lVar, G0.a(i | 1));
        return Unit.a;
    }

    public static final Unit q(h hVar, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            String stringExtra = intentA != null ? intentA.getStringExtra("RESULT_AUTH_TRANSACTION_UUID") : null;
            if (stringExtra == null) {
                stringExtra = "";
            }
            hVar.q2(stringExtra);
        }
        return Unit.a;
    }

    public static final Unit r(Function1 function1, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            Intent intentA = activityResult.a();
            String stringExtra = intentA != null ? intentA.getStringExtra("token_transaction_id") : null;
            if (stringExtra != null && (!StringsKt__StringsKt.z0(stringExtra))) {
                function1.invoke(stringExtra);
            }
        }
        return Unit.a;
    }

    public static final androidx.compose.animation.g s(androidx.compose.animation.c cVar) {
        Intrinsics.j(cVar, "$this$NavHost");
        return androidx.compose.animation.c.c(cVar, c.a.a.e(), y0.j.n(300, 0, (D) null, 6, (Object) null), (Function1) null, 4, (Object) null);
    }
}
