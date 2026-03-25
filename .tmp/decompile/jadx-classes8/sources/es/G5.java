package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: FriendFeedLayoutPostTextContentsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G5 implements H5.a {
    public final LinearLayout a;
    public final TextView b;
    public final LinearLayout c;
    public final TextView d;

    public G5(LinearLayout linearLayout, TextView textView, LinearLayout linearLayout2, TextView textView2) {
        this.a = linearLayout;
        this.b = textView;
        this.c = linearLayout2;
        this.d = textView2;
    }

    public static G5 a(View view) {
        int i = 2131363190;
        TextView textView = (TextView) H5.b.a(view, 2131363190);
        if (textView != null) {
            i = 2131363196;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363196);
            if (linearLayout != null) {
                i = 2131365338;
                TextView textView2 = (TextView) H5.b.a(view, 2131365338);
                if (textView2 != null) {
                    return new G5((LinearLayout) view, textView, linearLayout, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
