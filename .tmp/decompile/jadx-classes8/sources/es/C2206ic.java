package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: renamed from: es.ic, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendDialogButtonLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2206ic implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final LinearLayout c;

    public C2206ic(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2) {
        this.a = linearLayout;
        this.b = textView;
        this.c = linearLayout2;
    }

    public static C2206ic a(View view) {
        int i = 2131362381;
        TextView textView = (TextView) H5.b.a(view, 2131362381);
        if (textView != null) {
            i = 2131362451;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362451);
            if (linearLayout != null) {
                return new C2206ic((LinearLayout) view, textView, linearLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
