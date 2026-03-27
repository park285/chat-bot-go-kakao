package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;

/* JADX INFO: renamed from: es.j9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutTchMediaImageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2220j9 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final ImageView c;
    public final SubsamplingScaleImageView d;
    public final View e;
    public final TextView f;
    public final TextView g;

    public C2220j9(ConstraintLayout constraintLayout, View view, ImageView imageView, SubsamplingScaleImageView subsamplingScaleImageView, View view2, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = imageView;
        this.d = subsamplingScaleImageView;
        this.e = view2;
        this.f = textView;
        this.g = textView2;
    }

    public static C2220j9 a(View view) {
        int i = 2131362308;
        View viewA = H5.b.a(view, 2131362308);
        if (viewA != null) {
            i = 2131364029;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364029);
            if (imageView != null) {
                i = 2131364297;
                SubsamplingScaleImageView subsamplingScaleImageViewA = H5.b.a(view, 2131364297);
                if (subsamplingScaleImageViewA != null) {
                    i = 2131367230;
                    View viewA2 = H5.b.a(view, 2131367230);
                    if (viewA2 != null) {
                        i = 2131367405;
                        TextView textView = (TextView) H5.b.a(view, 2131367405);
                        if (textView != null) {
                            i = 2131367441;
                            TextView textView2 = (TextView) H5.b.a(view, 2131367441);
                            if (textView2 != null) {
                                return new C2220j9((ConstraintLayout) view, viewA, imageView, subsamplingScaleImageViewA, viewA2, textView, textView2);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2220j9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560328, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
