package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: ProfileFeedMainImageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Je implements H5.a {
    public final FrameLayout a;
    public final RoundedImageView b;
    public final FrameLayout c;
    public final TextView d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;

    public Je(FrameLayout frameLayout, RoundedImageView roundedImageView, FrameLayout frameLayout2, TextView textView, ImageView imageView, ImageView imageView2, ImageView imageView3) {
        this.a = frameLayout;
        this.b = roundedImageView;
        this.c = frameLayout2;
        this.d = textView;
        this.e = imageView;
        this.f = imageView2;
        this.g = imageView3;
    }

    public static Je a(View view) {
        int i = 2131365950;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131365950);
        if (roundedImageViewA != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i = 2131365964;
            TextView textView = (TextView) H5.b.a(view, 2131365964);
            if (textView != null) {
                i = 2131365966;
                ImageView imageView = (ImageView) H5.b.a(view, 2131365966);
                if (imageView != null) {
                    i = 2131365967;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131365967);
                    if (imageView2 != null) {
                        i = 2131365969;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131365969);
                        if (imageView3 != null) {
                            return new Je(frameLayout, roundedImageViewA, frameLayout, textView, imageView, imageView2, imageView3);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
