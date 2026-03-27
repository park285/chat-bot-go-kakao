package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.kakao.talk.widget.RoundConstraintLayout;

/* JADX INFO: compiled from: PlusBannerTemplateItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ab implements H5.a {
    public final RoundConstraintLayout a;
    public final FrameLayout b;
    public final ImageView c;

    public Ab(RoundConstraintLayout roundConstraintLayout, FrameLayout frameLayout, ImageView imageView) {
        this.a = roundConstraintLayout;
        this.b = frameLayout;
        this.c = imageView;
    }

    public static Ab a(View view) {
        int i = 2131362143;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362143);
        if (frameLayout != null) {
            i = 2131364505;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364505);
            if (imageView != null) {
                return new Ab((RoundConstraintLayout) view, frameLayout, imageView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ab c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560642, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundConstraintLayout getRoot() {
        return this.a;
    }
}
