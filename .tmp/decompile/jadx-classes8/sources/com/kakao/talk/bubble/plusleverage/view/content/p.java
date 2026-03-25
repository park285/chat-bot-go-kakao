package com.kakao.talk.bubble.plusleverage.view.content;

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
import com.kakao.talk.bubble.plusleverage.model.PlusLeverageAttachment;
import com.kakao.talk.core.ui.widget.dialog.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import zf.m0;
import zf.p1;

/* JADX INFO: compiled from: PlusLockViewItem.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\fR\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0015R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0015R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 ¨\u0006\""}, d2 = {"Lcom/kakao/talk/bubble/plusleverage/view/content/p;", "Lcom/kakao/talk/bubble/plusleverage/view/content/n;", "Landroid/content/Context;", "context", "Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;", "leverageAttachment", "<init>", "(Landroid/content/Context;Lcom/kakao/talk/bubble/plusleverage/model/PlusLeverageAttachment;)V", "Landroid/view/ViewGroup;", "layout", "", "t1", "(Landroid/view/ViewGroup;)V", "", "g0", "()Z", "h0", "y", "p1", "Landroid/widget/TextView;", "v", "Landroid/widget/TextView;", "txtName", "w", "titleView", "Landroid/view/View;", "x", "Landroid/view/View;", "buttonContainer", "buttonView", "Lzf/m0;", "z", "Lzf/m0;", "lockState", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class p extends n {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public TextView txtName;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public TextView titleView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View buttonContainer;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public TextView buttonView;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public m0 lockState;

    /* JADX INFO: compiled from: PlusLockViewItem.kt */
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
    public p(Context context, PlusLeverageAttachment plusLeverageAttachment) {
        super(context, plusLeverageAttachment.getLeverageInfo());
        Intrinsics.j(context, "context");
        Intrinsics.j(plusLeverageAttachment, "leverageAttachment");
        this.lockState = p1.a.J();
    }

    private final void t1(ViewGroup layout) {
        this.txtName = (TextView) layout.findViewById(2131367576);
        this.titleView = (TextView) layout.findViewById(2131364991);
        this.buttonContainer = layout.findViewById(2131362524);
        this.buttonView = (TextView) layout.findViewById(2131362546);
    }

    public static final void u1(final p pVar, View view) {
        int i = a.a[pVar.lockState.ordinal()];
        if (i == 1) {
            b.a.I(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, pVar.getContext(), null, 2, null).E(2132019111).S(2132017165, new Function2() { // from class: jn.F
                public final Object invoke(Object obj, Object obj2) {
                    return com.kakao.talk.bubble.plusleverage.view.content.p.v1(this.C, (Dialog) obj, obj2);
                }
            }), 2132017156, null, 2, null).e().X3();
        } else if (i == 2) {
            b.a.I(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, pVar.getContext(), null, 2, null).E(2132019110).S(2132017165, new Function2() { // from class: jn.G
                public final Object invoke(Object obj, Object obj2) {
                    return com.kakao.talk.bubble.plusleverage.view.content.p.w1(this.C, (Dialog) obj, obj2);
                }
            }), 2132017156, null, 2, null).e().X3();
        } else {
            if (i != 3) {
                return;
            }
            pVar.getContext().startActivity(new Intent(pVar.getContext(), (Class<?>) BubblePassLockActivity.class));
        }
    }

    public static final Unit v1(p pVar, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        Activity activityD = W40.d.d(pVar.getContext());
        if (activityD != null) {
            com.kakao.talk.activity.a.a.o(activityD, 150);
        }
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit w1(p pVar, Dialog dialog, Object obj) throws NoWhenBranchMatchedException {
        Intrinsics.j(dialog, "<unused var>");
        Uri uri = Uri.parse(BubbleLockSettingActivity.S.c());
        Intrinsics.g(uri);
        Dr.c.a(uri, pVar.getContext(), null, true, a.b.a);
        return Unit.a;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public boolean g0() {
        return false;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public boolean h0() {
        return true;
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void p1(ViewGroup layout) {
        String string;
        String string2;
        Intrinsics.j(layout, "layout");
        t1(layout);
        int i = a.a[this.lockState.ordinal()];
        boolean z = true;
        if (i == 1 || i == 2) {
            string = getContext().getString(2132019113);
            string2 = getContext().getString(2132026055);
        } else if (i != 3) {
            string = null;
            string2 = null;
        } else {
            string = getContext().getString(2132019112);
            string2 = getContext().getString(2132026054);
        }
        boolean z2 = string == null || StringsKt__StringsKt.z0(string);
        if (string2 != null && !StringsKt__StringsKt.z0(string2)) {
            z = false;
        }
        TextView textView = this.txtName;
        if (textView != null) {
            textView.setText(2132020028);
        }
        TextView textView2 = this.titleView;
        if (textView2 != null) {
            textView2.setVisibility(!z2 ? 0 : 8);
        }
        View view = this.buttonContainer;
        if (view != null) {
            view.setVisibility(z ? 8 : 0);
        }
        TextView textView3 = this.titleView;
        if (textView3 != null) {
            textView3.setText(string);
        }
        TextView textView4 = this.buttonView;
        if (textView4 != null) {
            textView4.setText(string2);
        }
        TextView textView5 = this.buttonView;
        if (textView5 != null) {
            textView5.setContentDescription(string2);
        }
        TextView textView6 = this.buttonView;
        if (textView6 != null) {
            textView6.setContentDescription(string2);
            P40.a.p(P40.a.a, textView6, (String) null, 2, (Object) null);
        }
        TextView textView7 = this.buttonView;
        if (textView7 != null) {
            textView7.setOnClickListener(new View.OnClickListener() { // from class: jn.E
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    com.kakao.talk.bubble.plusleverage.view.content.p.u1(this.C, view2);
                }
            });
        }
    }

    @Override // com.kakao.talk.bubble.plusleverage.view.content.n
    public void y(ViewGroup layout) {
        Intrinsics.j(layout, "layout");
        super.y(layout);
        getInflater().inflate(2131558934, layout, true);
    }
}
