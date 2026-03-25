package com.kakaopay.account.sameci;

import Ll0.c;
import Ll0.e;
import Ll0.f;
import W90.a;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.l;
import androidx.compose.runtime.o;
import androidx.compose.runtime.q;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import com.kakaopay.account.sameci.PaySameCiActivity;
import com.kakaopay.shared.error.exception.PayException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ry0.C0768n;
import ry0.C0771q;

/* JADX INFO: compiled from: PaySameCiActivity.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 02\u00020\u00012\u00020\u0002:\u00011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0014¢\u0006\u0004\b\b\u0010\tJF\u0010\u0012\u001a\u00020\u0007*\u00020\u00012\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0013JF\u0010\u0012\u001a\u00020\u0007*\u00020\u00142\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000b0\n\"\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00070\r2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0001¢\u0006\u0004\b\u0012\u0010\u0015R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001b\u0010#\u001a\u00020\u001e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0014\u0010'\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u0014\u0010+\u001a\u00020(8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b-\u0010.¨\u00062"}, d2 = {"Lcom/kakaopay/account/sameci/PaySameCiActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "LLl0/c;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "", "LIl0/a;", "payCoroutines", "Lkotlin/Function1;", "Lcom/kakaopay/shared/error/exception/PayException;", "onDialogDismissAction", "LLl0/f;", "exceptionViewData", "observePayCoroutinesException", "(Landroidx/appcompat/app/AppCompatActivity;[LIl0/a;Lkotlin/jvm/functions/Function1;LLl0/f;)V", "Landroidx/fragment/app/Fragment;", "(Landroidx/fragment/app/Fragment;[LIl0/a;Lkotlin/jvm/functions/Function1;LLl0/f;)V", "Landroidx/lifecycle/l0$c;", "D", "Landroidx/lifecycle/l0$c;", "z4", "()Landroidx/lifecycle/l0$c;", "setViewModelFactory", "(Landroidx/lifecycle/l0$c;)V", "viewModelFactory", "LJ80/q;", "E", "Lkotlin/Lazy;", "y4", "()LJ80/q;", "viewModel", "", "x4", "()Ljava/lang/String;", "tokenTransactionId", "Landroid/content/Intent;", "v4", "()Landroid/content/Intent;", "authIntent", "", "w4", "()Z", "startContacts", "F", "a", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
public final class PaySameCiActivity extends a implements Ll0.c {

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int G = 8;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public l0.c viewModelFactory;
    public final /* synthetic */ Ll0.c C = e.a.a();

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public final Lazy viewModel = new k0(Reflection.c(C0771q.class), new c(this), new Function0() { // from class: J80.c
        public final Object invoke() {
            return PaySameCiActivity.B4(this.C);
        }
    }, new d(null, this));

    /* JADX INFO: renamed from: com.kakaopay.account.sameci.PaySameCiActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: PaySameCiActivity.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/kakaopay/account/sameci/PaySameCiActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "tokenTransactionId", "Landroid/content/Intent;", "authIntent", "", "startContacts", "a", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;Z)Landroid/content/Intent;", "c", "(Landroid/content/Context;Ljava/lang/String;Landroid/content/Intent;)Landroid/content/Intent;", "sameci_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ Intent b(Companion companion, Context context, String str, Intent intent, boolean z, int i, Object obj) {
            if ((i & 8) != 0) {
                z = false;
            }
            return companion.a(context, str, intent, z);
        }

        public final Intent a(Context context, String tokenTransactionId, Intent authIntent, boolean startContacts) {
            Intrinsics.j(context, "context");
            Intrinsics.j(tokenTransactionId, "tokenTransactionId");
            Intrinsics.j(authIntent, "authIntent");
            Intent intent = new Intent(context, (Class<?>) PaySameCiActivity.class);
            intent.putExtra("token_transaction_id", tokenTransactionId);
            intent.putExtra("auth_intent", authIntent);
            intent.putExtra("start_contacts", startContacts);
            intent.putExtra("EXTRA_FROM_ACCOUNT_SWITCHING", false);
            return intent;
        }

        public final Intent c(Context context, String tokenTransactionId, Intent authIntent) {
            Intrinsics.j(context, "context");
            Intrinsics.j(tokenTransactionId, "tokenTransactionId");
            Intrinsics.j(authIntent, "authIntent");
            Intent intent = new Intent(context, (Class<?>) PaySameCiActivity.class);
            intent.putExtra("token_transaction_id", tokenTransactionId);
            intent.putExtra("auth_intent", authIntent);
            intent.putExtra("start_contacts", false);
            intent.putExtra("EXTRA_FROM_ACCOUNT_SWITCHING", true);
            return intent;
        }

        public Companion() {
        }
    }

    /* JADX INFO: compiled from: PaySameCiActivity.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class b implements Function2<l, Integer, Unit> {
        public b() {
        }

        public final void a(l lVar, int i) {
            if ((i & 3) == 2 && lVar.c()) {
                lVar.m();
                return;
            }
            if (o.L()) {
                o.U(526365429, i, -1, "com.kakaopay.account.sameci.PaySameCiActivity.onCreate.<anonymous> (PaySameCiActivity.kt:79)");
            }
            C0768n.b(PaySameCiActivity.this.y4(), PaySameCiActivity.this.v4(), PaySameCiActivity.this.x4(), lVar, 0);
            if (o.L()) {
                o.T();
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            a((l) obj, ((Number) obj2).intValue());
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
        public final m0 m51invoke() {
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
        public final L3.a m52invoke() {
            L3.a aVar;
            Function0 function0 = this.C;
            return (function0 == null || (aVar = (L3.a) function0.invoke()) == null) ? this.D.getDefaultViewModelCreationExtras() : aVar;
        }
    }

    public static final Unit A4(PaySameCiActivity paySameCiActivity, PayException payException) {
        Intrinsics.j(payException, "it");
        paySameCiActivity.finish();
        return Unit.a;
    }

    public static final l0.c B4(PaySameCiActivity paySameCiActivity) {
        return paySameCiActivity.z4();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public final String x4() {
        String stringExtra = getIntent().getStringExtra("token_transaction_id");
        return stringExtra == null ? "" : stringExtra;
    }

    public void observePayCoroutinesException(AppCompatActivity appCompatActivity, Il0.a[] aVarArr, Function1<? super PayException, Unit> function1, f fVar) {
        Intrinsics.j(appCompatActivity, "<this>");
        Intrinsics.j(aVarArr, "payCoroutines");
        Intrinsics.j(function1, "onDialogDismissAction");
        this.C.observePayCoroutinesException(appCompatActivity, aVarArr, function1, fVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void onCreate(Bundle savedInstanceState) {
        M80.a.a().a(x4(), w4(), getIntent().getBooleanExtra("EXTRA_FROM_ACCOUNT_SWITCHING", false)).a(this);
        super/*KD.o*/.onCreate(savedInstanceState);
        c.a.c(this, this, new Il0.a[]{y4()}, new Function1() { // from class: J80.b
            public final Object invoke(Object obj) {
                return PaySameCiActivity.A4(this.C, (PayException) obj);
            }
        }, (f) null, 4, (Object) null);
        Cu0.a.b(this);
        o.e.b(this, (q) null, j1.c.c(526365429, true, new b()), 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Intent v4() {
        Object objC = D2.c.c(getIntent(), "auth_intent", Intent.class);
        if (objC != null) {
            return (Intent) objC;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w4() {
        return getIntent().getBooleanExtra("start_contacts", false);
    }

    public final C0771q y4() {
        return (C0771q) this.viewModel.getValue();
    }

    public final l0.c z4() {
        l0.c cVar = this.viewModelFactory;
        if (cVar != null) {
            return cVar;
        }
        Intrinsics.B("viewModelFactory");
        return null;
    }

    public void observePayCoroutinesException(Fragment fragment, Il0.a[] aVarArr, Function1<? super PayException, Unit> function1, f fVar) {
        Intrinsics.j(fragment, "<this>");
        Intrinsics.j(aVarArr, "payCoroutines");
        Intrinsics.j(function1, "onDialogDismissAction");
        this.C.observePayCoroutinesException(fragment, aVarArr, function1, fVar);
    }
}
