package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import com.kakao.talk.map.common.layout.LocationBubbleLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.WrapWidthTextView;

/* JADX INFO: compiled from: LocationBubbleTwoLineBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class B9 implements H5.a {
    public final LocationBubbleLayout a;
    public final ImageView b;
    public final LinearLayout c;
    public final ThemeTextView d;
    public final ProgressBar e;
    public final WrapWidthTextView f;

    public B9(LocationBubbleLayout locationBubbleLayout, ImageView imageView, LinearLayout linearLayout, ThemeTextView themeTextView, ProgressBar progressBar, WrapWidthTextView wrapWidthTextView) {
        this.a = locationBubbleLayout;
        this.b = imageView;
        this.c = linearLayout;
        this.d = themeTextView;
        this.e = progressBar;
        this.f = wrapWidthTextView;
    }

    public static B9 a(View view) {
        int i = 2131362095;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362095);
        if (imageView != null) {
            i = 2131362339;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362339);
            if (linearLayout != null) {
                i = 2131365120;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131365120);
                if (themeTextViewA != null) {
                    i = 2131365121;
                    ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365121);
                    if (progressBar != null) {
                        i = 2131365124;
                        WrapWidthTextView wrapWidthTextViewA = H5.b.a(view, 2131365124);
                        if (wrapWidthTextViewA != null) {
                            return new B9((LocationBubbleLayout) view, imageView, linearLayout, themeTextViewA, progressBar, wrapWidthTextViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LocationBubbleLayout getRoot() {
        return this.a;
    }
}
