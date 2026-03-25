package ry0;

import F0.n;
import Fg0.m0;
import Gg0.m;
import Gl0.w;
import M1.g;
import O80.SameCiAccountAuthRequestEntity;
import Of0.N;
import Of0.m;
import Qf0.t;
import Qf0.v;
import Qf0.x;
import Rf0.p;
import Rf0.q;
import U0.D0;
import U0.l1;
import V1.V;
import Z80.r;
import a2.A;
import a2.E;
import a2.z;
import android.content.Intent;
import androidx.activity.result.ActivityResult;
import androidx.compose.foundation.layout.K0;
import androidx.compose.foundation.layout.f;
import androidx.compose.foundation.layout.i0;
import androidx.compose.foundation.layout.k0;
import androidx.compose.foundation.layout.y0;
import androidx.compose.foundation.selection.b;
import androidx.compose.runtime.G0;
import androidx.compose.runtime.O;
import androidx.compose.runtime.S0;
import androidx.compose.runtime.i1;
import androidx.compose.runtime.j;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.p0;
import androidx.compose.runtime.u1;
import androidx.compose.runtime.z1;
import androidx.compose.ui.d;
import androidx.compose.ui.graphics.vector.VectorPainter;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.lifecycle.B;
import androidx.lifecycle.U;
import androidx.lifecycle.X;
import androidx.lifecycle.s;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeEntity;
import com.kakaopay.account.sameci.domain.entity.SameCiAccountMeItemEntity;
import com.kakaopay.fit.compose.module.bottomsheet.internal.q0;
import dg0.A0;
import dg0.r0;
import g2.k;
import iq.EnumC2825b;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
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
import o1.c;
import rx0.a;
import ry0.C0761g;
import ry0.C0771q;
import ry0.C1038z;
import ry0.C1578a;
import ry0.InterfaceC1011D;
import ry0.InterfaceC1012E;
import v1.t0;
import v1.v0;
import z0.I;

/* JADX INFO: renamed from: T80.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aa\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001aA\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001aQ\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a_\u0010 \u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b \u0010!¨\u0006(²\u0006\f\u0010#\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\u000e\u0010$\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u0017\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010%\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010&\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010'\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, d2 = {"LJ80/q;", "viewModel", "Landroidx/navigation/e;", "navController", "Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;", "sameCiAccountMeEntity", "", "isVisibleInfoButton", "Landroid/content/Intent;", "authIntent", "Lkotlin/Function0;", "", "navigateUp", "navigateToDeRegister", "navigateToNotice", "E", "(LJ80/q;Landroidx/navigation/e;Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;ZLandroid/content/Intent;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "", "message", "onConfirm", "onDismiss", "d0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "isVisibleSecureMe", "LZ80/g;", "tracker", "onClickNavigation", "onClickMaskingInfo", "onClickContinue", "w", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;ZLZ80/g;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "onClickBottomSheetShow", "W", "(Lcom/kakaopay/account/sameci/domain/entity/SameCiAccountMeEntity;ZLZ80/g;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/l;I)V", "LT80/E;", "uiState", "authTransactionId", "bottomSheetState", "signupLimitGuideChecked", "showDialog", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class C1038z {

    /* JADX INFO: renamed from: T80.z$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoRouteKt$SameCiDeRegistrationInfoRoute$2$1", f = "SameCiDeRegistrationInfoRoute.kt", l = {}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ u1<InterfaceC1012E> D;
        public final /* synthetic */ Function0<Unit> E;
        public final /* synthetic */ o.h<Intent, ActivityResult> F;
        public final /* synthetic */ Intent G;
        public final /* synthetic */ p0<String> H;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public M(u1<? extends InterfaceC1012E> u1Var, Function0<Unit> function0, o.h<Intent, ActivityResult> hVar, Intent intent, p0<String> p0Var, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = u1Var;
            this.E = function0;
            this.F = hVar;
            this.G = intent;
            this.H = p0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, this.E, this.F, this.G, this.H, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            SameCiAccountAuthRequestEntity entity;
            a.f();
            if (this.C != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.b(obj);
            InterfaceC1012E interfaceC1012EF = C1038z.F(this.D);
            if ((interfaceC1012EF instanceof InterfaceC1012E.Deactivate) && (entity = ((InterfaceC1012E.Deactivate) interfaceC1012EF).getEntity()) != null) {
                Function0<Unit> function0 = this.E;
                o.h<Intent, ActivityResult> hVar = this.F;
                Intent intent = this.G;
                p0<String> p0Var = this.H;
                C1038z.S(p0Var, entity.getAuthTransactionId());
                if (entity.getCompleted()) {
                    function0.invoke();
                } else {
                    intent.putExtra("transaction_uuid", C1038z.Q(p0Var));
                    hVar.b(intent);
                }
            }
            return Unit.a;
        }

        public final Object invoke(ry0.M m, Continuation<? super Unit> continuation) {
            return create(m, continuation).invokeSuspend(Unit.a);
        }
    }

    /* JADX INFO: renamed from: T80.z$b, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoRouteKt$SameCiDeRegistrationInfoRoute$3$1", f = "SameCiDeRegistrationInfoRoute.kt", l = {175}, m = "invokeSuspend")
    public static final class C1039b extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ B D;
        public final /* synthetic */ C0771q E;
        public final /* synthetic */ r F;

        /* JADX INFO: renamed from: T80.z$b$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoRouteKt$SameCiDeRegistrationInfoRoute$3$1$1", f = "SameCiDeRegistrationInfoRoute.kt", l = {176}, m = "invokeSuspend")
        public static final class C0163a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ C0771q D;
            public final /* synthetic */ r E;

            /* JADX INFO: renamed from: T80.z$b$a$a */
            /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
            @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"LT80/D;", "event", "", "<anonymous>", "(LT80/D;)V"}, k = 3, mv = {2, 1, 0})
            @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoRouteKt$SameCiDeRegistrationInfoRoute$3$1$1$1", f = "SameCiDeRegistrationInfoRoute.kt", l = {}, m = "invokeSuspend")
            public static final class a extends SuspendLambda implements Function2<InterfaceC1011D, Continuation<? super Unit>, Object> {
                public int C;
                public /* synthetic */ Object D;
                public final /* synthetic */ r E;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(r rVar, Continuation<? super a> continuation) {
                    super(2, continuation);
                    this.E = rVar;
                }

                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC1011D interfaceC1011D, Continuation<? super Unit> continuation) {
                    return create(interfaceC1011D, continuation).invokeSuspend(Unit.a);
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    a aVar = new a(this.E, continuation);
                    aVar.D = obj;
                    return aVar;
                }

                /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
                public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
                    rx0.a.f();
                    if (this.C != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.b(obj);
                    if (!(((InterfaceC1011D) this.D) instanceof InterfaceC1011D.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    ((Z80.g) this.E).i();
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0163a(C0771q c0771q, r rVar, Continuation<? super C0163a> continuation) {
                super(2, continuation);
                this.D = c0771q;
                this.E = rVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0163a(this.D, this.E, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object objF = rx0.a.f();
                int i = this.C;
                if (i == 0) {
                    ResultKt.b(obj);
                    uy0.g<InterfaceC1011D> gVarN2 = this.D.n2();
                    a aVar = new a(this.E, null);
                    this.C = 1;
                    if (uy0.i.l(gVarN2, aVar, this) == objF) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C1039b(B b, C0771q c0771q, r rVar, Continuation<? super C1039b> continuation) {
            super(2, continuation);
            this.D = b;
            this.E = c0771q;
            this.F = rVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1039b(this.D, this.E, this.F, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                B b = this.D;
                s.b bVar = s.b.STARTED;
                C0163a c0163a = new C0163a(this.E, this.F, null);
                this.C = 1;
                if (U.b(b, bVar, c0163a, this) == objF) {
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

    /* JADX INFO: renamed from: T80.z$c, reason: from Kotlin metadata and case insensitive filesystem */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoRouteKt$SameCiDeRegistrationInfoScreen$1$1", f = "SameCiDeRegistrationInfoRoute.kt", l = {299}, m = "invokeSuspend")
    public static final class C1040c extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ s D;
        public final /* synthetic */ Z80.g E;

        /* JADX INFO: renamed from: T80.z$c$a, reason: from Kotlin metadata and collision with other inner class name */
        /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
        @DebugMetadata(c = "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoRouteKt$SameCiDeRegistrationInfoScreen$1$1$1", f = "SameCiDeRegistrationInfoRoute.kt", l = {}, m = "invokeSuspend")
        public static final class C0164a extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
            public int C;
            public final /* synthetic */ Z80.g D;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0164a(Z80.g gVar, Continuation<? super C0164a> continuation) {
                super(2, continuation);
                this.D = gVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0164a(this.D, continuation);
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
        public C1040c(s sVar, Z80.g gVar, Continuation<? super C1040c> continuation) {
            super(2, continuation);
            this.D = sVar;
            this.E = gVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C1040c(this.D, this.E, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                s sVar = this.D;
                s.b bVar = s.b.RESUMED;
                C0164a c0164a = new C0164a(this.E, null);
                this.C = 1;
                if (U.a(sVar, bVar, c0164a, this) == objF) {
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

    /* JADX INFO: renamed from: T80.z$d */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class d implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Z80.g C;
        public final /* synthetic */ Function0<Unit> D;

        public d(Z80.g gVar, Function0<Unit> function0) {
            this.C = gVar;
            this.D = function0;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1103344224, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen.<anonymous> (SameCiDeRegistrationInfoRoute.kt:312)");
            }
            u.d(this.C, true, false, this.D, null, lVar, 48, 20);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: T80.z$e */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class e implements Function2<l, Integer, Unit> {
        public final /* synthetic */ Function1<Boolean, Unit> C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ Z80.g E;
        public final /* synthetic */ Function0<Unit> F;
        public final /* synthetic */ p0<Boolean> G;

        /* JADX INFO: renamed from: T80.z$e$a */
        /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
            public final /* synthetic */ Function1<Boolean, Unit> C;
            public final /* synthetic */ Function0<Unit> D;
            public final /* synthetic */ Z80.g E;
            public final /* synthetic */ Function0<Unit> F;
            public final /* synthetic */ p0<Boolean> G;

            /* JADX INFO: renamed from: T80.z$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            @SourceDebugExtension
            public static final class C0165a implements Function3<androidx.compose.foundation.layout.l, l, Integer, Unit> {
                public final /* synthetic */ Function1<Boolean, Unit> C;
                public final /* synthetic */ p0<Boolean> D;

                /* JADX WARN: Multi-variable type inference failed */
                public C0165a(Function1<? super Boolean, Unit> function1, p0<Boolean> p0Var) {
                    this.C = function1;
                    this.D = p0Var;
                }

                public final void a(androidx.compose.foundation.layout.l lVar, l lVar2, int i) {
                    Intrinsics.j(lVar, "$this$FitRow2");
                    if ((i & 17) == 16 && lVar2.c()) {
                        lVar2.m();
                        return;
                    }
                    if (o.L()) {
                        o.U(1304689476, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen.<anonymous>.<anonymous>.<anonymous> (SameCiDeRegistrationInfoRoute.kt:422)");
                    }
                    p.x(C1038z.Y(this.D), this.C, i0.m(androidx.compose.ui.d.z0, 0.0f, j2.h.g(2), 0.0f, 0.0f, 13, (Object) null), false, false, (n) null, (Rf0.d) null, (q) null, lVar2, 24960, 232);
                    if (o.L()) {
                        o.T();
                    }
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    a((androidx.compose.foundation.layout.l) obj, (l) obj2, ((Number) obj3).intValue());
                    return Unit.a;
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(Function1<? super Boolean, Unit> function1, Function0<Unit> function0, Z80.g gVar, Function0<Unit> function02, p0<Boolean> p0Var) {
                this.C = function1;
                this.D = function0;
                this.E = gVar;
                this.F = function02;
                this.G = p0Var;
            }

            public static final Unit c(Z80.g gVar, Function0 function0) {
                gVar.l();
                function0.invoke();
                return Unit.a;
            }

            public final void b(androidx.compose.foundation.layout.s sVar, l lVar, int i) {
                Intrinsics.j(sVar, "$this$FitFloatingButtonColumn");
                if ((i & 17) == 16 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-949367486, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen.<anonymous>.<anonymous> (SameCiDeRegistrationInfoRoute.kt:413)");
                }
                d.a aVar = androidx.compose.ui.d.z0;
                Jg0.e.d(this.D, b.c(aVar, C1038z.Y(this.G), false, T1.i.h(T1.i.b.b()), this.C, 2, (Object) null), false, (T1.i) null, (k0) null, (n) null, (I) null, (c) null, (c) null, j1.c.e(1304689476, true, new C0165a(this.C, this.G), lVar, 54), (Function3) null, C1013a.a.a(), lVar, 805306368, 48, 1532);
                androidx.compose.ui.d dVarB = K0.b(y0.h(i0.i(aVar, j2.h.g(16)), 0.0f, 1, (Object) null));
                String strA = R1.i.a(C0761g.r0, lVar, 0);
                t.f fVar = new t.f((t.d) null, 1, (DefaultConstructorMarker) null);
                boolean zY = C1038z.Y(this.G);
                lVar.s(1980160055);
                boolean zP = lVar.P(this.E) | lVar.r(this.F);
                final Z80.g gVar = this.E;
                final Function0<Unit> function0 = this.F;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: T80.A
                        public final Object invoke() {
                            return C1038z.e.a.c(gVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                Qf0.l.y((Function0) objN, fVar, dVarB, (String) null, (n) null, (I) null, (z1.b) null, strA, 0, zY, false, lVar, 0, 0, 1400);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                b((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super Boolean, Unit> function1, Function0<Unit> function0, Z80.g gVar, Function0<Unit> function02, p0<Boolean> p0Var) {
            this.C = function1;
            this.D = function0;
            this.E = gVar;
            this.F = function02;
            this.G = p0Var;
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1960330529, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen.<anonymous> (SameCiDeRegistrationInfoRoute.kt:408)");
            }
            Pf0.e.f(true, bg0.q.a.a(lVar, bg0.q.b).c(), (androidx.compose.ui.d) null, j1.c.e(-949367486, true, new a(this.C, this.D, this.E, this.F, this.G), lVar, 54), lVar, 3078, 4);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: T80.z$f */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class f implements Function3<k0, l, Integer, Unit> {
        public final /* synthetic */ Z80.g C;
        public final /* synthetic */ Function0<Unit> D;
        public final /* synthetic */ boolean E;
        public final /* synthetic */ SameCiAccountMeEntity F;
        public final /* synthetic */ Function0<Unit> G;

        /* JADX INFO: renamed from: T80.z$f$a */
        /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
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
                    o.U(1223468100, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen.<anonymous>.<anonymous>.<anonymous> (SameCiDeRegistrationInfoRoute.kt:354)");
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

        /* JADX INFO: renamed from: T80.z$f$b */
        /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class b implements Function3<x0.f, l, Integer, Unit> {
            public final /* synthetic */ Z80.g C;
            public final /* synthetic */ Function0<Unit> D;

            public b(Z80.g gVar, Function0<Unit> function0) {
                this.C = gVar;
                this.D = function0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final Unit c(Z80.g gVar, Function0 function0) {
                gVar.f();
                function0.invoke();
                return Unit.a;
            }

            public final void b(x0.f fVar, l lVar, int i) {
                Intrinsics.j(fVar, "$this$AnimatedVisibility");
                if (o.L()) {
                    o.U(-1364179865, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen.<anonymous>.<anonymous>.<anonymous> (SameCiDeRegistrationInfoRoute.kt:364)");
                }
                androidx.compose.ui.d dVarM = i0.m(androidx.compose.ui.d.z0, 0.0f, j2.h.g(16), 0.0f, 0.0f, 13, (Object) null);
                String strA = R1.i.a(C0761g.x0, lVar, 0);
                x.e eVar = x.e.a;
                t.e eVar2 = new t.e((t.d) null, 1, (DefaultConstructorMarker) null);
                v vVar = v.a;
                t.e eVar3 = new t.e((t.d) null, 1, (DefaultConstructorMarker) null);
                bg0.q qVar = bg0.q.a;
                int i2 = bg0.q.b;
                Qf0.u uVarH = vVar.h(eVar3, V.e(qVar.c(lVar, i2).b(), qVar.a(lVar, i2).m(), 0L, (E) null, (z) null, (A) null, (a2.p) null, (String) null, 0L, (g2.a) null, (g2.o) null, (c2.e) null, 0L, (k) null, (t0) null, (x1.g) null, 0, 0, 0L, (g2.q) null, (V1.B) null, (g2.h) null, 0, 0, (g2.s) null, 16777214, (Object) null), (E) null, 0.0f, lVar, v.b << 12, 12);
                VectorPainter vectorPainterG = A1.q.g(A0.a(dg0.a.a), lVar, 0);
                lVar.s(104281761);
                boolean zP = lVar.P(this.C) | lVar.r(this.D);
                final Z80.g gVar = this.C;
                final Function0<Unit> function0 = this.D;
                Object objN = lVar.N();
                if (zP || objN == l.a.a()) {
                    objN = new Function0() { // from class: T80.C
                        public final Object invoke() {
                            return C1038z.f.b.c(gVar, function0);
                        }
                    };
                    lVar.H(objN);
                }
                lVar.p();
                Qf0.l.l((Function0) objN, "", eVar, eVar2, dVarM, (Qf0.n) null, (Qf0.q) null, uVarH, (n) null, (I) null, vectorPainterG, strA, 0, false, false, lVar, 25008, VectorPainter.P, 29536);
                if (o.L()) {
                    o.T();
                }
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                b((x0.f) obj, (l) obj2, ((Number) obj3).intValue());
                return Unit.a;
            }
        }

        public f(Z80.g gVar, Function0<Unit> function0, boolean z, SameCiAccountMeEntity sameCiAccountMeEntity, Function0<Unit> function02) {
            this.C = gVar;
            this.D = function0;
            this.E = z;
            this.F = sameCiAccountMeEntity;
            this.G = function02;
        }

        public static final Unit c(Z80.g gVar, Function0 function0) {
            gVar.k();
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
                o.U(-1886348007, i2, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen.<anonymous> (SameCiDeRegistrationInfoRoute.kt:319)");
            }
            d.a aVar = androidx.compose.ui.d.z0;
            androidx.compose.ui.d dVarF = androidx.compose.foundation.e.f(i0.m(aVar, 0.0f, 0.0f, 0.0f, k0Var.a(), 7, (Object) null), androidx.compose.foundation.e.c(0, lVar, 0, 1), false, (D0.o) null, false, 14, (Object) null);
            final Z80.g gVar = this.C;
            final Function0<Unit> function0 = this.D;
            boolean z = this.E;
            SameCiAccountMeEntity sameCiAccountMeEntity = this.F;
            Function0<Unit> function02 = this.G;
            androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.f.a;
            f.m mVarH = fVar.h();
            c.a aVar2 = c.a;
            K1.I iA = androidx.compose.foundation.layout.q.a(mVarH, aVar2.k(), lVar, 0);
            int iA2 = j.a(lVar, 0);
            androidx.compose.runtime.x xVarF = lVar.f();
            androidx.compose.ui.d dVarE = androidx.compose.ui.c.e(lVar, dVarF);
            g.a aVar3 = M1.g.c0;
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
            float f = 16;
            float f2 = 24;
            androidx.compose.ui.d dVarM = i0.m(aVar, j2.h.g(f2), j2.h.g(f), j2.h.g(f2), 0.0f, 8, (Object) null);
            String strA = R1.i.a(C0761g.C0, lVar, 0);
            bg0.q qVar = bg0.q.a;
            int i3 = bg0.q.b;
            l1.b(strA, dVarM, qVar.a(lVar, i3).m(), 0L, (z) null, E.D.e(), (a2.p) null, 0L, (k) null, (g2.j) null, 0L, 0, false, 0, 0, (Function1) null, qVar.c(lVar, i3).k(), lVar, 196608, 0, 65496);
            androidx.compose.ui.d dVarM2 = i0.m(aVar, j2.h.g(20), j2.h.g(12), 0.0f, 0.0f, 12, (Object) null);
            A1.d dVarA = r0.a(dg0.a.a);
            String strA2 = R1.i.a(C0761g.B0, lVar, 0);
            long jU = qVar.a(lVar, i3).u();
            lVar.s(1980006453);
            boolean zP = lVar.P(gVar) | lVar.r(function0);
            Object objN = lVar.N();
            if (zP || objN == l.a.a()) {
                objN = new Function0() { // from class: T80.B
                    public final Object invoke() {
                        return C1038z.f.c(gVar, function0);
                    }
                };
                lVar.H(objN);
            }
            lVar.p();
            Of0.M.n(strA2, (Function0) objN, dVarM2, false, (V) null, (N) null, (String) null, false, true, dVarA, (A1.d) null, jU, lVar, 100666368, 0, 1264);
            float f3 = 32;
            Jg0.e.c(androidx.compose.foundation.a.c(i0.m(aVar, j2.h.g(f2), j2.h.g(f3), j2.h.g(f2), 0.0f, 8, (Object) null), qVar.a(lVar, i3).e(), L0.g.c(j2.h.g(f))), (Function0) null, false, (T1.i) null, i0.b(Jg0.a.a.c(), j2.h.g(4)), (n) null, (I) null, (c) null, (c) null, (c) null, (Function3) null, (Function3) null, j1.c.e(1223468100, true, new a(sameCiAccountMeEntity), lVar, 54), lVar, 0, 384, 4078);
            x0.e.d(tVar, z, tVar.b(aVar, aVar2.g()), (androidx.compose.animation.g) null, (androidx.compose.animation.h) null, (String) null, j1.c.e(-1364179865, true, new b(gVar, function02), lVar, 54), lVar, 1572870, 28);
            androidx.compose.ui.d dVarM3 = i0.m(aVar, j2.h.g(f2), j2.h.g(f3), j2.h.g(f2), 0.0f, 8, (Object) null);
            K1.I iA3 = androidx.compose.foundation.layout.q.a(fVar.h(), aVar2.k(), lVar, 0);
            int iA4 = j.a(lVar, 0);
            androidx.compose.runtime.x xVarF2 = lVar.f();
            androidx.compose.ui.d dVarE2 = androidx.compose.ui.c.e(lVar, dVarM3);
            Function0 function0A2 = aVar3.a();
            if (lVar.B() == null) {
                j.c();
            }
            lVar.k();
            if (lVar.z()) {
                lVar.T(function0A2);
            } else {
                lVar.g();
            }
            l lVarA2 = z1.a(lVar);
            z1.c(lVarA2, iA3, aVar3.c());
            z1.c(lVarA2, xVarF2, aVar3.e());
            Function2 function2B2 = aVar3.b();
            if (lVarA2.z() || !Intrinsics.e(lVarA2.N(), Integer.valueOf(iA4))) {
                lVarA2.H(Integer.valueOf(iA4));
                lVarA2.d(Integer.valueOf(iA4), function2B2);
            }
            z1.c(lVarA2, dVarE2, aVar3.d());
            kotlin.n.b(null, R1.i.a(C0761g.y0, lVar, 0), v1.I.k(qVar.a(lVar, i3).d()), qVar.a(lVar, i3).d(), qVar.c(lVar, i3).a(), lVar, 0, 1);
            kotlin.n.b(null, R1.i.a(C0761g.A0, lVar, 0), null, qVar.a(lVar, i3).u(), qVar.c(lVar, i3).a(), lVar, 0, 5);
            kotlin.n.b(null, R1.i.a(C0761g.z0, lVar, 0), null, qVar.a(lVar, i3).u(), qVar.c(lVar, i3).a(), lVar, 0, 5);
            lVar.i();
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

    /* JADX INFO: renamed from: T80.z$g */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class g implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
        public final /* synthetic */ String C;

        public g(String str) {
            this.C = str;
        }

        public final void a(androidx.compose.foundation.layout.s sVar, l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitDialog");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-256220511, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiSignupLimitGuideDialog.<anonymous> (SameCiDeRegistrationInfoRoute.kt:226)");
            }
            l1.c(w.a(this.C, lVar, 0), (androidx.compose.ui.d) null, 0L, 0L, (z) null, (E) null, (a2.p) null, 0L, (k) null, g2.j.h(g2.j.b.a()), 0L, 0, false, 0, 0, (Map) null, (Function1) null, bg0.q.a.c(lVar, bg0.q.b).d(), lVar, 0, 0, 130558);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: T80.z$h */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class h implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;
        public final /* synthetic */ Function0<Unit> D;

        public h(Function0<Unit> function0, Function0<Unit> function02) {
            this.C = function0;
            this.D = function02;
        }

        public final void a(androidx.compose.foundation.layout.s sVar, l lVar, int i) {
            Intrinsics.j(sVar, "$this$FitDialog");
            if ((i & 17) == 16 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1049323292, i, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiSignupLimitGuideDialog.<anonymous> (SameCiDeRegistrationInfoRoute.kt:236)");
            }
            m.B(R1.i.a(C0761g.V0, lVar, 0), m.e.a, this.C, R1.i.a(C0761g.U0, lVar, 0), m.g.a, this.D, (androidx.compose.ui.d) null, lVar, 24624, 64);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: T80.z$i */
    /* JADX INFO: compiled from: SameCiDeRegistrationInfoRoute.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class i implements Function3<androidx.compose.foundation.layout.s, l, Integer, Unit> {
        public final /* synthetic */ Function0<Unit> C;

        public i(Function0<Unit> function0) {
            this.C = function0;
        }

        public final void a(androidx.compose.foundation.layout.s sVar, l lVar, int i) {
            int i2;
            Intrinsics.j(sVar, "$this$FitDialog");
            if ((i & 6) == 0) {
                i2 = (lVar.r(sVar) ? 4 : 2) | i;
            } else {
                i2 = i;
            }
            if ((i2 & 19) == 18 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(1549620645, i2, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiSignupLimitGuideDialog.<anonymous> (SameCiDeRegistrationInfoRoute.kt:233)");
            }
            Gg0.m.D(sVar, "취소", this.C, (androidx.compose.ui.d) null, (V) null, 0L, lVar, (i2 & 14) | 48, 28);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((androidx.compose.foundation.layout.s) obj, (l) obj2, ((Number) obj3).intValue());
            return Unit.a;
        }
    }

    public static final Unit A(p0 p0Var) {
        z(p0Var, true);
        return Unit.a;
    }

    public static final Unit B(q0 q0Var, ry0.M m, final p0 p0Var) {
        C1578a.c(q0Var, m).p(new Function1() { // from class: T80.q
            public final Object invoke(Object obj) {
                return C1038z.C(p0Var, (Throwable) obj);
            }
        });
        return Unit.a;
    }

    public static final Unit C(p0 p0Var, Throwable th) {
        z(p0Var, false);
        return Unit.a;
    }

    public static final Unit D(SameCiAccountMeEntity sameCiAccountMeEntity, boolean z, Z80.g gVar, Function0 function0, Function0 function02, Function0 function03, int i2, l lVar, int i3) {
        w(sameCiAccountMeEntity, z, gVar, function0, function02, function03, lVar, G0.a(i2 | 1));
        return Unit.a;
    }

    public static final void E(final C0771q c0771q, final androidx.navigation.e eVar, final SameCiAccountMeEntity sameCiAccountMeEntity, final boolean z, Intent intent, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, l lVar, final int i2) {
        int i3;
        p0 p0Var;
        r rVar;
        final o.h hVar;
        r rVar2;
        int i4;
        final p0 p0Var2;
        int i5;
        u1 u1Var;
        final Intent intent2;
        InterfaceC1012E.Success success;
        SameCiAccountMeEntity sameCiAccountMeEntity2;
        X xH;
        Intrinsics.j(c0771q, "viewModel");
        Intrinsics.j(eVar, "navController");
        Intrinsics.j(sameCiAccountMeEntity, "sameCiAccountMeEntity");
        Intrinsics.j(intent, "authIntent");
        Intrinsics.j(function0, "navigateUp");
        Intrinsics.j(function02, "navigateToDeRegister");
        Intrinsics.j(function03, "navigateToNotice");
        l lVarA = lVar.A(-1907463661);
        if ((i2 & 6) == 0) {
            i3 = (lVarA.P(c0771q) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= lVarA.P(eVar) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= lVarA.P(sameCiAccountMeEntity) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 3072) == 0) {
            i3 |= lVarA.u(z) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= lVarA.P(intent) ? Op.c.DELETED_ALL_CHAT_TYPE : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= lVarA.P(function0) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= lVarA.P(function02) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i3 |= lVarA.P(function03) ? 8388608 : 4194304;
        }
        if ((4793491 & i3) == 4793490 && lVarA.c()) {
            lVarA.m();
            intent2 = intent;
        } else {
            if (o.L()) {
                o.U(-1907463661, i3, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoRoute (SameCiDeRegistrationInfoRoute.kt:91)");
            }
            int i6 = i3;
            u1 u1VarC = J3.a.c(c0771q.q2(), (B) null, (s.b) null, (CoroutineContext) null, lVarA, 0, 7);
            Object[] objArr = new Object[0];
            lVarA.s(-27177167);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: T80.d
                    public final Object invoke() {
                        return C1038z.K();
                    }
                };
                lVarA.H(objN);
            }
            lVarA.p();
            final p0 p0Var3 = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN, lVarA, 3072, 6);
            Object[] objArr2 = new Object[0];
            lVarA.s(-27174558);
            boolean z2 = (i6 & 7168) == 2048;
            Object objN2 = lVarA.N();
            if (z2 || objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: T80.o
                    public final Object invoke() {
                        return C1038z.T(z);
                    }
                };
                lVarA.H(objN2);
            }
            lVarA.p();
            final p0 p0Var4 = (p0) l1.c.e(objArr2, (l1.k) null, (String) null, (Function0) objN2, lVarA, 0, 6);
            lVarA.s(-27172076);
            Object objN3 = lVarA.N();
            if (objN3 == aVar.a()) {
                objN3 = c0771q.getFromAccountSwitching() ? new Z80.h() : new Y80.o();
                lVarA.H(objN3);
            }
            final r rVar3 = (r) objN3;
            lVarA.p();
            if (!U(p0Var4)) {
                ((Z80.g) rVar3).n();
            }
            r.k kVar = new r.k();
            lVarA.s(-27157680);
            boolean zP = lVarA.P(c0771q) | lVarA.r(p0Var3) | lVarA.r(p0Var4);
            Object objN4 = lVarA.N();
            if (zP || objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: T80.r
                    public final Object invoke(Object obj) {
                        return C1038z.G(c0771q, p0Var3, p0Var4, (ActivityResult) obj);
                    }
                };
                lVarA.H(objN4);
            }
            lVarA.p();
            o.h hVarA = o.c.a(kVar, (Function1) objN4, lVarA, 0);
            r.k kVar2 = new r.k();
            lVarA.s(-27144780);
            int i7 = i6 & 3670016;
            boolean zP2 = lVarA.P(c0771q) | lVarA.r(p0Var3) | (i7 == 1048576);
            Object objN5 = lVarA.N();
            if (zP2 || objN5 == aVar.a()) {
                objN5 = new Function1() { // from class: T80.s
                    public final Object invoke(Object obj) {
                        return C1038z.I(c0771q, p0Var3, function02, (ActivityResult) obj);
                    }
                };
                lVarA.H(objN5);
            }
            lVarA.p();
            o.h hVarA2 = o.c.a(kVar2, (Function1) objN5, lVarA, 0);
            InterfaceC1012E interfaceC1012EF = F(u1VarC);
            InterfaceC1012E.SignupLimitGuide signupLimitGuide = interfaceC1012EF instanceof InterfaceC1012E.SignupLimitGuide ? (InterfaceC1012E.SignupLimitGuide) interfaceC1012EF : null;
            lVarA.s(-27135946);
            if (signupLimitGuide == null) {
                p0Var = p0Var4;
                rVar = rVar3;
                hVar = hVarA;
            } else {
                lVarA.s(-27135239);
                if (signupLimitGuide.getShowDialog()) {
                    String message = signupLimitGuide.getMessage();
                    lVarA.s(-1566258982);
                    boolean zP3 = lVarA.P(c0771q) | lVarA.P(rVar3);
                    Object objN6 = lVarA.N();
                    if (zP3 || objN6 == aVar.a()) {
                        objN6 = new Function0() { // from class: T80.t
                            public final Object invoke() {
                                return C1038z.L(c0771q, rVar3);
                            }
                        };
                        lVarA.H(objN6);
                    }
                    Function0 function04 = (Function0) objN6;
                    lVarA.p();
                    lVarA.s(-1566253558);
                    boolean zP4 = lVarA.P(c0771q) | lVarA.P(rVar3);
                    Object objN7 = lVarA.N();
                    if (zP4 || objN7 == aVar.a()) {
                        objN7 = new Function0() { // from class: T80.u
                            public final Object invoke() {
                                return C1038z.M(c0771q, rVar3);
                            }
                        };
                        lVarA.H(objN7);
                    }
                    lVarA.p();
                    hVar = hVarA;
                    p0Var = p0Var4;
                    rVar = rVar3;
                    d0(message, function03, function04, (Function0) objN7, lVarA, (i6 >> 18) & 112);
                    ((Z80.g) rVar).g();
                } else {
                    p0Var = p0Var4;
                    rVar = rVar3;
                    hVar = hVarA;
                }
                lVarA.p();
                Unit unit = Unit.a;
            }
            lVarA.p();
            InterfaceC1012E interfaceC1012EF2 = F(u1VarC);
            lVarA.s(-27117244);
            boolean zR = lVarA.r(u1VarC) | lVarA.r(p0Var3) | (i7 == 1048576) | lVarA.P(hVarA2) | lVarA.P(intent);
            Object objN8 = lVarA.N();
            if (zR || objN8 == aVar.a()) {
                rVar2 = rVar;
                i4 = i6;
                p0Var2 = p0Var3;
                i5 = 6;
                M m = new M(u1VarC, function02, hVarA2, intent, p0Var2, null);
                u1Var = u1VarC;
                intent2 = intent;
                lVarA.H(m);
                objN8 = m;
            } else {
                i4 = i6;
                rVar2 = rVar;
                intent2 = intent;
                u1Var = u1VarC;
                p0Var2 = p0Var3;
                i5 = 6;
            }
            lVarA.p();
            O.g(interfaceC1012EF2, (Function2) objN8, lVarA, 0);
            B b = (B) lVarA.F(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner());
            Unit unit2 = Unit.a;
            lVarA.s(-27093846);
            boolean zP5 = lVarA.P(b) | lVarA.P(c0771q) | lVarA.P(rVar2);
            Object objN9 = lVarA.N();
            if (zP5 || objN9 == aVar.a()) {
                success = null;
                objN9 = new C1039b(b, c0771q, rVar2, null);
                lVarA.H(objN9);
            } else {
                success = null;
            }
            lVarA.p();
            O.g(unit2, (Function2) objN9, lVarA, i5);
            InterfaceC1012E interfaceC1012EF3 = F(u1Var);
            if (interfaceC1012EF3 instanceof InterfaceC1012E.Success) {
                success = (InterfaceC1012E.Success) interfaceC1012EF3;
            }
            if (success == null || (sameCiAccountMeEntity2 = success.getSameCiAccountMeEntity()) == null) {
                sameCiAccountMeEntity2 = sameCiAccountMeEntity;
            } else {
                androidx.navigation.d dVarD = eVar.D();
                if (dVarD != null && (xH = dVarD.h()) != null) {
                    xH.n("secure_me", sameCiAccountMeEntity2);
                }
            }
            boolean zU = U(p0Var);
            Z80.g gVar = (Z80.g) rVar2;
            lVarA.s(-27067153);
            boolean zP6 = lVarA.P(c0771q) | lVarA.r(p0Var2) | lVarA.P(hVar) | lVarA.P(intent2);
            Object objN10 = lVarA.N();
            if (zP6 || objN10 == aVar.a()) {
                objN10 = new Function0() { // from class: T80.v
                    public final Object invoke() {
                        return C1038z.N(c0771q, hVar, intent2, p0Var2);
                    }
                };
                lVarA.H(objN10);
            }
            Function0 function05 = (Function0) objN10;
            lVarA.p();
            lVarA.s(-27053308);
            boolean zP7 = lVarA.P(c0771q);
            Object objN11 = lVarA.N();
            if (zP7 || objN11 == aVar.a()) {
                objN11 = new Function0() { // from class: T80.w
                    public final Object invoke() {
                        return C1038z.P(c0771q);
                    }
                };
                lVarA.H(objN11);
            }
            lVarA.p();
            w(sameCiAccountMeEntity2, zU, gVar, function0, function05, (Function0) objN11, lVarA, (i4 >> 6) & 7168);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            final Intent intent3 = intent2;
            s0C.a(new Function2() { // from class: T80.x
                public final Object invoke(Object obj, Object obj2) {
                    return C1038z.R(c0771q, eVar, sameCiAccountMeEntity, z, intent3, function0, function02, function03, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final InterfaceC1012E F(u1<? extends InterfaceC1012E> u1Var) {
        return (InterfaceC1012E) u1Var.getValue();
    }

    public static final Unit G(final C0771q c0771q, p0 p0Var, final p0 p0Var2, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            c0771q.v2(Q(p0Var), new Function0() { // from class: T80.e
                public final Object invoke() {
                    return C1038z.H(c0771q, p0Var2);
                }
            });
        }
        return Unit.a;
    }

    public static final Unit H(C0771q c0771q, p0 p0Var) {
        c0771q.m2(true);
        V(p0Var, false);
        return Unit.a;
    }

    public static final Unit I(C0771q c0771q, p0 p0Var, final Function0 function0, ActivityResult activityResult) {
        Intrinsics.j(activityResult, "it");
        if (activityResult.b() == -1) {
            c0771q.v2(Q(p0Var), new Function0() { // from class: T80.y
                public final Object invoke() {
                    return C1038z.J(function0);
                }
            });
        }
        return Unit.a;
    }

    public static final Unit J(Function0 function0) {
        function0.invoke();
        return Unit.a;
    }

    public static final p0 K() {
        return j1.j("", (i1) null, 2, (Object) null);
    }

    public static final Unit L(C0771q c0771q, r rVar) {
        c0771q.t2();
        ((Z80.g) rVar).d();
        return Unit.a;
    }

    public static final Unit M(C0771q c0771q, r rVar) {
        c0771q.s2();
        ((Z80.g) rVar).m();
        return Unit.a;
    }

    public static final Unit N(C0771q c0771q, final o.h hVar, final Intent intent, final p0 p0Var) {
        c0771q.u2(new Function1() { // from class: T80.k
            public final Object invoke(Object obj) {
                return C1038z.O(hVar, intent, p0Var, (SameCiAccountAuthRequestEntity) obj);
            }
        });
        return Unit.a;
    }

    public static final Unit O(o.h hVar, Intent intent, p0 p0Var, SameCiAccountAuthRequestEntity sameCiAccountAuthRequestEntity) {
        Intrinsics.j(sameCiAccountAuthRequestEntity, "it");
        S(p0Var, sameCiAccountAuthRequestEntity.getAuthTransactionId());
        if (!sameCiAccountAuthRequestEntity.getCompleted()) {
            intent.putExtra("transaction_uuid", Q(p0Var));
            hVar.b(intent);
        }
        return Unit.a;
    }

    public static final Unit P(C0771q c0771q) {
        c0771q.r2();
        return Unit.a;
    }

    public static final String Q(p0<String> p0Var) {
        return (String) p0Var.getValue();
    }

    public static final Unit R(C0771q c0771q, androidx.navigation.e eVar, SameCiAccountMeEntity sameCiAccountMeEntity, boolean z, Intent intent, Function0 function0, Function0 function02, Function0 function03, int i2, l lVar, int i3) {
        E(c0771q, eVar, sameCiAccountMeEntity, z, intent, function0, function02, function03, lVar, G0.a(i2 | 1));
        return Unit.a;
    }

    public static final void S(p0<String> p0Var, String str) {
        p0Var.setValue(str);
    }

    public static final p0 T(boolean z) {
        return j1.j(Boolean.valueOf(z), (i1) null, 2, (Object) null);
    }

    public static final boolean U(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void V(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final void W(final SameCiAccountMeEntity sameCiAccountMeEntity, final boolean z, final Z80.g gVar, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, l lVar, final int i2) {
        int i3;
        l lVarA = lVar.A(382964250);
        if ((i2 & 6) == 0) {
            i3 = (lVarA.P(sameCiAccountMeEntity) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= lVarA.u(z) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? lVarA.r(gVar) : lVarA.P(gVar) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 3072) == 0) {
            i3 |= lVarA.P(function0) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i3 |= lVarA.P(function02) ? Op.c.DELETED_ALL_CHAT_TYPE : 8192;
        }
        if ((196608 & i2) == 0) {
            i3 |= lVarA.P(function03) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i3 |= lVarA.P(function04) ? 1048576 : 524288;
        }
        if ((599187 & i3) == 599186 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(382964250, i3, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoScreen (SameCiDeRegistrationInfoRoute.kt:295)");
            }
            s lifecycle = ((B) lVarA.F(AndroidCompositionLocals_androidKt.getLocalLifecycleOwner())).getLifecycle();
            Unit unit = Unit.a;
            lVarA.s(-1263924747);
            boolean zP = ((i3 & 896) == 256 || ((i3 & 512) != 0 && lVarA.P(gVar))) | lVarA.P(lifecycle);
            Object objN = lVarA.N();
            if (zP || objN == l.a.a()) {
                objN = new C1040c(lifecycle, gVar, null);
                lVarA.H(objN);
            }
            lVarA.p();
            O.g(unit, (Function2) objN, lVarA, 6);
            Object[] objArr = new Object[0];
            lVarA.s(-1263919553);
            Object objN2 = lVarA.N();
            l.a aVar = l.a;
            if (objN2 == aVar.a()) {
                objN2 = new Function0() { // from class: T80.l
                    public final Object invoke() {
                        return C1038z.X();
                    }
                };
                lVarA.H(objN2);
            }
            lVarA.p();
            final p0 p0Var = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN2, lVarA, 3072, 6);
            lVarA.s(-1263917759);
            boolean zR = lVarA.r(p0Var);
            Object objN3 = lVarA.N();
            if (zR || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: T80.m
                    public final Object invoke() {
                        return C1038z.a0(p0Var);
                    }
                };
                lVarA.H(objN3);
            }
            final Function0 function05 = (Function0) objN3;
            lVarA.p();
            lVarA.s(-1263914423);
            boolean zR2 = lVarA.r(function05);
            Object objN4 = lVarA.N();
            if (zR2 || objN4 == aVar.a()) {
                objN4 = new Function1() { // from class: T80.n
                    public final Object invoke(Object obj) {
                        return C1038z.b0(function05, ((Boolean) obj).booleanValue());
                    }
                };
                lVarA.H(objN4);
            }
            lVarA.p();
            bg0.k.b((androidx.compose.ui.d) null, (D0) null, j1.c.e(-1103344224, true, new d(gVar, function0), lVarA, 54), j1.c.e(1960330529, true, new e((Function1) objN4, function05, gVar, function04, p0Var), lVarA, 54), (Function3) null, (Function2) null, 0, false, (Function3) null, false, (v0) null, 0.0f, 0L, 0L, 0L, 0L, 0L, j1.c.e(-1886348007, true, new f(gVar, function02, z, sameCiAccountMeEntity, function03), lVarA, 54), lVarA, 3456, 12582912, 131059);
            lVarA = lVarA;
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: T80.p
                public final Object invoke(Object obj, Object obj2) {
                    return C1038z.c0(sameCiAccountMeEntity, z, gVar, function0, function02, function03, function04, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final p0 X() {
        return j1.j(Boolean.FALSE, (i1) null, 2, (Object) null);
    }

    public static final boolean Y(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void Z(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }

    public static final Unit a0(p0 p0Var) {
        Z(p0Var, !Y(p0Var));
        return Unit.a;
    }

    public static final Unit b0(Function0 function0, boolean z) {
        function0.invoke();
        return Unit.a;
    }

    public static final Unit c0(SameCiAccountMeEntity sameCiAccountMeEntity, boolean z, Z80.g gVar, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i2, l lVar, int i3) {
        W(sameCiAccountMeEntity, z, gVar, function0, function02, function03, function04, lVar, G0.a(i2 | 1));
        return Unit.a;
    }

    public static final void d0(final String str, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, l lVar, final int i2) {
        String str2;
        int i3;
        l lVar2;
        l lVarA = lVar.A(608247591);
        if ((i2 & 6) == 0) {
            str2 = str;
            i3 = (lVarA.r(str2) ? 4 : 2) | i2;
        } else {
            str2 = str;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= lVarA.P(function0) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= lVarA.P(function02) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 3072) == 0) {
            i3 |= lVarA.P(function03) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && lVarA.c()) {
            lVarA.m();
            lVar2 = lVarA;
        } else {
            if (o.L()) {
                o.U(608247591, i3, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiSignupLimitGuideDialog (SameCiDeRegistrationInfoRoute.kt:220)");
            }
            lVar2 = lVarA;
            Gg0.m.x(Gg0.m.S((Gg0.x) null, lVarA, 0, 1), function03, (androidx.compose.ui.d) null, 0.0f, (Function2) null, (Function3) null, (V) null, 0L, (Function3) null, (V) null, 0L, j1.c.e(-256220511, true, new g(R1.i.b(C0761g.S0, new Object[]{str2}, lVarA, 0)), lVarA, 54), (V) null, 0L, j1.c.e(-1049323292, true, new h(function02, function0), lVarA, 54), j1.c.e(1549620645, true, new i(function03), lVarA, 54), 0L, 0L, (o2.j) null, lVar2, (i3 >> 6) & 112, 221232, 473084);
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVar2.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: T80.f
                public final Object invoke(Object obj, Object obj2) {
                    return C1038z.e0(str, function0, function02, function03, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit e0(String str, Function0 function0, Function0 function02, Function0 function03, int i2, l lVar, int i3) {
        d0(str, function0, function02, function03, lVar, G0.a(i2 | 1));
        return Unit.a;
    }

    public static final void w(final SameCiAccountMeEntity sameCiAccountMeEntity, final boolean z, final Z80.g gVar, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, l lVar, final int i2) {
        SameCiAccountMeEntity sameCiAccountMeEntity2;
        int i3;
        boolean z2;
        Function0<Unit> function04;
        Function0<Unit> function05;
        Function0<Unit> function06;
        l lVarA = lVar.A(1518141348);
        if ((i2 & 6) == 0) {
            sameCiAccountMeEntity2 = sameCiAccountMeEntity;
            i3 = (lVarA.P(sameCiAccountMeEntity2) ? 4 : 2) | i2;
        } else {
            sameCiAccountMeEntity2 = sameCiAccountMeEntity;
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            z2 = z;
            i3 |= lVarA.u(z2) ? 32 : 16;
        } else {
            z2 = z;
        }
        if ((i2 & 384) == 0) {
            i3 |= (i2 & 512) == 0 ? lVarA.r(gVar) : lVarA.P(gVar) ? 256 : EnumC2825b.GCM_TAG_BITS_LENGTH;
        }
        if ((i2 & 3072) == 0) {
            function04 = function0;
            i3 |= lVarA.P(function04) ? 2048 : 1024;
        } else {
            function04 = function0;
        }
        if ((i2 & 24576) == 0) {
            function05 = function02;
            i3 |= lVarA.P(function05) ? Op.c.DELETED_ALL_CHAT_TYPE : 8192;
        } else {
            function05 = function02;
        }
        if ((196608 & i2) == 0) {
            function06 = function03;
            i3 |= lVarA.P(function06) ? 131072 : 65536;
        } else {
            function06 = function03;
        }
        if ((74899 & i3) == 74898 && lVarA.c()) {
            lVarA.m();
        } else {
            if (o.L()) {
                o.U(1518141348, i3, -1, "com.kakaopay.account.sameci.presentation.registration.SameCiDeRegistrationInfoLayout (SameCiDeRegistrationInfoRoute.kt:256)");
            }
            Object[] objArr = new Object[0];
            lVarA.s(-2143621399);
            Object objN = lVarA.N();
            l.a aVar = l.a;
            if (objN == aVar.a()) {
                objN = new Function0() { // from class: T80.g
                    public final Object invoke() {
                        return C1038z.x();
                    }
                };
                lVarA.H(objN);
            }
            lVarA.p();
            final p0 p0Var = (p0) l1.c.e(objArr, (l1.k) null, (String) null, (Function0) objN, lVarA, 3072, 6);
            final q0 q0VarG = m0.G(false, lVarA, 0, 1);
            Object objN2 = lVarA.N();
            if (objN2 == aVar.a()) {
                androidx.compose.runtime.A a = new androidx.compose.runtime.A(O.k(EmptyCoroutineContext.C, lVarA));
                lVarA.H(a);
                objN2 = a;
            }
            final ry0.M mA = ((androidx.compose.runtime.A) objN2).a();
            lVarA.s(-2143608909);
            boolean zR = lVarA.r(p0Var);
            Object objN3 = lVarA.N();
            if (zR || objN3 == aVar.a()) {
                objN3 = new Function0() { // from class: T80.h
                    public final Object invoke() {
                        return C1038z.A(p0Var);
                    }
                };
                lVarA.H(objN3);
            }
            lVarA.p();
            int i4 = i3 & 8190;
            int i5 = i3 << 3;
            W(sameCiAccountMeEntity2, z2, gVar, function04, (Function0) objN3, function05, function06, lVarA, i4 | (458752 & i5) | (i5 & 3670016));
            if (y(p0Var)) {
                lVarA.s(-2143599881);
                boolean zR2 = lVarA.r(q0VarG) | lVarA.P(mA) | lVarA.r(p0Var);
                Object objN4 = lVarA.N();
                if (zR2 || objN4 == aVar.a()) {
                    objN4 = new Function0() { // from class: T80.i
                        public final Object invoke() {
                            return C1038z.B(q0VarG, mA, p0Var);
                        }
                    };
                    lVarA.H(objN4);
                }
                lVarA.p();
                C1015c.b(q0VarG, (Function0) objN4, lVarA, 0);
            }
            if (o.L()) {
                o.T();
            }
        }
        S0 s0C = lVarA.C();
        if (s0C != null) {
            s0C.a(new Function2() { // from class: T80.j
                public final Object invoke(Object obj, Object obj2) {
                    return C1038z.D(sameCiAccountMeEntity, z, gVar, function0, function02, function03, i2, (l) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final p0 x() {
        return j1.j(Boolean.FALSE, (i1) null, 2, (Object) null);
    }

    public static final boolean y(p0<Boolean> p0Var) {
        return ((Boolean) p0Var.getValue()).booleanValue();
    }

    public static final void z(p0<Boolean> p0Var, boolean z) {
        p0Var.setValue(Boolean.valueOf(z));
    }
}
