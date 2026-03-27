package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: PlusfriendManagerLogWithDateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Rd implements H5.a {
    public final LinearLayout a;
    public final Qd b;
    public final TextView c;
    public final View d;

    public Rd(LinearLayout linearLayout, Qd qd, TextView textView, View view) {
        this.a = linearLayout;
        this.b = qd;
        this.c = textView;
        this.d = view;
    }

    public static Rd a(View view) {
        int i = 2131364882;
        View viewA = H5.b.a(view, 2131364882);
        if (viewA != null) {
            Qd qdA = Qd.a(viewA);
            int i2 = 2131367343;
            TextView textView = (TextView) H5.b.a(view, 2131367343);
            if (textView != null) {
                i2 = 2131367651;
                View viewA2 = H5.b.a(view, 2131367651);
                if (viewA2 != null) {
                    return new Rd((LinearLayout) view, qdA, textView, viewA2);
                }
            }
            i = i2;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Rd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560805, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
