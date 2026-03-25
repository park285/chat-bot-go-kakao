package es;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: FragmentPlusBrandImageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F4 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final ImageView c;
    public final View d;
    public final View e;

    public F4(ConstraintLayout constraintLayout, View view, ImageView imageView, View view2, View view3) {
        this.a = constraintLayout;
        this.b = view;
        this.c = imageView;
        this.d = view2;
        this.e = view3;
    }

    public static F4 a(View view) {
        int i = 2131363240;
        View viewA = H5.b.a(view, 2131363240);
        if (viewA != null) {
            i = 2131364571;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364571);
            if (imageView != null) {
                i = 2131364950;
                View viewA2 = H5.b.a(view, 2131364950);
                if (viewA2 != null) {
                    i = 2131366241;
                    View viewA3 = H5.b.a(view, 2131366241);
                    if (viewA3 != null) {
                        return new F4((ConstraintLayout) view, viewA, imageView, viewA2, viewA3);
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
