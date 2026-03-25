package Pm;

import Dr.a;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.kakao.talk.activity.lockscreen.passcode.BubblePassLockActivity;
import com.kakao.talk.activity.setting.BubbleLockSettingActivity;
import com.kakao.talk.bubble.alimtalk.model.AlimtalkAttachment;
import com.kakao.talk.core.ui.widget.dialog.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import ry0.AbstractC0820f;
import zf.m0;
import zf.p1;

/* JADX INFO: compiled from: LockViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u001b\u0010\fR\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u00020\u001c8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\"\u0010\u001eR\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b%\u0010&¨\u0006("}, d2 = {"LPm/q;", "LOm/f;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;", "attachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/alimtalk/model/AlimtalkAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "c0", "(Landroid/view/ViewGroup;)V", "", "title", "e0", "(Ljava/lang/String;)V", "message", "Landroid/view/View$OnClickListener;", "listener", "d0", "(Ljava/lang/String;Landroid/view/View$OnClickListener;)V", "", "x", "()Z", "w", "n", "W", "Landroid/widget/TextView;", "j", "Landroid/widget/TextView;", "txtName", "k", "txtTitle", "l", "btnAction", "Landroid/view/View;", "m", "Landroid/view/View;", "btnContainer", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class q extends AbstractC0820f {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TextView txtName;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public TextView txtTitle;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TextView btnAction;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public View btnContainer;

    /* JADX INFO: compiled from: LockViewItem.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[m0.values().length];
            try {
                iArr[m0.NO_ACCOUNT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[m0.NO_PASSWORD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[m0.LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, AlimtalkAttachment alimtalkAttachment) {
        super(context, alimtalkAttachment);
        Intrinsics.j(context, "context");
        Intrinsics.j(alimtalkAttachment, "attachment");
    }

    private final void c0(ViewGroup layout) {
        this.txtName = (TextView) layout.findViewById(2131367576);
        this.txtTitle = (TextView) layout.findViewById(2131362051);
        this.btnAction = (TextView) layout.findViewById(2131362546);
        this.btnContainer = layout.findViewById(2131362524);
    }

    private final void d0(String message, View.OnClickListener listener) {
        View view = null;
        if (StringsKt__StringsKt.z0(message)) {
            View view2 = this.btnContainer;
            if (view2 == null) {
                Intrinsics.B("btnContainer");
            } else {
                view = view2;
            }
            s50.h.e(view);
            return;
        }
        View view3 = this.btnContainer;
        if (view3 == null) {
            Intrinsics.B("btnContainer");
            view3 = null;
        }
        s50.h.o(view3);
        TextView textView = this.btnAction;
        if (textView == null) {
            Intrinsics.B("btnAction");
            textView = null;
        }
        textView.setText(message);
        TextView textView2 = this.btnAction;
        if (textView2 == null) {
            Intrinsics.B("btnAction");
            textView2 = null;
        }
        textView2.setOnClickListener(listener);
        TextView textView3 = this.btnAction;
        if (textView3 == null) {
            Intrinsics.B("btnAction");
            textView3 = null;
        }
        textView3.setContentDescription(message);
        P40.a aVar = P40.a.a;
        TextView textView4 = this.btnAction;
        if (textView4 == null) {
            Intrinsics.B("btnAction");
            textView4 = null;
        }
        P40.a.p(aVar, textView4, (String) null, 2, (Object) null);
    }

    private final void e0(String title) {
        TextView textView = null;
        if (title == null || StringsKt__StringsKt.z0(title)) {
            TextView textView2 = this.txtTitle;
            if (textView2 == null) {
                Intrinsics.B("txtTitle");
            } else {
                textView = textView2;
            }
            s50.h.e(textView);
            return;
        }
        TextView textView3 = this.txtTitle;
        if (textView3 == null) {
            Intrinsics.B("txtTitle");
            textView3 = null;
        }
        s50.h.o(textView3);
        TextView textView4 = this.txtTitle;
        if (textView4 == null) {
            Intrinsics.B("txtTitle");
        } else {
            textView = textView4;
        }
        textView.setText(title);
    }

    public static final void f0(final q qVar, View view) {
        b.a.I(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, qVar.getContext(), null, 2, null).E(2132019111).S(2132017165, new Function2() { // from class: Pm.p
            public final Object invoke(Object obj, Object obj2) {
                return q.g0(this.C, (Dialog) obj, obj2);
            }
        }), 2132017156, null, 2, null).e().X3();
    }

    public static final Unit g0(q qVar, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        Activity activityD = W40.d.d(qVar.getContext());
        if (activityD != null) {
            com.kakao.talk.activity.a.a.o(activityD, 150);
        }
        return Unit.a;
    }

    public static final void h0(final q qVar, View view) {
        b.a.I(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, qVar.getContext(), null, 2, null).E(2132019110).S(2132017165, new Function2() { // from class: Pm.o
            public final Object invoke(Object obj, Object obj2) {
                return q.i0(this.C, (Dialog) obj, obj2);
            }
        }), 2132017156, null, 2, null).e().X3();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit i0(q qVar, Dialog dialog, Object obj) throws NoWhenBranchMatchedException {
        Intrinsics.j(dialog, "<unused var>");
        Uri uri = Uri.parse(BubbleLockSettingActivity.S.c());
        Intrinsics.g(uri);
        Dr.c.a(uri, qVar.getContext(), null, true, a.b.a);
        return Unit.a;
    }

    public static final void j0(q qVar, View view) {
        qVar.getContext().startActivity(new Intent(qVar.getContext(), (Class<?>) BubblePassLockActivity.class));
    }

    @Override // ry0.AbstractC0820f
    public void W(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        c0(layout);
        TextView textView = this.txtName;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.B("txtName");
            textView = null;
        }
        textView.setText(2132020028);
        TextView textView3 = this.txtTitle;
        if (textView3 == null) {
            Intrinsics.B("txtTitle");
        } else {
            textView2 = textView3;
        }
        o(textView2);
        int i = a.a[p1.a.J().ordinal()];
        if (i == 1) {
            e0(getContext().getString(2132019113));
            String string = getContext().getString(2132026055);
            Intrinsics.i(string, "getString(...)");
            d0(string, new View.OnClickListener() { // from class: Pm.l
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q.f0(this.C, view);
                }
            });
            return;
        }
        if (i == 2) {
            e0(getContext().getString(2132019113));
            String string2 = getContext().getString(2132026055);
            Intrinsics.i(string2, "getString(...)");
            d0(string2, new View.OnClickListener() { // from class: Pm.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    q.h0(this.C, view);
                }
            });
            return;
        }
        if (i != 3) {
            return;
        }
        e0(getContext().getString(2132019112));
        String string3 = getContext().getString(2132026054);
        Intrinsics.i(string3, "getString(...)");
        d0(string3, new View.OnClickListener() { // from class: Pm.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                q.j0(this.C, view);
            }
        });
    }

    @Override // ry0.AbstractC0820f
    public void n(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        getInflater().inflate(2131558850, layout, true);
    }

    @Override // ry0.AbstractC0820f
    public boolean w() {
        return false;
    }

    @Override // ry0.AbstractC0820f
    public boolean x() {
        return false;
    }
}
