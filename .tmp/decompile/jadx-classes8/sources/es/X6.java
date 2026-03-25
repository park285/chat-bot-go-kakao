package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: compiled from: ItemMultiPhotoThumbnailBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X6 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;
    public final View d;

    public X6(FrameLayout frameLayout, ImageView imageView, ImageView imageView2, View view) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = view;
    }

    public static X6 a(View view) {
        int i = 2131364530;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364530);
        if (imageView != null) {
            i = 2131364571;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364571);
            if (imageView2 != null) {
                i = 2131366423;
                View viewA = H5.b.a(view, 2131366423);
                if (viewA != null) {
                    return new X6((FrameLayout) view, imageView, imageView2, viewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static X6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static X6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559993, viewGroup, false);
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
