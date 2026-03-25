package com.kakaopay.account.sameci.switching.presentation;

import Ll0.c;
import V80.c;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.q;
import androidx.compose.runtime.u1;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.B;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import androidx.lifecycle.s;
import com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity;
import com.kakaopay.account.sameci.switching.presentation.f;
import com.kakaopay.shared.error.exception.PayException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import ry0.E1;
import ry0.x1;
import vg0.m;

/* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 '2\u00020\u00012\u00020\u0002:\u0001(B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJF\u0010\u0012\u001a\u00020\u0007*\u00020\u00012\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u0012\u001a\u00020\u0007*\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0018\u0010\u0004J\u0017\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010 \u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006+²\u0006\f\u0010*\u001a\u00020)8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/PayAccountSwitchingActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "LLl0/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "LIl0/a;", "payCoroutines", "Lkotlin/Function1;", "Lcom/kakaopay/shared/error/exception/PayException;", "onDialogDismissAction", "LLl0/f;", "exceptionViewData", "observePayCoroutinesException", "(Landroidx/appcompat/app/AppCompatActivity;[LIl0/a;Lkotlin/jvm/functions/Function1;LLl0/f;)V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;[LIl0/a;Lkotlin/jvm/functions/Function1;LLl0/f;)V", "y4", "x4", "A4", "", "tokenTransactionId", "z4", "(Ljava/lang/String;)V", "LV80/c;", "D", "LV80/c;", "component", "Lcom/kakaopay/account/sameci/switching/presentation/h;", "E", "Lkotlin/Lazy;", "B4", "()Lcom/kakaopay/account/sameci/switching/presentation/h;", "viewModel", "F", "a", "Lcom/kakaopay/account/sameci/switching/presentation/f;", "uiState", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PayAccountSwitchingActivity extends W90.a implements Ll0.c {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int G = 8;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public V80.c component;
    public final /* synthetic */ Ll0.c C = Ll0.e.a.a();

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Lazy viewModel = new k0(Reflection.c(h.class), new c(this), new Function0() { // from class: X80.j
        public final Object invoke() {
            return PayAccountSwitchingActivity.D4(this.C);
        }
    }, new d(null, this));

    /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\fR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/kakaopay/account/sameci/switching/presentation/PayAccountSwitchingActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "tokenTransactionId", "Landroid/content/Intent;", "a", "(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Intent;", "ACCOUNT_SWITCHING_REQUEST_TOKEN_TRANSACTION_ID", "Ljava/lang/String;", "ACCOUNT_SWITCHING_RESPONSE_TOKEN_TRANSACTION_ID", "ACCOUNT_SWITCHING_RESPONSE_COMPLETE_TYPE", "ACCOUNT_SWITCHING_EXIST_ACCOUNT", "ACCOUNT_SWITCHING_CURRENT_ACCOUNT", "ACCOUNT_SWITCHING_DEACTIVATE_EXIST_ACCOUNT", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent a(Context context, String tokenTransactionId) {
            Intrinsics.j(context, "context");
            Intrinsics.j(tokenTransactionId, "tokenTransactionId");
            Intent intent = new Intent(context, (Class<?>) PayAccountSwitchingActivity.class);
            intent.putExtra("ACCOUNT_SWITCHING_REQUEST_TOKEN_TRANSACTION_ID", tokenTransactionId);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension
    public static final class b implements Function2<l, Integer, Unit> {

        /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
        @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension
        public static final class a implements Function2<l, Integer, Unit> {
            public final /* synthetic */ PayAccountSwitchingActivity C;
            public final /* synthetic */ Context D;
            public final /* synthetic */ u1<f> E;

            /* JADX INFO: renamed from: com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PayAccountSwitchingActivity.kt */
            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
            public /* synthetic */ class C0329a extends FunctionReferenceImpl implements Function0<Unit> {
                public C0329a(Object obj) {
                    super(0, obj, PayAccountSwitchingActivity.class, "finishWithCancel", "finishWithCancel()V", 0);
                }

                public /* bridge */ /* synthetic */ Object invoke() {
                    m53invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m53invoke() {
                    ((PayAccountSwitchingActivity) ((CallableReference) this).receiver).x4();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public a(PayAccountSwitchingActivity payAccountSwitchingActivity, Context context, u1<? extends f> u1Var) {
                this.C = payAccountSwitchingActivity;
                this.D = context;
                this.E = u1Var;
            }

            public static final Unit k(PayAccountSwitchingActivity payAccountSwitchingActivity) {
                payAccountSwitchingActivity.y4();
                return Unit.a;
            }

            public static final Unit l(Context context) {
                context.startActivity(new Intent("android.intent.action.DIAL", Uri.parse("tel:1644-7405")));
                return Unit.a;
            }

            public static final Unit m(PayAccountSwitchingActivity payAccountSwitchingActivity) {
                payAccountSwitchingActivity.x4();
                return Unit.a;
            }

            public static final Unit o(PayAccountSwitchingActivity payAccountSwitchingActivity) {
                payAccountSwitchingActivity.A4();
                return Unit.a;
            }

            public static final Unit p(PayAccountSwitchingActivity payAccountSwitchingActivity, String str) {
                Intrinsics.j(str, "tokenTransactionId");
                payAccountSwitchingActivity.z4(str);
                return Unit.a;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws NoWhenBranchMatchedException {
                j((l) obj, ((Number) obj2).intValue());
                return Unit.a;
            }

            /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
            public final void j(l lVar, int i) throws NoWhenBranchMatchedException {
                if ((i & 3) == 2 && lVar.c()) {
                    lVar.m();
                    return;
                }
                if (o.L()) {
                    o.U(-1603443589, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity.onCreate.<anonymous>.<anonymous> (PayAccountSwitchingActivity.kt:88)");
                }
                f fVarC = b.c(this.E);
                if (Intrinsics.e(fVarC, f.b.a)) {
                    lVar.s(1939919650);
                    lVar.p();
                } else if (fVarC instanceof f.Available) {
                    lVar.s(1940010697);
                    h hVarB4 = this.C.B4();
                    f.Available available = (f.Available) fVarC;
                    lVar.s(-1184339597);
                    boolean zP = lVar.P(this.C);
                    final PayAccountSwitchingActivity payAccountSwitchingActivity = this.C;
                    Object objN = lVar.N();
                    if (zP || objN == l.a.a()) {
                        objN = new Function0() { // from class: X80.l
                            public final Object invoke() {
                                return PayAccountSwitchingActivity.b.a.k(payAccountSwitchingActivity);
                            }
                        };
                        lVar.H(objN);
                    }
                    Function0 function0 = (Function0) objN;
                    lVar.p();
                    lVar.s(-1184335216);
                    boolean zP2 = lVar.P(this.C);
                    final PayAccountSwitchingActivity payAccountSwitchingActivity2 = this.C;
                    Object objN2 = lVar.N();
                    if (zP2 || objN2 == l.a.a()) {
                        objN2 = new Function0() { // from class: X80.m
                            public final Object invoke() {
                                return PayAccountSwitchingActivity.b.a.m(payAccountSwitchingActivity2);
                            }
                        };
                        lVar.H(objN2);
                    }
                    Function0 function02 = (Function0) objN2;
                    lVar.p();
                    lVar.s(-1184330956);
                    boolean zP3 = lVar.P(this.C);
                    final PayAccountSwitchingActivity payAccountSwitchingActivity3 = this.C;
                    Object objN3 = lVar.N();
                    if (zP3 || objN3 == l.a.a()) {
                        objN3 = new Function0() { // from class: X80.n
                            public final Object invoke() {
                                return PayAccountSwitchingActivity.b.a.o(payAccountSwitchingActivity3);
                            }
                        };
                        lVar.H(objN3);
                    }
                    Function0 function03 = (Function0) objN3;
                    lVar.p();
                    lVar.s(-1184326200);
                    boolean zP4 = lVar.P(this.C);
                    final PayAccountSwitchingActivity payAccountSwitchingActivity4 = this.C;
                    Object objN4 = lVar.N();
                    if (zP4 || objN4 == l.a.a()) {
                        objN4 = new Function1() { // from class: X80.o
                            public final Object invoke(Object obj) {
                                return PayAccountSwitchingActivity.b.a.p(payAccountSwitchingActivity4, (String) obj);
                            }
                        };
                        lVar.H(objN4);
                    }
                    lVar.p();
                    com.kakaopay.account.sameci.switching.presentation.c.j(available, hVarB4, function0, function02, function03, (Function1) objN4, lVar, 0);
                    lVar.p();
                } else {
                    if (!(fVarC instanceof f.c)) {
                        lVar.s(-1184349311);
                        lVar.p();
                        throw new NoWhenBranchMatchedException();
                    }
                    lVar.s(1940856687);
                    lVar.s(-1184316718);
                    Object objN5 = lVar.N();
                    l.a aVar = l.a;
                    if (objN5 == aVar.a()) {
                        objN5 = new Y80.d();
                        lVar.H(objN5);
                    }
                    Y80.d dVar = (Y80.d) objN5;
                    lVar.p();
                    lVar.s(-1184309880);
                    boolean zP5 = lVar.P(this.D);
                    final Context context = this.D;
                    Object objN6 = lVar.N();
                    if (zP5 || objN6 == aVar.a()) {
                        objN6 = new Function0() { // from class: X80.p
                            public final Object invoke() {
                                return PayAccountSwitchingActivity.b.a.l(context);
                            }
                        };
                        lVar.H(objN6);
                    }
                    Function0 function04 = (Function0) objN6;
                    lVar.p();
                    PayAccountSwitchingActivity payAccountSwitchingActivity5 = this.C;
                    lVar.s(-1184304304);
                    boolean zP6 = lVar.P(payAccountSwitchingActivity5);
                    Object objN7 = lVar.N();
                    if (zP6 || objN7 == aVar.a()) {
                        objN7 = new C0329a(payAccountSwitchingActivity5);
                        lVar.H(objN7);
                    }
                    lVar.p();
                    x1.d(null, dVar, function04, (KFunction) objN7, lVar, 0, 1);
                    lVar.p();
                }
                if (o.L()) {
                    o.T();
                }
            }
        }

        public b() {
        }

        public static final f c(u1<? extends f> u1Var) {
            return (f) u1Var.getValue();
        }

        public final void b(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(-1257956363, i, -1, "com.kakaopay.account.sameci.switching.presentation.PayAccountSwitchingActivity.onCreate.<anonymous> (PayAccountSwitchingActivity.kt:84)");
            }
            m.b(false, j1.c.e(-1603443589, true, new a(PayAccountSwitchingActivity.this, (Context) lVar.F(AndroidCompositionLocals_androidKt.g()), J3.a.c(PayAccountSwitchingActivity.this.B4().getUiState(), (B) null, (s.b) null, (CoroutineContext) null, lVar, 0, 7)), lVar, 54), lVar, 48, 1);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            b((l) obj, ((Number) obj2).intValue());
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "Landroidx/lifecycle/m0;", "invoke", "()Landroidx/lifecycle/m0;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class c extends Lambda implements Function0<m0> {
        public final /* synthetic */ ComponentActivity C;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ComponentActivity componentActivity) {
            super(0);
            this.C = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final m0 m54invoke() {
            return this.C.getViewModelStore();
        }
    }

    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/lifecycle/i0;", "VM", "LL3/a;", "invoke", "()LL3/a;", "<anonymous>"}, k = 3, mv = {2, 1, 0})
    public static final class d extends Lambda implements Function0<L3.a> {
        public final /* synthetic */ Function0 C;
        public final /* synthetic */ ComponentActivity D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function0 function0, ComponentActivity componentActivity) {
            super(0);
            this.C = function0;
            this.D = componentActivity;
        }

        /* JADX INFO: renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final L3.a m55invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    public static final Unit C4(PayAccountSwitchingActivity payAccountSwitchingActivity, PayException payException) {
        Intrinsics.j(payException, "it");
        if (payAccountSwitchingActivity.B4().getUiState().getValue() instanceof f.b) {
            payAccountSwitchingActivity.x4();
        } else if (payAccountSwitchingActivity.B4().getPendingPopStack()) {
            payAccountSwitchingActivity.B4().r2();
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final l0.c D4(PayAccountSwitchingActivity payAccountSwitchingActivity) {
        V80.c cVar = payAccountSwitchingActivity.component;
        if (cVar == null) {
            Intrinsics.B("component");
            cVar = null;
        }
        return new E1(payAccountSwitchingActivity, payAccountSwitchingActivity.getIntent().getExtras(), cVar.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void A4() {
        Intent intent = new Intent();
        intent.putExtra("ACCOUNT_SWITCHING_RESPONSE_COMPLETE_TYPE", "ACCOUNT_SWITCHING_EXIST_ACCOUNT");
        setResult(-1, intent);
        finish();
    }

    public final h B4() {
        return (h) this.viewModel.getValue();
    }

    public void observePayCoroutinesException(AppCompatActivity appCompatActivity, Il0.a[] aVarArr, Function1<? super PayException, Unit> function1, Ll0.f fVar) {
        Intrinsics.j(appCompatActivity, "<this>");
        Intrinsics.j(aVarArr, "payCoroutines");
        Intrinsics.j(function1, "onDialogDismissAction");
        this.C.observePayCoroutinesException(appCompatActivity, aVarArr, function1, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        Cu0.a.b(this);
        super/*KD.o*/.onCreate(savedInstanceState);
        c.a aVarA = V80.a.a();
        Intent intent = getIntent();
        String stringExtra = intent != null ? intent.getStringExtra("ACCOUNT_SWITCHING_REQUEST_TOKEN_TRANSACTION_ID") : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        V80.c cVarCreate = aVarA.create(stringExtra);
        cVarCreate.b(this);
        this.component = cVarCreate;
        c.a.c(this, this, new Il0.a[]{B4()}, new Function1() { // from class: X80.k
            public final Object invoke(Object obj) {
                return PayAccountSwitchingActivity.C4(this.C, (PayException) obj);
            }
        }, (Ll0.f) null, 4, (Object) null);
        if (savedInstanceState == null) {
            B4().s2();
        }
        o.e.b(this, (q) null, j1.c.c(-1257956363, true, new b()), 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void x4() {
        setResult(0);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void y4() {
        Intent intent = new Intent();
        intent.putExtra("ACCOUNT_SWITCHING_RESPONSE_COMPLETE_TYPE", "ACCOUNT_SWITCHING_CURRENT_ACCOUNT");
        intent.putExtra("ACCOUNT_SWITCHING_RESPONSE_TOKEN_TRANSACTION_ID", B4().getTokenTransactionId());
        setResult(-1, intent);
        finish();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void z4(String tokenTransactionId) {
        Intent intent = new Intent();
        intent.putExtra("ACCOUNT_SWITCHING_RESPONSE_COMPLETE_TYPE", "ACCOUNT_SWITCHING_DEACTIVATE_EXIST_ACCOUNT");
        intent.putExtra("ACCOUNT_SWITCHING_RESPONSE_TOKEN_TRANSACTION_ID", tokenTransactionId);
        setResult(-1, intent);
        finish();
    }

    public void observePayCoroutinesException(Fragment fragment, Il0.a[] aVarArr, Function1<? super PayException, Unit> function1, Ll0.f fVar) {
        Intrinsics.j(fragment, "<this>");
        Intrinsics.j(aVarArr, "payCoroutines");
        Intrinsics.j(function1, "onDialogDismissAction");
        this.C.observePayCoroutinesException(fragment, aVarArr, function1, fVar);
    }
}
