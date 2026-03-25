package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: renamed from: es.le, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileEditEmojiItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2261le implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;

    public C2261le(FrameLayout frameLayout, ImageView imageView, ImageView imageView2) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = imageView2;
    }

    public static C2261le a(View view) {
        int i = 2131363416;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363416);
        if (imageView != null) {
            i = 2131365795;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131365795);
            if (imageView2 != null) {
                return new C2261le((FrameLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2261le c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560848, viewGroup, false);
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
