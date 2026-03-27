package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: FriendFeedLayoutItemPlaceBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E5 implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final TextView c;

    public E5(LinearLayout linearLayout, ImageView imageView, TextView textView) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = textView;
    }

    public static E5 a(View view) {
        int i = 2131364182;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364182);
        if (imageView != null) {
            i = 2131365791;
            TextView textView = (TextView) H5.b.a(view, 2131365791);
            if (textView != null) {
                return new E5((LinearLayout) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
