package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.card.MaterialCardView;

/* JADX INFO: compiled from: ItemSettingBannerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A7 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ImageView c;
    public final MaterialCardView d;
    public final LottieAnimationView e;

    public A7(ConstraintLayout constraintLayout, TextView textView, ImageView imageView, MaterialCardView materialCardView, LottieAnimationView lottieAnimationView) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = imageView;
        this.d = materialCardView;
        this.e = lottieAnimationView;
    }

    public static A7 a(View view) {
        int i = 2131363178;
        TextView textView = (TextView) H5.b.a(view, 2131363178);
        if (textView != null) {
            i = 2131364230;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364230);
            if (imageView != null) {
                i = 2131364262;
                MaterialCardView materialCardViewA = H5.b.a(view, 2131364262);
                if (materialCardViewA != null) {
                    i = 2131365147;
                    LottieAnimationView lottieAnimationViewA = H5.b.a(view, 2131365147);
                    if (lottieAnimationViewA != null) {
                        return new A7((ConstraintLayout) view, textView, imageView, materialCardViewA, lottieAnimationViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static A7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560027, viewGroup, false);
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
