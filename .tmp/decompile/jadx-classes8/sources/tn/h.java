package tn;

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
import com.kakao.talk.core.ui.widget.dialog.b;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import zf.m0;
import zf.p1;

/* JADX INFO: compiled from: UniversalLockCoverItemUniversal.kt */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001a\u0010\u0011\u001a\u00020\r8\u0016X\u0096D¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Ltn/h;", "Ltn/c;", "Landroid/content/Context;", "context", "Landroid/view/ViewGroup;", "container", "Landroid/view/View$OnLongClickListener;", "onLongClickListener", "<init>", "(Landroid/content/Context;Landroid/view/ViewGroup;Landroid/view/View$OnLongClickListener;)V", "", "e", "()V", "", "I", "c", "()I", "layoutResId", "Lzf/m0;", "f", "Lzf/m0;", "lockState", "app_realRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class h extends c {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final int layoutResId;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final m0 lockState;

    /* JADX INFO: compiled from: UniversalLockCoverItemUniversal.kt */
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
    public h(Context context, ViewGroup viewGroup, View.OnLongClickListener onLongClickListener) {
        super(context, viewGroup, onLongClickListener);
        Intrinsics.j(context, "context");
        Intrinsics.j(viewGroup, "container");
        this.layoutResId = 2131558857;
        this.lockState = p1.a.J();
    }

    public static final void j(final h hVar, View view) {
        int i = a.a[hVar.lockState.ordinal()];
        if (i == 1) {
            b.a.I(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, hVar.getContext(), null, 2, null).E(2132019111).S(2132017165, new Function2() { // from class: tn.f
                public final Object invoke(Object obj, Object obj2) {
                    return h.k(this.C, (Dialog) obj, obj2);
                }
            }), 2132017156, null, 2, null).e().X3();
        } else if (i == 2) {
            b.a.I(b.Companion.d(com.kakao.talk.core.ui.widget.dialog.b.INSTANCE, hVar.getContext(), null, 2, null).E(2132019110).S(2132017165, new Function2() { // from class: tn.g
                public final Object invoke(Object obj, Object obj2) {
                    return h.l(this.C, (Dialog) obj, obj2);
                }
            }), 2132017156, null, 2, null).e().X3();
        } else {
            if (i != 3) {
                return;
            }
            hVar.getContext().startActivity(new Intent(hVar.getContext(), (Class<?>) BubblePassLockActivity.class));
        }
    }

    public static final Unit k(h hVar, Dialog dialog, Object obj) {
        Intrinsics.j(dialog, "<unused var>");
        Activity activityD = W40.d.d(hVar.getContext());
        if (activityD != null) {
            com.kakao.talk.activity.a.a.o(activityD, 150);
        }
        return Unit.a;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public static final Unit l(h hVar, Dialog dialog, Object obj) throws NoWhenBranchMatchedException {
        Intrinsics.j(dialog, "<unused var>");
        Uri uri = Uri.parse(BubbleLockSettingActivity.S.c());
        Intrinsics.g(uri);
        Dr.c.a(uri, hVar.getContext(), null, true, a.b.a);
        return Unit.a;
    }

    @Override // tn.c
    /* JADX INFO: renamed from: c, reason: from getter */
    public int getLayoutResId() {
        return this.layoutResId;
    }

    @Override // tn.c
    public void e() {
        TextView textView = (TextView) d().findViewById(2131365277);
        TextView textView2 = (TextView) d().findViewById(2131362514);
        Intrinsics.g(textView);
        s50.h.o(textView);
        Intrinsics.g(textView2);
        s50.h.o(textView2);
        int i = a.a[this.lockState.ordinal()];
        if (i == 1 || i == 2) {
            textView.setText(getContext().getString(2132019113));
            textView2.setText(getContext().getString(2132026055));
        } else if (i != 3) {
            s50.h.e(textView);
            s50.h.e(textView2);
        } else {
            textView.setText(getContext().getString(2132019112));
            textView2.setText(getContext().getString(2132026054));
        }
        P40.a.p(P40.a.a, textView2, (String) null, 2, (Object) null);
        textView2.setOnClickListener(new View.OnClickListener() { // from class: tn.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                h.j(this.C, view);
            }
        });
    }
}
