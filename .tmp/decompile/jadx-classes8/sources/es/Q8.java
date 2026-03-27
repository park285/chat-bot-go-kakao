package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutPlusCardHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Q8 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final View c;
    public final ImageView d;
    public final C2460wg e;
    public final ConstraintLayout f;
    public final ConstraintLayout g;
    public final TextView h;

    public Q8(ConstraintLayout constraintLayout, ImageView imageView, View view, ImageView imageView2, C2460wg c2460wg, ConstraintLayout constraintLayout2, ConstraintLayout constraintLayout3, TextView textView) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = view;
        this.d = imageView2;
        this.e = c2460wg;
        this.f = constraintLayout2;
        this.g = constraintLayout3;
        this.h = textView;
    }

    public static Q8 a(View view) {
        int i = 2131362488;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362488);
        if (imageView != null) {
            i = 2131362589;
            View viewA = H5.b.a(view, 2131362589);
            if (viewA != null) {
                i = 2131364554;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364554);
                if (imageView2 != null) {
                    i = 2131366098;
                    View viewA2 = H5.b.a(view, 2131366098);
                    if (viewA2 != null) {
                        C2460wg c2460wgA = C2460wg.a(viewA2);
                        i = 2131366263;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131366263);
                        if (constraintLayoutA != null) {
                            ConstraintLayout constraintLayout = (ConstraintLayout) view;
                            i = 2131367388;
                            TextView textView = (TextView) H5.b.a(view, 2131367388);
                            if (textView != null) {
                                return new Q8(constraintLayout, imageView, viewA, imageView2, c2460wgA, constraintLayoutA, constraintLayout, textView);
                            }
                        }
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
