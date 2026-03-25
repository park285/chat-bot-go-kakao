package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import pl.droidsonroids.gif.GifImageView;

/* JADX INFO: renamed from: es.k3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EditedGifPreviewLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2232k3 implements H5.a {
    public final FrameLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final GifImageView d;
    public final ImageView e;
    public final TextView f;

    public C2232k3(FrameLayout frameLayout, FrameLayout frameLayout2, ImageView imageView, GifImageView gifImageView, ImageView imageView2, TextView textView) {
        this.a = frameLayout;
        this.b = frameLayout2;
        this.c = imageView;
        this.d = gifImageView;
        this.e = imageView2;
        this.f = textView;
    }

    public static C2232k3 a(View view) {
        FrameLayout frameLayout = (FrameLayout) view;
        int i = 2131363511;
        ImageView imageView = (ImageView) H5.b.a(view, 2131363511);
        if (imageView != null) {
            i = 2131364025;
            GifImageView gifImageViewA = H5.b.a(view, 2131364025);
            if (gifImageViewA != null) {
                i = 2131365909;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131365909);
                if (imageView2 != null) {
                    i = 2131367380;
                    TextView textView = (TextView) H5.b.a(view, 2131367380);
                    if (textView != null) {
                        return new C2232k3(frameLayout, frameLayout, imageView, gifImageViewA, imageView2, textView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2232k3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559391, viewGroup, false);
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
