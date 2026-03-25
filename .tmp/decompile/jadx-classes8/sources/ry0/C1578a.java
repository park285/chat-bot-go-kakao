package ry0;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import com.kakaopay.fit.compose.module.bottomsheet.internal.q0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import rx0.a;
import ry0.A0;
import ry0.O;
import ry0.i;

/* JADX INFO: renamed from: a90.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: SameCiUtils.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a'\u0010\u0005\u001a\u00020\u0004*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\u000b\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\bH\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001d\u0010\u0011\u001a\u00020\u0004*\u00020\u00002\b\b\u0002\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/content/Context;", "Lkotlin/Pair;", "", "data", "", "a", "(Landroid/content/Context;Lkotlin/Pair;)V", "Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;", "Lry0/M;", "coroutineScope", "Lry0/A0;", "c", "(Lcom/kakaopay/fit/compose/module/bottomsheet/internal/q0;Lry0/M;)Lry0/A0;", "Landroid/app/Activity;", "b", "(Landroid/content/Context;)Landroid/app/Activity;", "tokenTransactionId", "d", "(Landroid/content/Context;Ljava/lang/String;)V", "sameci_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class C1578a {

    /* JADX INFO: renamed from: a90.a$a, reason: from Kotlin metadata */
    /* JADX INFO: compiled from: SameCiUtils.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lry0/M;", "", "<anonymous>", "(Lry0/M;)V"}, k = 3, mv = {2, 1, 0})
    @DebugMetadata(c = "com.kakaopay.account.sameci.utils.SameCiUtilsKt$hide$1", f = "SameCiUtils.kt", l = {26}, m = "invokeSuspend")
    public static final class M extends SuspendLambda implements Function2<ry0.M, Continuation<? super Unit>, Object> {
        public int C;
        public final /* synthetic */ q0 D;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public M(q0 q0Var, Continuation<? super M> continuation) {
            super(2, continuation);
            this.D = q0Var;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new M(this.D, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = a.f();
            int i = this.C;
            if (i == 0) {
                ResultKt.b(obj);
                q0 q0Var = this.D;
                this.C = 1;
                if (q0Var.n(this) == objF) {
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

    public static final void a(Context context, Pair<String, String> pair) {
        Intrinsics.j(context, "<this>");
        Intrinsics.j(pair, "data");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.h(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText((CharSequence) pair.g(), (CharSequence) pair.h()));
    }

    public static final Activity b(Context context) {
        Intrinsics.j(context, "<this>");
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public static final A0 c(q0 q0Var, ry0.M m) {
        Intrinsics.j(q0Var, "<this>");
        Intrinsics.j(m, "coroutineScope");
        return i.d(m, (CoroutineContext) null, (O) null, new M(q0Var, null), 3, (Object) null);
    }

    public static final void d(Context context, String str) {
        Intrinsics.j(context, "<this>");
        Intrinsics.j(str, "tokenTransactionId");
        Activity activityB = b(context);
        if (activityB != null) {
            Intent intent = new Intent();
            intent.putExtra("token_transaction_id", str);
            Unit unit = Unit.a;
            activityB.setResult(-1, intent);
            activityB.finish();
        }
    }

    public static /* synthetic */ void e(Context context, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        d(context, str);
    }
}
