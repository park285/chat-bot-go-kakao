package es;

import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.s8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: KeyboardToolbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2380s8 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final LinearLayout c;
    public final View d;
    public final ImageView e;
    public final HorizontalScrollView f;
    public final LinearLayout g;

    public C2380s8(ConstraintLayout constraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, View view, ImageView imageView, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout3) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = linearLayout2;
        this.d = view;
        this.e = imageView;
        this.f = horizontalScrollView;
        this.g = linearLayout3;
    }

    public static C2380s8 a(View view) {
        int i = 2131362669;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362669);
        if (linearLayout != null) {
            i = 2131364048;
            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131364048);
            if (linearLayout2 != null) {
                i = 2131365023;
                View viewA = H5.b.a(view, 2131365023);
                if (viewA != null) {
                    i = 2131365338;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131365338);
                    if (imageView != null) {
                        i = 2131366346;
                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) H5.b.a(view, 2131366346);
                        if (horizontalScrollView != null) {
                            i = 2131367266;
                            LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131367266);
                            if (linearLayout3 != null) {
                                return new C2380s8((ConstraintLayout) view, linearLayout, linearLayout2, viewA, imageView, horizontalScrollView, linearLayout3);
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
