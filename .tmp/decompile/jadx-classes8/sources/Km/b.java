package Km;

import android.app.Dialog;
import android.content.Context;
import com.kakao.talk.core.ui.widget.dialog.b;
import eA.C1938i;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: AlimtalkSubDeviceApprovalDelegator.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"LKm/b;", "", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "chatRoomId", "Lkotlin/Function0;", "", "agreeCallback", "b", "(JLkotlin/jvm/functions/Function0;)V", "e", "(J)V", "a", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class b {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    public b(Context context) {
        Intrinsics.j(context, "context");
        this.context = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void c(b bVar, long j, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        bVar.b(j, function0);
    }

    public static final Unit d(Function0 function0, b bVar, long j, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        if (function0 != null) {
            function0.invoke();
        }
        bVar.e(j);
        return Unit.a;
    }

    public final void b(final long chatRoomId, final Function0<Unit> agreeCallback) {
        b.a.I(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, this.context, null, 2, null).e0(2132017860).E(2132017858).S(2132017153, new Function2() { // from class: Km.a
            public final Object invoke(Object obj, Object obj2) {
                return b.d(agreeCallback, this, chatRoomId, (Dialog) obj, obj2);
            }
        }), 2132017156, null, 2, null).o(false).k0();
    }

    public final void e(long chatRoomId) {
        Qm.a.g.G(true);
        Tp.a.a.c(new C1938i(81, Long.valueOf(chatRoomId)), 300L);
    }
}
