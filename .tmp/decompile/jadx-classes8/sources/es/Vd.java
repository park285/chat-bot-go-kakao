package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: PostLikesLoadingItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Vd implements H5.a {
    public final FrameLayout a;

    public Vd(FrameLayout frameLayout) {
        this.a = frameLayout;
    }

    public static Vd a(View view) {
        if (view != null) {
            return new Vd((FrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static Vd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560813, viewGroup, false);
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
