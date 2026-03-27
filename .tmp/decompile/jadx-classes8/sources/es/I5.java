package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* JADX INFO: compiled from: FriendFeedLikeHeartAnimationLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I5 implements H5.a {
    public final FrameLayout a;
    public final ImageView b;
    public final ImageView c;

    public I5(FrameLayout frameLayout, ImageView imageView, ImageView imageView2) {
        this.a = frameLayout;
        this.b = imageView;
        this.c = imageView2;
    }

    public static I5 a(View view) {
        int i = 2131365018;
        ImageView imageView = (ImageView) H5.b.a(view, 2131365018);
        if (imageView != null) {
            i = 2131365020;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131365020);
            if (imageView2 != null) {
                return new I5((FrameLayout) view, imageView, imageView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
