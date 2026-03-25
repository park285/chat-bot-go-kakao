package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutGiftMiniThemeWebViewHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H8 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final ImageView c;
    public final TextView d;

    public H8(ConstraintLayout constraintLayout, ImageView imageView, ImageView imageView2, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = textView;
    }

    public static H8 a(View view) {
        int i = 2131364114;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364114);
        if (imageView != null) {
            i = 2131364115;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364115);
            if (imageView2 != null) {
                i = 2131364126;
                TextView textView = (TextView) H5.b.a(view, 2131364126);
                if (textView != null) {
                    return new H8((ConstraintLayout) view, imageView, imageView2, textView);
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
