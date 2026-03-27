package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PlusEmbeddedPostViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Lb implements H5.a {
    public final LinearLayout a;
    public final RoundedImageView b;
    public final FrameLayout c;
    public final RoundedImageView d;
    public final ImageView e;
    public final TextView f;
    public final RelativeLayout g;
    public final TextView h;
    public final TextView i;
    public final LinearLayout j;
    public final ImageView k;

    public Lb(LinearLayout linearLayout, RoundedImageView roundedImageView, FrameLayout frameLayout, RoundedImageView roundedImageView2, ImageView imageView, TextView textView, RelativeLayout relativeLayout, TextView textView2, TextView textView3, LinearLayout linearLayout2, ImageView imageView2) {
        this.a = linearLayout;
        this.b = roundedImageView;
        this.c = frameLayout;
        this.d = roundedImageView2;
        this.e = imageView;
        this.f = textView;
        this.g = relativeLayout;
        this.h = textView2;
        this.i = textView3;
        this.j = linearLayout2;
        this.k = imageView2;
    }

    public static Lb a(View view) {
        int i = 2131364230;
        RoundedImageView roundedImageViewA = H5.b.a(view, 2131364230);
        if (roundedImageViewA != null) {
            i = 2131364278;
            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364278);
            if (frameLayout != null) {
                i = 2131364280;
                RoundedImageView roundedImageViewA2 = H5.b.a(view, 2131364280);
                if (roundedImageViewA2 != null) {
                    i = 2131365088;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131365088);
                    if (imageView != null) {
                        i = 2131366810;
                        TextView textView = (TextView) H5.b.a(view, 2131366810);
                        if (textView != null) {
                            i = 2131367049;
                            RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131367049);
                            if (relativeLayout != null) {
                                i = 2131367144;
                                TextView textView2 = (TextView) H5.b.a(view, 2131367144);
                                if (textView2 != null) {
                                    i = 2131367154;
                                    TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                                    if (textView3 != null) {
                                        i = 2131367164;
                                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131367164);
                                        if (linearLayout != null) {
                                            i = 2131367702;
                                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131367702);
                                            if (imageView2 != null) {
                                                return new Lb((LinearLayout) view, roundedImageViewA, frameLayout, roundedImageViewA2, imageView, textView, relativeLayout, textView2, textView3, linearLayout, imageView2);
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

    public static Lb c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560653, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
