package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: compiled from: HologramViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H6 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final ImageView e;

    public H6(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = imageView4;
    }

    public static H6 a(View view) {
        int i = 2131364144;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364144);
        if (imageView != null) {
            i = 2131364145;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364145);
            if (imageView2 != null) {
                i = 2131364146;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131364146);
                if (imageView3 != null) {
                    i = 2131364147;
                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131364147);
                    if (imageView4 != null) {
                        return new H6((FrameLayout) view, imageView, imageView2, imageView3, imageView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static H6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559927, viewGroup, false);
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
