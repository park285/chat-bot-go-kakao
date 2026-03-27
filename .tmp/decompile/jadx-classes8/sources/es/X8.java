package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: LayoutProfileCongratsEmojiListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X8 implements H5.a {
    public final ConstraintLayout a;
    public final Guideline b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;

    public X8(ConstraintLayout constraintLayout, Guideline guideline, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
        this.a = constraintLayout;
        this.b = guideline;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
    }

    public static X8 a(View view) {
        int i = 2131364085;
        Guideline guidelineA = H5.b.a(view, 2131364085);
        if (guidelineA != null) {
            i = 2131364314;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364314);
            if (imageView != null) {
                i = 2131364315;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131364315);
                if (imageView2 != null) {
                    i = 2131364316;
                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131364316);
                    if (imageView3 != null) {
                        i = 2131364317;
                        ImageView imageView4 = (ImageView) H5.b.a(view, 2131364317);
                        if (imageView4 != null) {
                            return new X8((ConstraintLayout) view, guidelineA, imageView, imageView2, imageView3, imageView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static X8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560302, viewGroup, false);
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
