package Lp;

import Kp.l;
import S2.o;
import android.app.Dialog;
import android.content.Context;
import com.kakao.talk.core.ui.widget.dialog.b;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Account.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\f\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, d2 = {"LLp/c;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "message", "Lkotlin/Function0;", "", "onPositiveClickListener", "onNegativeClickListener", "c", "(Landroid/content/Context;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "Ljava/util/concurrent/atomic/AtomicBoolean;", "b", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isShowingAlert", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class c {
    public static final c a = new c();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final AtomicBoolean isShowingAlert = new AtomicBoolean(false);
    public static final int c = 8;

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void d(c cVar, Context context, int i, Function0 function0, Function0 function02, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function0 = null;
        }
        if ((i2 & 8) != 0) {
            function02 = null;
        }
        cVar.c(context, i, function0, function02);
    }

    public static final Unit e(Function0 function0, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        isShowingAlert.set(false);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    public static final Unit f(Function0 function0, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        isShowingAlert.set(false);
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.a;
    }

    public final void c(Context context, int message, final Function0<Unit> onPositiveClickListener, final Function0<Unit> onNegativeClickListener) {
        Intrinsics.j(context, "context");
        if (isShowingAlert.getAndSet(true)) {
            return;
        }
        b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, context, null, 2, null).E(message).o(false).S(l.a, new Function2() { // from class: Lp.a
            public final Object invoke(Object obj, Object obj2) {
                return c.e(onPositiveClickListener, (Dialog) obj, obj2);
            }
        }).G(o.c, new Function2() { // from class: Lp.b
            public final Object invoke(Object obj, Object obj2) {
                return c.f(onNegativeClickListener, (Dialog) obj, obj2);
            }
        }).k0();
    }
}
