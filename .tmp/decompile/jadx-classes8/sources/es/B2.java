package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;

/* JADX INFO: compiled from: CircleAnimatePrgressLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B2 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ProgressBar c;
    public final ProgressBar d;
    public final FrameLayout e;
    public final FrameLayout f;
    public final ImageView g;

    public B2(FrameLayout frameLayout, ImageView imageView, ProgressBar progressBar, ProgressBar progressBar2, FrameLayout frameLayout2, FrameLayout frameLayout3, ImageView imageView2) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = progressBar;
        this.d = progressBar2;
        this.e = frameLayout2;
        this.f = frameLayout3;
        this.g = imageView2;
    }

    public static B2 a(View view) {
        int i = 2131362570;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362570);
        if (imageView != null) {
            i = 2131362825;
            ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131362825);
            if (progressBar != null) {
                i = 2131362826;
                ProgressBar progressBar2 = (ProgressBar) H5.b.a(view, 2131362826);
                if (progressBar2 != null) {
                    FrameLayout frameLayout = (FrameLayout) view;
                    i = 2131362846;
                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131362846);
                    if (frameLayout2 != null) {
                        i = 2131363303;
                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131363303);
                        if (imageView2 != null) {
                            return new B2(frameLayout, imageView, progressBar, progressBar2, frameLayout, frameLayout2, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static B2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559203, viewGroup, false);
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
