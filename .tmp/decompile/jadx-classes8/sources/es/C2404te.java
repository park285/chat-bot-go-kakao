package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;

/* JADX INFO: renamed from: es.te, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditorBackgroundImageListItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2404te implements H5.a {
    public final FrameLayout a;
    public final ProgressBar b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;

    public C2404te(FrameLayout frameLayout, ProgressBar progressBar, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
        this.a = frameLayout;
        this.b = progressBar;
        this.c = imageView;
        this.d = imageView2;
        this.e = imageView3;
        this.f = imageView4;
    }

    public static C2404te a(View view) {
        int i = 2131365115;
        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365115);
        if (progressBar != null) {
            i = 2131365450;
            ImageView imageView = (ImageView) H5.b.a(view, 2131365450);
            if (imageView != null) {
                i = 2131365795;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131365795);
                if (imageView2 != null) {
                    i = 2131367136;
                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131367136);
                    if (imageView3 != null) {
                        i = 2131367701;
                        ImageView imageView4 = (ImageView) H5.b.a(view, 2131367701);
                        if (imageView4 != null) {
                            return new C2404te((FrameLayout) view, progressBar, imageView, imageView2, imageView3, imageView4);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2404te c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560857, viewGroup, false);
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
