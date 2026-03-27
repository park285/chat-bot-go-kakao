package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: renamed from: es.na, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MoreTabSectionKakaoPayBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2293na implements H5.a {
    public final ThemeFrameLayout a;
    public final TextView b;
    public final TextView c;
    public final ThemeFrameLayout d;
    public final ImageView e;
    public final ImageView f;
    public final ThemeFrameLayout g;
    public final ImageView h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final TextView k;
    public final LinearLayout l;
    public final ImageView m;
    public final TextView n;

    public C2293na(ThemeFrameLayout themeFrameLayout, TextView textView, TextView textView2, ThemeFrameLayout themeFrameLayout2, ImageView imageView, ImageView imageView2, ThemeFrameLayout themeFrameLayout3, ImageView imageView3, ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView3, LinearLayout linearLayout, ImageView imageView4, TextView textView4) {
        this.a = themeFrameLayout;
        this.b = textView;
        this.c = textView2;
        this.d = themeFrameLayout2;
        this.e = imageView;
        this.f = imageView2;
        this.g = themeFrameLayout3;
        this.h = imageView3;
        this.i = constraintLayout;
        this.j = constraintLayout2;
        this.k = textView3;
        this.l = linearLayout;
        this.m = imageView4;
        this.n = textView4;
    }

    public static C2293na a(View view) {
        int i = 2131362111;
        TextView textView = (TextView) H5.b.a(view, 2131362111);
        if (textView != null) {
            i = 2131362168;
            TextView textView2 = (TextView) H5.b.a(view, 2131362168);
            if (textView2 != null) {
                ThemeFrameLayout themeFrameLayout = (ThemeFrameLayout) view;
                i = 2131363265;
                ImageView imageView = (ImageView) H5.b.a(view, 2131363265);
                if (imageView != null) {
                    i = 2131363266;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131363266);
                    if (imageView2 != null) {
                        i = 2131365725;
                        ThemeFrameLayout themeFrameLayoutA = H5.b.a(view, 2131365725);
                        if (themeFrameLayoutA != null) {
                            i = 2131365735;
                            ImageView imageView3 = (ImageView) H5.b.a(view, 2131365735);
                            if (imageView3 != null) {
                                i = 2131365739;
                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365739);
                                if (constraintLayoutA != null) {
                                    i = 2131365751;
                                    ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131365751);
                                    if (constraintLayoutA2 != null) {
                                        i = 2131365754;
                                        TextView textView3 = (TextView) H5.b.a(view, 2131365754);
                                        if (textView3 != null) {
                                            i = 2131365755;
                                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365755);
                                            if (linearLayout != null) {
                                                i = 2131365756;
                                                ImageView imageView4 = (ImageView) H5.b.a(view, 2131365756);
                                                if (imageView4 != null) {
                                                    i = 2131366445;
                                                    TextView textView4 = (TextView) H5.b.a(view, 2131366445);
                                                    if (textView4 != null) {
                                                        return new C2293na(themeFrameLayout, textView, textView2, themeFrameLayout, imageView, imageView2, themeFrameLayoutA, imageView3, constraintLayoutA, constraintLayoutA2, textView3, linearLayout, imageView4, textView4);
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

    public static C2293na c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560458, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeFrameLayout getRoot() {
        return this.a;
    }
}
