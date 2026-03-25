package ry0;

import El0.d;
import El0.f;
import android.content.Context;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.B;
import androidx.lifecycle.s;
import androidx.navigation.e;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import iq.EnumC2825b;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import rx0.a;
import ry0.C0771q;
import ry0.C1578a;

/* JADX INFO: renamed from: Q80.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingRoute.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\t\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0001¢\u0006\u0004\b\t\u0010\n¨\u0006\r²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002"}, d2 = {"LJ80/q;", "viewModel", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameCiAccountMeEntity", "Landroidx/navigation/e;", "navController", "Lkotlin/Function0;", "", "navigateUp", "d", "(LJ80/q;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;Landroidx/navigation/e;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "LQ80/a;", "uiState", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C0964m {

    /* JADX INFO: renamed from: Q80.m$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingRouteKt$SameCiAnotherAccountNonMaskingRoute$1$1", f = "SameCiAnotherAccountNonMaskingRoute.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ SameCiAccountMeEntity D;
        public final /* synthetic */ C0771q E;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(SameCiAccountMeEntity sameCiAccountMeEntity, C0771q c0771q, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = sameCiAccountMeEntity;
            this.E = c0771q;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            SameCiAccountMeEntity sameCiAccountMeEntity = this.D;
            if (sameCiAccountMeEntity == null) {
                this.E.m2(false);
            } else {
                this.E.w2(sameCiAccountMeEntity);
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: Q80.m$b */
    /* JADX INFO: compiled from: SameCiAnotherAccountNonMaskingRoute.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[f.values().length];
            try {
                iArr[f.TALK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f.APP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            a = iArr;
        }
    }

    public static final void d(final C0771q c0771q, final SameCiAccountMeEntity sameCiAccountMeEntity, e eVar, Function0<Unit> function0, l lVar, final int i) {
        int i2;
        Function0<Unit> function02;
        final e eVar2;
        Intrinsics.j(c0771q, "viewModel");
        Intrinsics.j(eVar, "navController");
        Intrinsics.j(function0, "navigateUp");
        l lVarA = lVar.A(-2124843424);
        if ((i & 6) == 0) {
            i2 = (lVarA.P(c0771q) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= lVarA.P(sameCiAccountMeEntity) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= lVarA.P(eVar) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i & 3072) == 0) {
            i2 |= lVarA.P(function0) ? 2048 : 1024;
        }
        if ((i2 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            function02 = function0;
            eVar2 = eVar;
        } else {
            if (o.L()) {
                o.U(-2124843424, i2, -1, "com.kakaopay.account.sameci.presentation.another.account.SameCiAnotherAccountNonMaskingRoute (SameCiAnotherAccountNonMaskingRoute.kt:20)");
            }
            u1 u1VarC = J3.a.c(c0771q.k2(), (B) null, (s.b) null, (CoroutineContext) null, lVarA, 0, 7);
            final Context context = (Context) lVarA.F(AndroidCompositionLocals_androidKt.g());
            Unit unit = Unit.a;
            lVarA.s(-855027544);
            boolean zP = lVarA.P(sameCiAccountMeEntity) | lVarA.P(c0771q);
            Object objN = lVarA.N();
            if (zP || objN == l.a.a()) {
                objN = new M(sameCiAccountMeEntity, c0771q, null);
                lVarA.H(objN);
            }
            lVarA.p();
            O.g(unit, (Function2) objN, lVarA, 6);
            int i3 = b.a[d.a.f().ordinal()];
            if (i3 == 1) {
                function02 = function0;
                eVar2 = eVar;
                lVarA.s(-735765196);
                InterfaceC0941a interfaceC0941aE = e(u1VarC);
                lVarA.s(-855013914);
                boolean zP2 = lVarA.P(context);
                Object objN2 = lVarA.N();
                if (zP2 || objN2 == l.a.a()) {
                    objN2 = new Function0() { // from class: Q80.j
                        public final Object invoke() {
                            return C0964m.f(context);
                        }
                    };
                    lVarA.H(objN2);
                }
                lVarA.p();
                C0967p.e(interfaceC0941aE, eVar2, function02, (Function0) objN2, lVarA, (i2 >> 3) & 1008);
                lVarA.p();
            } else if (i3 != 2) {
                lVarA.s(-735216527);
                lVarA.p();
                function02 = function0;
                eVar2 = eVar;
            } else {
                lVarA.s(-855009139);
                InterfaceC0941a interfaceC0941aE2 = e(u1VarC);
                lVarA.s(-855004730);
                boolean zP3 = lVarA.P(context);
                Object objN3 = lVarA.N();
                if (zP3 || objN3 == l.a.a()) {
                    objN3 = new Function0() { // from class: Q80.k
                        public final Object invoke() {
                            return C0964m.g(context);
                        }
                    };
                    lVarA.H(objN3);
                }
                lVarA.p();
                C0953g.b(interfaceC0941aE2, eVar, (Function0) objN3, function0, lVarA, ((i2 >> 3) & 112) | (i2 & 7168));
                eVar2 = eVar;
                function02 = function0;
                lVarA.p();
            }
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            final Function0<Unit> function03 = function02;
            s0C.a(new Function2() { // from class: Q80.l
                public final Object invoke(Object obj, Object obj2) {
                    return C0964m.h(c0771q, sameCiAccountMeEntity, eVar2, function03, i, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final InterfaceC0941a e(u1<? extends InterfaceC0941a> u1Var) {
        return (InterfaceC0941a) u1Var.getValue();
    }

    public static final Unit f(Context context) {
        C1578a.e(context, null, 1, null);
        return Unit.a;
    }

    public static final Unit g(Context context) {
        C1578a.e(context, null, 1, null);
        return Unit.a;
    }

    public static final Unit h(C0771q c0771q, SameCiAccountMeEntity sameCiAccountMeEntity, e eVar, Function0 function0, int i, l lVar, int i2) {
        d(c0771q, sameCiAccountMeEntity, eVar, function0, lVar, G0.a(i | 1));
        return Unit.a;
    }
}
