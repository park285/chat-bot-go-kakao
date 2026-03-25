package com.kakao.talk.core.ui.widget.dialog;

import S2.o;
import W40.d;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import androidx.fragment.app.FragmentActivity;
import com.kakao.talk.core.ui.widget.dialog.a;
import com.kakao.talk.core.ui.widget.dialog.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Alertable.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J;\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJc\u0010\u0014\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015JO\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018Jc\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\u0011\u001a\u00020\u000f2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\b\b\u0002\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001e\u0010 \u001a\u0004\u0018\u00010\u001b8&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006!"}, d2 = {"Lcom/kakao/talk/core/ui/widget/dialog/a;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "", "message", "", "cancelable", "Lkotlin/Function0;", "", "positive", "u1", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;)V", "Landroid/content/Context;", "context", "", "titleId", "positiveBtnResId", "negative", "negativeBtnResId", "H1", "(Landroid/content/Context;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function0;I)V", "messageResId", "D0", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/Integer;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "t2", "(Landroidx/fragment/app/FragmentActivity;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function0;I)V", "Lcom/kakao/talk/core/ui/widget/dialog/b;", "getDialog", "()Lcom/kakao/talk/core/ui/widget/dialog/b;", "y1", "(Lcom/kakao/talk/core/ui/widget/dialog/b;)V", "dialog", "core_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface a {

    /* JADX INFO: renamed from: com.kakao.talk.core.ui.widget.dialog.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Alertable.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class C0287a {
        public static void f(a aVar) {
            try {
                b dialog = aVar.getDialog();
                if (dialog != null) {
                    dialog.dismiss();
                }
            } catch (Exception unused) {
            } finally {
                aVar.y1(null);
            }
        }

        public static void g(final a aVar, FragmentActivity fragmentActivity, String str, boolean z, final Function0<Unit> function0) {
            b dialog;
            Intrinsics.j(fragmentActivity, "activity");
            Intrinsics.j(str, "message");
            if (!fragmentActivity.isFinishing() && (dialog = aVar.getDialog()) != null) {
                dialog.dismiss();
            }
            if (fragmentActivity.isFinishing()) {
                return;
            }
            aVar.y1(b.Companion.d(b.INSTANCE, fragmentActivity, null, 2, null).F(str).S(o.d, new Function2() { // from class: sr.a
                public final Object invoke(Object obj, Object obj2) {
                    return a.C0287a.i(function0, (Dialog) obj, obj2);
                }
            }).o(z).O(new DialogInterface.OnDismissListener() { // from class: sr.b
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    a.C0287a.j(aVar, dialogInterface);
                }
            }).e());
            b dialog2 = aVar.getDialog();
            if (dialog2 != null) {
                dialog2.X3();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void h(a aVar, FragmentActivity fragmentActivity, String str, boolean z, Function0 function0, int i, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showAlert");
            }
            if ((i & 4) != 0) {
                z = true;
            }
            if ((i & 8) != 0) {
                function0 = null;
            }
            aVar.u1(fragmentActivity, str, z, function0);
        }

        public static Unit i(Function0 function0, Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.a;
        }

        public static void j(a aVar, DialogInterface dialogInterface) {
            aVar.y1(null);
        }

        public static void k(a aVar, Context context, Integer num, String str, Function0<Unit> function0, int i, Function0<Unit> function02, int i2) {
            Intrinsics.j(context, "context");
            Intrinsics.j(str, "message");
            Activity activityD = d.d(context);
            FragmentActivity fragmentActivity = activityD instanceof FragmentActivity ? (FragmentActivity) activityD : null;
            if (fragmentActivity == null) {
                return;
            }
            aVar.t2(fragmentActivity, num, str, function0, i, function02, i2);
        }

        public static void l(a aVar, FragmentActivity fragmentActivity, Integer num, int i, Function0<Unit> function0, Function0<Unit> function02) {
            Intrinsics.j(fragmentActivity, "activity");
            String string = fragmentActivity.getResources().getString(i);
            Intrinsics.i(string, "getString(...)");
            p(aVar, fragmentActivity, num, string, function0, 0, function02, 0, 80, null);
        }

        public static void m(final a aVar, FragmentActivity fragmentActivity, Integer num, String str, final Function0<Unit> function0, int i, final Function0<Unit> function02, int i2) {
            b dialog;
            Intrinsics.j(fragmentActivity, "activity");
            Intrinsics.j(str, "message");
            if (!fragmentActivity.isFinishing() && (dialog = aVar.getDialog()) != null) {
                dialog.dismiss();
            }
            if (fragmentActivity.isFinishing()) {
                return;
            }
            b.a aVarD = b.Companion.d(b.INSTANCE, fragmentActivity, null, 2, null);
            if (num != null) {
                aVarD.e0(num.intValue());
            }
            b.a aVarS = aVarD.F(str).S(i, new Function2() { // from class: sr.c
                public final Object invoke(Object obj, Object obj2) {
                    return a.C0287a.q(function0, (Dialog) obj, obj2);
                }
            });
            if (function02 != null) {
                aVarS.G(i2, new Function2() { // from class: sr.d
                    public final Object invoke(Object obj, Object obj2) {
                        return a.C0287a.r(function02, (Dialog) obj, obj2);
                    }
                });
            }
            aVar.y1(aVarS.O(new DialogInterface.OnDismissListener() { // from class: sr.e
                @Override // android.content.DialogInterface.OnDismissListener
                public final void onDismiss(DialogInterface dialogInterface) {
                    a.C0287a.s(aVar, dialogInterface);
                }
            }).e());
            b dialog2 = aVar.getDialog();
            if (dialog2 != null) {
                dialog2.X3();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void n(a aVar, Context context, Integer num, String str, Function0 function0, int i, Function0 function02, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showConfirm");
            }
            if ((i3 & 2) != 0) {
                num = null;
            }
            if ((i3 & 8) != 0) {
                function0 = null;
            }
            if ((i3 & 16) != 0) {
                i = o.d;
            }
            if ((i3 & 32) != 0) {
                function02 = null;
            }
            if ((i3 & 64) != 0) {
                i2 = o.b;
            }
            aVar.H1(context, num, str, function0, i, function02, i2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void o(a aVar, FragmentActivity fragmentActivity, Integer num, int i, Function0 function0, Function0 function02, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showConfirm");
            }
            if ((i2 & 2) != 0) {
                num = null;
            }
            if ((i2 & 8) != 0) {
                function0 = null;
            }
            if ((i2 & 16) != 0) {
                function02 = null;
            }
            aVar.D0(fragmentActivity, num, i, function0, function02);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void p(a aVar, FragmentActivity fragmentActivity, Integer num, String str, Function0 function0, int i, Function0 function02, int i2, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showConfirm");
            }
            if ((i3 & 2) != 0) {
                num = null;
            }
            if ((i3 & 8) != 0) {
                function0 = null;
            }
            if ((i3 & 16) != 0) {
                i = o.d;
            }
            if ((i3 & 32) != 0) {
                function02 = null;
            }
            if ((i3 & 64) != 0) {
                i2 = o.b;
            }
            aVar.t2(fragmentActivity, num, str, function0, i, function02, i2);
        }

        public static Unit q(Function0 function0, Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.a;
        }

        public static Unit r(Function0 function0, Dialog dialog, Object obj) {
            Intrinsics.j(dialog, "<unused var>");
            function0.invoke();
            return Unit.a;
        }

        public static void s(a aVar, DialogInterface dialogInterface) {
            aVar.y1(null);
        }
    }

    void D0(FragmentActivity activity, Integer titleId, int messageResId, Function0<Unit> positive, Function0<Unit> negative);

    void H1(Context context, Integer titleId, String message, Function0<Unit> positive, int positiveBtnResId, Function0<Unit> negative, int negativeBtnResId);

    b getDialog();

    void t2(FragmentActivity activity, Integer titleId, String message, Function0<Unit> positive, int positiveBtnResId, Function0<Unit> negative, int negativeBtnResId);

    void u1(FragmentActivity activity, String message, boolean cancelable, Function0<Unit> positive);

    void y1(b bVar);
}
