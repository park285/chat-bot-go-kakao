package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: ShakehomeItemLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Nf implements H5.a {
    public final FrameLayout a;
    public final ConstraintLayout b;
    public final TextView c;
    public final ImageView d;
    public final TextView e;

    public Nf(FrameLayout frameLayout, ConstraintLayout constraintLayout, TextView textView, ImageView imageView, TextView textView2) {
        this.a = frameLayout;
        this.b = constraintLayout;
        this.c = textView;
        this.d = imageView;
        this.e = textView2;
    }

    public static Nf a(View view) {
        int i = 2131366511;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366511);
        if (constraintLayoutA != null) {
            i = 2131366512;
            TextView textView = (TextView) H5.b.a(view, 2131366512);
            if (textView != null) {
                i = 2131366513;
                ImageView imageView = (ImageView) H5.b.a(view, 2131366513);
                if (imageView != null) {
                    i = 2131366514;
                    TextView textView2 = (TextView) H5.b.a(view, 2131366514);
                    if (textView2 != null) {
                        return new Nf((FrameLayout) view, constraintLayoutA, textView, imageView, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Nf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561539, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
