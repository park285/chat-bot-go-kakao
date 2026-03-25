package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutForEasyWebNavigationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F8 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ConstraintLayout d;
    public final ImageView e;
    public final TextView f;

    public F8(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout2, ImageView imageView3, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = constraintLayout2;
        this.e = imageView3;
        this.f = textView;
    }

    public static F8 a(View view) {
        int i = 2131362520;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362520);
        if (imageView != null) {
            i = 2131362523;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362523);
            if (imageView2 != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                i = 2131364295;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131364295);
                if (imageView3 != null) {
                    i = 2131367088;
                    TextView textView = (TextView) H5.b.a(view, 2131367088);
                    if (textView != null) {
                        return new F8(constraintLayout, imageView, imageView2, constraintLayout, imageView3, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
