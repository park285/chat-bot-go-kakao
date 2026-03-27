package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutForDdayType17Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C8 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final LinearLayout c;
    public final LinearLayout d;
    public final ImageView e;
    public final ImageView f;
    public final TextView g;
    public final ConstraintLayout h;

    public C8(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, LinearLayout linearLayout3, ImageView imageView, ImageView imageView2, TextView textView, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = linearLayout2;
        this.d = linearLayout3;
        this.e = imageView;
        this.f = imageView2;
        this.g = textView;
        this.h = constraintLayout2;
    }

    public static C8 a(View view) {
        int i = 2131362555;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362555);
        if (linearLayout != null) {
            i = 2131363123;
            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131363123);
            if (linearLayout2 != null) {
                i = 2131363133;
                LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131363133);
                if (linearLayout3 != null) {
                    i = 2131364334;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364334);
                    if (imageView != null) {
                        i = 2131364384;
                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131364384);
                        if (imageView2 != null) {
                            i = 2131367349;
                            TextView textView = (TextView) H5.b.a(view, 2131367349);
                            if (textView != null) {
                                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                                return new C8(constraintLayout, linearLayout, linearLayout2, linearLayout3, imageView, imageView2, textView, constraintLayout);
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
