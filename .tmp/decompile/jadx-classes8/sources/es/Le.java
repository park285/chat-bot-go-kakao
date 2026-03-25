package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.kakao.talk.imagekiller.RecyclingImageView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: ProfileFeedNormalBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Le implements H5.a {
    public final LinearLayout a;
    public final RecyclingImageView b;
    public final FrameLayout c;
    public final LinearLayout d;
    public final TextView e;
    public final ThemeTextView f;
    public final ImageView g;
    public final ImageView h;
    public final TextView i;
    public final ImageView j;

    public Le(LinearLayout linearLayout, RecyclingImageView recyclingImageView, FrameLayout frameLayout, LinearLayout linearLayout2, TextView textView, ThemeTextView themeTextView, ImageView imageView, ImageView imageView2, TextView textView2, ImageView imageView3) {
        this.a = linearLayout;
        this.b = recyclingImageView;
        this.c = frameLayout;
        this.d = linearLayout2;
        this.e = textView;
        this.f = themeTextView;
        this.g = imageView;
        this.h = imageView2;
        this.i = textView2;
        this.j = imageView3;
    }

    public static Le a(View view) {
        int i = 2131365950;
        RecyclingImageView recyclingImageViewA = H5.b.a(view, 2131365950);
        if (recyclingImageViewA != null) {
            i = 2131365953;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365953);
            if (frameLayout != null) {
                i = 2131365963;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365963);
                if (linearLayout != null) {
                    i = 2131365964;
                    TextView textView = (TextView) H5.b.a(view, 2131365964);
                    if (textView != null) {
                        i = 2131365965;
                        ThemeTextView themeTextViewA = H5.b.a(view, 2131365965);
                        if (themeTextViewA != null) {
                            i = 2131365966;
                            ImageView imageView = (ImageView) H5.b.a(view, 2131365966);
                            if (imageView != null) {
                                i = 2131365967;
                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131365967);
                                if (imageView2 != null) {
                                    i = 2131365968;
                                    TextView textView2 = (TextView) H5.b.a(view, 2131365968);
                                    if (textView2 != null) {
                                        i = 2131365969;
                                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131365969);
                                        if (imageView3 != null) {
                                            return new Le((LinearLayout) view, recyclingImageViewA, frameLayout, linearLayout, textView, themeTextViewA, imageView, imageView2, textView2, imageView3);
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
