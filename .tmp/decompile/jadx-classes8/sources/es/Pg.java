package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: ThemeGroupTitleBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Pg implements H5.a {
    public final LinearLayout a;
    public final View b;
    public final ImageView c;
    public final TextView d;

    public Pg(LinearLayout linearLayout, View view, ImageView imageView, TextView textView) {
        this.a = linearLayout;
        this.b = view;
        this.c = imageView;
        this.d = textView;
    }

    public static Pg a(View view) {
        int i = 2131363262;
        View viewA = H5.b.a(view, 2131363262);
        if (viewA != null) {
            i = 2131364547;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364547);
            if (imageView != null) {
                i = 2131367504;
                TextView textView = (TextView) H5.b.a(view, 2131367504);
                if (textView != null) {
                    return new Pg((LinearLayout) view, viewA, imageView, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Pg c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561630, viewGroup, false);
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
