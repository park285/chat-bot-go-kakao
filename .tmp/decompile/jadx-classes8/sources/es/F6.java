package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: GoogleMapFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F6 implements H5.a {
    public final FrameLayout a;
    public final B9 b;
    public final LinearLayout c;
    public final ImageView d;
    public final FrameLayout e;

    public F6(FrameLayout frameLayout, B9 b9, LinearLayout linearLayout, ImageView imageView, FrameLayout frameLayout2) {
        this.a = frameLayout;
        this.b = b9;
        this.c = linearLayout;
        this.d = imageView;
        this.e = frameLayout2;
    }

    public static F6 a(View view) {
        int i = 2131365123;
        View viewA = H5.b.a(view, 2131365123);
        if (viewA != null) {
            B9 b9A = B9.a(viewA);
            i = 2131365125;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365125);
            if (linearLayout != null) {
                i = 2131365131;
                ImageView imageView = (ImageView) H5.b.a(view, 2131365131);
                if (imageView != null) {
                    i = 2131365188;
                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365188);
                    if (frameLayout != null) {
                        return new F6((FrameLayout) view, b9A, linearLayout, imageView, frameLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static F6 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static F6 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559923, viewGroup, false);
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
