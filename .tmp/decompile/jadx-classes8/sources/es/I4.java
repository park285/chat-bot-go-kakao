package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.imagekiller.RecyclingImageView;

/* JADX INFO: compiled from: FragmentPostWebpViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I4 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final RecyclingImageView c;

    public I4(FrameLayout frameLayout, ImageView imageView, RecyclingImageView recyclingImageView) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = recyclingImageView;
    }

    public static I4 a(View view) {
        int i = 2131364230;
        ImageView imageView = (ImageView) H5.b.a(view, 2131364230);
        if (imageView != null) {
            i = 2131367136;
            RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131367136);
            if (recyclingImageViewA != null) {
                return new I4((FrameLayout) view, imageView, recyclingImageViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static I4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559505, viewGroup, false);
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
