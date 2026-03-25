package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.kakao.talk.theme.widget.ThemeImageView;

/* JADX INFO: compiled from: SplashBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Tf implements H5.a {
    public final FrameLayout a;
    public final ThemeImageView b;
    public final ImageView c;
    public final LottieAnimationView d;
    public final ThemeImageView e;

    public Tf(FrameLayout frameLayout, ThemeImageView themeImageView, ImageView imageView, LottieAnimationView lottieAnimationView, ThemeImageView themeImageView2) {
        this.a = frameLayout;
        this.b = themeImageView;
        this.c = imageView;
        this.d = lottieAnimationView;
        this.e = themeImageView2;
    }

    public static Tf a(View view) {
        int i = 2131362200;
        ThemeImageView themeImageViewA = H5.b.a(view, 2131362200);
        if (themeImageViewA != null) {
            i = 2131364462;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364462);
            if (imageView != null) {
                i = 2131364463;
                LottieAnimationView lottieAnimationViewA = H5.b.a(view, 2131364463);
                if (lottieAnimationViewA != null) {
                    i = 2131366684;
                    ThemeImageView themeImageViewA2 = H5.b.a(view, 2131366684);
                    if (themeImageViewA2 != null) {
                        return new Tf((FrameLayout) view, themeImageViewA, imageView, lottieAnimationViewA, themeImageViewA2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Tf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Tf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561558, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
