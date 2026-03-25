package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutCommerceNoThemeRefreshViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B8 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;

    public B8(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = textView;
    }

    public static B8 a(View view) {
        int i = 2131362859;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362859);
        if (imageView != null) {
            i = 2131366166;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131366166);
            if (imageView2 != null) {
                i = 2131366167;
                TextView textView = (TextView) H5.b.a(view, 2131366167);
                if (textView != null) {
                    return new B8((ConstraintLayout) view, imageView, imageView2, textView);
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
