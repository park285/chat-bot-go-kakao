package Tt;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import com.kakao.talk.core.ui.widget.dialog.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import yM.t;

/* JADX INFO: compiled from: DrawerModuleLoadFailedDialog.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroid/content/Context;", "context", "Lkotlin/Function0;", "", "onDismiss", "f", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)V", "Lcom/kakao/talk/core/ui/widget/dialog/b;", "c", "(Landroid/content/Context;Lkotlin/jvm/functions/Function0;)Lcom/kakao/talk/core/ui/widget/dialog/b;", "app_realRelease"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n {
    public static final b c(final Context context, final Function0<Unit> function0) {
        Intrinsics.j(context, "context");
        return b.Companion.d(b.INSTANCE, context, null, 2, null).e0(2132021827).E(2132021826).S(2132021825, new Function2() { // from class: Tt.l
            public final Object invoke(Object obj, Object obj2) {
                return n.d(context, (Dialog) obj, obj2);
            }
        }).O(new DialogInterface.OnDismissListener() { // from class: Tt.m
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                n.e(function0, dialogInterface);
            }
        }).e();
    }

    public static final Unit d(Context context, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        t.Q().startHelpActivity(context, "https://cs.kakao.com/requests?category=505&locale=ko&service=8&node=30555");
        return Unit.a;
    }

    public static final void e(Function0 function0, DialogInterface dialogInterface) {
        if (function0 != null) {
            function0.invoke();
        }
    }

    public static final void f(Context context, Function0<Unit> function0) {
        Intrinsics.j(context, "context");
        Intrinsics.j(function0, "onDismiss");
        c(context, function0).X3();
    }
}
