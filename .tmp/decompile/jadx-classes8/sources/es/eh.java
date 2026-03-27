package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: ViewLocationBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class eh implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final ConstraintLayout c;
    public final ImageButton d;
    public final ImageButton e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ImageView i;
    public final View j;
    public final View k;
    public final FrameLayout l;
    public final TextView m;
    public final TextView n;

    public eh(ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2, ImageButton imageButton, ImageButton imageButton2, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, View view, View view2, FrameLayout frameLayout, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = constraintLayout2;
        this.d = imageButton;
        this.e = imageButton2;
        this.f = imageView;
        this.g = imageView2;
        this.h = imageView3;
        this.i = imageView4;
        this.j = view;
        this.k = view2;
        this.l = frameLayout;
        this.m = textView2;
        this.n = textView3;
    }

    public static eh a(View view) {
        int i = 2131361991;
        TextView textView = (TextView) H5.b.a(view, 2131361991);
        if (textView != null) {
            i = 2131362295;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362295);
            if (constraintLayoutA != null) {
                i = 2131362447;
                ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362447);
                if (imageButton != null) {
                    i = 2131362494;
                    ImageButton imageButton2 = (ImageButton) H5.b.a(view, 2131362494);
                    if (imageButton2 != null) {
                        i = 2131362534;
                        ImageView imageView = (ImageView) H5.b.a(view, 2131362534);
                        if (imageView != null) {
                            i = 2131362535;
                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362535);
                            if (imageView2 != null) {
                                i = 2131362542;
                                ImageView imageView3 = (ImageView) H5.b.a(view, 2131362542);
                                if (imageView3 != null) {
                                    i = 2131362545;
                                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131362545);
                                    if (imageView4 != null) {
                                        i = 2131363264;
                                        View viewA = H5.b.a(view, 2131363264);
                                        if (viewA != null) {
                                            i = 2131364204;
                                            View viewA2 = H5.b.a(view, 2131364204);
                                            if (viewA2 != null) {
                                                i = 2131365189;
                                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365189);
                                                if (frameLayout != null) {
                                                    i = 2131367009;
                                                    TextView textView2 = (TextView) H5.b.a(view, 2131367009);
                                                    if (textView2 != null) {
                                                        i = 2131367154;
                                                        TextView textView3 = (TextView) H5.b.a(view, 2131367154);
                                                        if (textView3 != null) {
                                                            return new eh((ConstraintLayout) view, textView, constraintLayoutA, imageButton, imageButton2, imageView, imageView2, imageView3, imageView4, viewA, viewA2, frameLayout, textView2, textView3);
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

    public static eh c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static eh d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561659, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
