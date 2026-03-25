package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: compiled from: MediaEditMenuButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K9 implements H5.a {
    public final FrameLayout a;
    public final View b;
    public final ImageView c;
    public final ImageView d;

    public K9(FrameLayout frameLayout, View view, ImageView imageView, ImageView imageView2) {
        this.a = frameLayout;
        this.b = view;
        this.c = imageView;
        this.d = imageView2;
    }

    public static K9 a(View view) {
        int i = 2131362297;
        View viewA = H5.b.a(view, 2131362297);
        if (viewA != null) {
            i = 2131362989;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362989);
            if (imageView != null) {
                i = 2131363404;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131363404);
                if (imageView2 != null) {
                    return new K9((FrameLayout) view, viewA, imageView, imageView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static K9 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560423, viewGroup, false);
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
