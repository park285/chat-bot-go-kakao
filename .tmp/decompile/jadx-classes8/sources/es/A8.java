package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;

/* JADX INFO: compiled from: LayoutCommerceGiftLottieResultBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class A8 implements H5.a {
    public final ConstraintLayout a;
    public final LottieAnimationView b;

    public A8(ConstraintLayout constraintLayout, LottieAnimationView lottieAnimationView) {
        this.a = constraintLayout;
        this.b = lottieAnimationView;
    }

    public static A8 a(View view) {
        LottieAnimationView lottieAnimationViewA = H5.b.a(view, 2131365149);
        if (lottieAnimationViewA != null) {
            return new A8((ConstraintLayout) view, lottieAnimationViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131365149)));
    }

    public static A8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static A8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560239, viewGroup, false);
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
