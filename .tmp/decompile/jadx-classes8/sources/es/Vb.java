package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import com.kakao.talk.plusfriend.view.AspectRatioFrameLayout;
import com.kakao.talk.plusfriend.view.ContentsView;
import com.kakao.talk.widget.RoundedImageView;
import com.kakao.talk.widget.SquareFrameLayout;

/* JADX INFO: compiled from: PlusFriendCardFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Vb implements H5.a {
    public final FrameLayout a;
    public final TextView b;
    public final LinearLayout c;
    public final FrameLayout d;
    public final RoundedImageView e;
    public final ContentsView f;
    public final AspectRatioFrameLayout g;
    public final ImageView h;
    public final FrameLayout i;
    public final ImageView j;
    public final SquareFrameLayout k;
    public final ProgressBar l;
    public final ScrollView m;
    public final TextView n;

    public Vb(FrameLayout frameLayout, TextView textView, LinearLayout linearLayout, FrameLayout frameLayout2, RoundedImageView roundedImageView, ContentsView contentsView, AspectRatioFrameLayout aspectRatioFrameLayout, ImageView imageView, FrameLayout frameLayout3, ImageView imageView2, SquareFrameLayout squareFrameLayout, ProgressBar progressBar, ScrollView scrollView, TextView textView2) {
        this.a = frameLayout;
        this.b = textView;
        this.c = linearLayout;
        this.d = frameLayout2;
        this.e = roundedImageView;
        this.f = contentsView;
        this.g = aspectRatioFrameLayout;
        this.h = imageView;
        this.i = frameLayout3;
        this.j = imageView2;
        this.k = squareFrameLayout;
        this.l = progressBar;
        this.m = scrollView;
        this.n = textView2;
    }

    public static Vb a(View view) {
        int i = 2131362514;
        TextView textView = (TextView) H5.b.a(view, 2131362514);
        if (textView != null) {
            i = 2131362583;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362583);
            if (linearLayout != null) {
                i = 2131362584;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362584);
                if (frameLayout != null) {
                    i = 2131362586;
                    RoundedImageView roundedImageViewA = H5.b.a(view, 2131362586);
                    if (roundedImageViewA != null) {
                        i = 2131363008;
                        ContentsView contentsViewA = H5.b.a(view, 2131363008);
                        if (contentsViewA != null) {
                            i = 2131363459;
                            AspectRatioFrameLayout aspectRatioFrameLayoutA = H5.b.a(view, 2131363459);
                            if (aspectRatioFrameLayoutA != null) {
                                i = 2131364026;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131364026);
                                if (imageView != null) {
                                    i = 2131364028;
                                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131364028);
                                    if (frameLayout2 != null) {
                                        i = 2131364029;
                                        ImageView imageView2 = (ImageView) H5.b.a(view, 2131364029);
                                        if (imageView2 != null) {
                                            i = 2131364278;
                                            SquareFrameLayout squareFrameLayoutA = H5.b.a(view, 2131364278);
                                            if (squareFrameLayoutA != null) {
                                                i = 2131365115;
                                                ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365115);
                                                if (progressBar != null) {
                                                    i = 2131366332;
                                                    ScrollView scrollView = (ScrollView) H5.b.a(view, 2131366332);
                                                    if (scrollView != null) {
                                                        i = 2131367154;
                                                        TextView textView2 = (TextView) H5.b.a(view, 2131367154);
                                                        if (textView2 != null) {
                                                            return new Vb((FrameLayout) view, textView, linearLayout, frameLayout, roundedImageViewA, contentsViewA, aspectRatioFrameLayoutA, imageView, frameLayout2, imageView2, squareFrameLayoutA, progressBar, scrollView, textView2);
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
