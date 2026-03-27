package ry0;

import androidx.compose.foundation.layout.y0;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.d;
import androidx.lifecycle.B;
import androidx.lifecycle.s;
import bg0.p;
import bg0.q;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import iq.EnumC2825b;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.C0771q;
import ry0.InterfaceC0879d;
import v1.v0;
import z0.j;

/* JADX INFO: renamed from: P80.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiInitScreen.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aa\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e²\u0006\f\u0010\r\u001a\u00020\f8\nX\u008a\u0084\u0002"}, d2 = {"LJ80/q;", "viewModel", "Lkotlin/Function0;", "", "navigateToContacts", "Lkotlin/Function1;", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "navigateToDeRegisterPossible", "navigateToDeRegisterImpossible", "navigateToDeRegistrationInfo", "b", "(LJ80/q;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l;I)V", "LP80/d;", "uiState", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0878c {

    /* JADX INFO: renamed from: P80.c$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiInitScreen.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.SameCiInitScreenKt$SameCiInitScreen$1$1", f = "SameCiInitScreen.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ Function1<SameCiAccountMeEntity, Unit> E;
        public final /* synthetic */ Function1<SameCiAccountMeEntity, Unit> F;
        public final /* synthetic */ Function1<SameCiAccountMeEntity, Unit> G;
        public final /* synthetic */ u1<InterfaceC0879d> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public M(Function0<Unit> function0, Function1<? super SameCiAccountMeEntity, Unit> function1, Function1<? super SameCiAccountMeEntity, Unit> function12, Function1<? super SameCiAccountMeEntity, Unit> function13, u1<? extends InterfaceC0879d> u1Var, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = function0;
            this.E = function1;
            this.F = function12;
            this.G = function13;
            this.H = u1Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, this.G, this.H, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            InterfaceC0879d interfaceC0879dC = C0878c.c(this.H);
            if (!(interfaceC0879dC instanceof InterfaceC0879d.a)) {
                if (interfaceC0879dC instanceof InterfaceC0879d.b) {
                    this.D.invoke();
                } else if (interfaceC0879dC instanceof InterfaceC0879d.NavigateToDeRegisterPossible) {
                    this.E.invoke(((InterfaceC0879d.NavigateToDeRegisterPossible) interfaceC0879dC).getSameCiAccountMeEntity());
                } else if (interfaceC0879dC instanceof InterfaceC0879d.NavigateToDeRegisterImpossible) {
                    this.F.invoke(((InterfaceC0879d.NavigateToDeRegisterImpossible) interfaceC0879dC).getSameCiAccountMeEntity());
                } else {
                    if (!(interfaceC0879dC instanceof InterfaceC0879d.NavigateToDeRegistrationInfo)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.G.invoke(((InterfaceC0879d.NavigateToDeRegistrationInfo) interfaceC0879dC).getSameCiAccountMeEntity());
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    public static final void b(final C0771q c0771q, final Function0<Unit> function0, final Function1<? super SameCiAccountMeEntity, Unit> function1, final Function1<? super SameCiAccountMeEntity, Unit> function12, final Function1<? super SameCiAccountMeEntity, Unit> function13, l lVar, final int i) {
        int i2;
        Intrinsics.j(c0771q, "viewModel");
        Intrinsics.j(function0, "navigateToContacts");
        Intrinsics.j(function1, "navigateToDeRegisterPossible");
        Intrinsics.j(function12, "navigateToDeRegisterImpossible");
        Intrinsics.j(function13, "navigateToDeRegistrationInfo");
        l lVarA = lVar.A(94989522);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(c0771q) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(function0) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(function1) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function12) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= lVarA.P(function13) ? 16384 : 8192;
        }
        if ((i2 & 9363) == 9362 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(94989522, i2, -1, "com.kakaopay.account.sameci.presentation.SameCiInitScreen (SameCiInitScreen.kt:20)");
            }
            int i3 = i2;
            u1 u1VarC = J3.a.c(c0771q.p2(), (B) null, (s.b) null, (CoroutineContext) null, lVarA, 0, 7);
            InterfaceC0879d interfaceC0879dC = c(u1VarC);
            lVarA.s(2122724538);
            boolean zR = ((i3 & 57344) == 16384) | lVarA.r(u1VarC) | ((i3 & 112) == 32) | ((i3 & 896) == 256) | ((i3 & 7168) == 2048);
            Object objN = lVarA.N();
            if (zR || objN == l.a.a()) {
                M m = new M(function0, function1, function12, function13, u1VarC, null);
                lVarA.H(m);
                objN = m;
            }
            lVarA.p();
            O.g(interfaceC0879dC, (Function2) objN, lVarA, 0);
            p.b(y0.f(d.z0, 0.0f, 1, (Object) null), (v0) null, q.a.a(lVarA, q.b).b(), 0L, (j) null, 0.0f, C0876a.a.a(), lVarA, 1572870, 58);
            lVarA = lVarA;
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: P80.b
                public final Object invoke(Object obj, Object obj2) {
                    return C0878c.d(c0771q, function0, function1, function12, function13, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final InterfaceC0879d c(u1<? extends InterfaceC0879d> u1Var) {
        return (InterfaceC0879d) u1Var.getValue();
    }

    public static final Unit d(C0771q c0771q, Function0 function0, Function1 function1, Function1 function12, Function1 function13, int i, l lVar, int i2) {
        b(c0771q, function0, function1, function12, function13, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
