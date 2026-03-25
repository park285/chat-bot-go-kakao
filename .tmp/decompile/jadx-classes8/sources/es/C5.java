package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/* JADX INFO: compiled from: FriendFeedLayoutItemFooterBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C5 implements H5.a {
    public final LinearLayout a;
    public final FrameLayout b;
    public final ImageView c;
    public final LinearLayout d;
    public final TextView e;
    public final ImageView f;
    public final LinearLayout g;
    public final TextView h;
    public final ImageView i;
    public final FrameLayout j;
    public final ImageView k;

    public C5(LinearLayout linearLayout, FrameLayout frameLayout, ImageView imageView, LinearLayout linearLayout2, TextView textView, ImageView imageView2, LinearLayout linearLayout3, TextView textView2, ImageView imageView3, FrameLayout frameLayout2, ImageView imageView4) {
        this.a = linearLayout;
        this.b = frameLayout;
        this.c = imageView;
        this.d = linearLayout2;
        this.e = textView;
        this.f = imageView2;
        this.g = linearLayout3;
        this.h = textView2;
        this.i = imageView3;
        this.j = frameLayout2;
        this.k = imageView4;
    }

    public static C5 a(View view) {
        int i = 2131362269;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362269);
        if (frameLayout != null) {
            i = 2131362270;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362270);
            if (imageView != null) {
                i = 2131362898;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362898);
                if (linearLayout != null) {
                    i = 2131362899;
                    TextView textView = (TextView) H5.b.a(view, 2131362899);
                    if (textView != null) {
                        i = 2131362901;
                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131362901);
                        if (imageView2 != null) {
                            i = 2131365015;
                            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131365015);
                            if (linearLayout2 != null) {
                                i = 2131365016;
                                TextView textView2 = (TextView) H5.b.a(view, 2131365016);
                                if (textView2 != null) {
                                    i = 2131365019;
                                    ImageView imageView3 = (ImageView) H5.b.a(view, 2131365019);
                                    if (imageView3 != null) {
                                        i = 2131366519;
                                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366519);
                                        if (frameLayout2 != null) {
                                            i = 2131366520;
                                            ImageView imageView4 = (ImageView) H5.b.a(view, 2131366520);
                                            if (imageView4 != null) {
                                                return new C5((LinearLayout) view, frameLayout, imageView, linearLayout, textView, imageView2, linearLayout2, textView2, imageView3, frameLayout2, imageView4);
                                            }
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
