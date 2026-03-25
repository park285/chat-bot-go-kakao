package es;

import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.kakao.talk.plusfriend.view.AspectRatioFrameLayout;
import com.kakao.talk.plusfriend.view.ContentsView;
import com.kakao.talk.widget.RoundedImageView;

/* JADX INFO: compiled from: PlusFriendVerticalCardFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Wc implements H5.a {
    public final FrameLayout a;
    public final Button b;
    public final LinearLayout c;
    public final FrameLayout d;
    public final View e;
    public final RoundedImageView f;
    public final ContentsView g;
    public final AspectRatioFrameLayout h;
    public final AspectRatioFrameLayout i;
    public final NestedScrollView j;
    public final AspectRatioFrameLayout k;
    public final AspectRatioFrameLayout l;
    public final NestedScrollView m;
    public final NestedScrollView n;
    public final ImageView o;
    public final TextView p;

    public Wc(FrameLayout frameLayout, Button button, LinearLayout linearLayout, FrameLayout frameLayout2, View view, RoundedImageView roundedImageView, ContentsView contentsView, AspectRatioFrameLayout aspectRatioFrameLayout, AspectRatioFrameLayout aspectRatioFrameLayout2, NestedScrollView nestedScrollView, AspectRatioFrameLayout aspectRatioFrameLayout3, AspectRatioFrameLayout aspectRatioFrameLayout4, NestedScrollView nestedScrollView2, NestedScrollView nestedScrollView3, ImageView imageView, TextView textView) {
        this.a = frameLayout;
        this.b = button;
        this.c = linearLayout;
        this.d = frameLayout2;
        this.e = view;
        this.f = roundedImageView;
        this.g = contentsView;
        this.h = aspectRatioFrameLayout;
        this.i = aspectRatioFrameLayout2;
        this.j = nestedScrollView;
        this.k = aspectRatioFrameLayout3;
        this.l = aspectRatioFrameLayout4;
        this.m = nestedScrollView2;
        this.n = nestedScrollView3;
        this.o = imageView;
        this.p = textView;
    }

    public static Wc a(View view) {
        int i = 2131362514;
        Button button = (Button) H5.b.a(view, 2131362514);
        if (button != null) {
            i = 2131362583;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362583);
            if (linearLayout != null) {
                i = 2131362584;
                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362584);
                if (frameLayout != null) {
                    i = 2131362585;
                    View viewA = H5.b.a(view, 2131362585);
                    if (viewA != null) {
                        i = 2131362586;
                        RoundedImageView roundedImageViewA = H5.b.a(view, 2131362586);
                        if (roundedImageViewA != null) {
                            i = 2131363008;
                            ContentsView contentsViewA = H5.b.a(view, 2131363008);
                            if (contentsViewA != null) {
                                i = 2131363458;
                                AspectRatioFrameLayout aspectRatioFrameLayoutA = H5.b.a(view, 2131363458);
                                if (aspectRatioFrameLayoutA != null) {
                                    i = 2131363459;
                                    AspectRatioFrameLayout aspectRatioFrameLayoutA2 = H5.b.a(view, 2131363459);
                                    if (aspectRatioFrameLayoutA2 != null) {
                                        i = 2131363465;
                                        NestedScrollView nestedScrollViewA = H5.b.a(view, 2131363465);
                                        if (nestedScrollViewA != null) {
                                            i = 2131364276;
                                            AspectRatioFrameLayout aspectRatioFrameLayoutA3 = H5.b.a(view, 2131364276);
                                            if (aspectRatioFrameLayoutA3 != null) {
                                                i = 2131364278;
                                                AspectRatioFrameLayout aspectRatioFrameLayoutA4 = H5.b.a(view, 2131364278);
                                                if (aspectRatioFrameLayoutA4 != null) {
                                                    i = 2131364287;
                                                    NestedScrollView nestedScrollViewA2 = H5.b.a(view, 2131364287);
                                                    if (nestedScrollViewA2 != null) {
                                                        i = 2131366332;
                                                        NestedScrollView nestedScrollViewA3 = H5.b.a(view, 2131366332);
                                                        if (nestedScrollViewA3 != null) {
                                                            i = 2131366340;
                                                            ImageView imageView = (ImageView) H5.b.a(view, 2131366340);
                                                            if (imageView != null) {
                                                                i = 2131367154;
                                                                TextView textView = (TextView) H5.b.a(view, 2131367154);
                                                                if (textView != null) {
                                                                    return new Wc((FrameLayout) view, button, linearLayout, frameLayout, viewA, roundedImageViewA, contentsViewA, aspectRatioFrameLayoutA, aspectRatioFrameLayoutA2, nestedScrollViewA, aspectRatioFrameLayoutA3, aspectRatioFrameLayoutA4, nestedScrollViewA2, nestedScrollViewA3, imageView, textView);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
