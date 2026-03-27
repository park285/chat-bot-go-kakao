package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: FriendFeedLayoutItemTagChipBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F5 implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final ImageView c;
    public final TextView d;

    public F5(LinearLayout linearLayout, LinearLayout linearLayout2, ImageView imageView, TextView textView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = imageView;
        this.d = textView;
    }

    public static F5 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i = 2131366895;
        ImageView imageView = (ImageView) H5.b.a(view, 2131366895);
        if (imageView != null) {
            i = 2131366896;
            TextView textView = (TextView) H5.b.a(view, 2131366896);
            if (textView != null) {
                return new F5(linearLayout, linearLayout, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static F5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559562, viewGroup, false);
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
