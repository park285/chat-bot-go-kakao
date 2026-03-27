package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: CreateAccountInduceFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class N2 implements H5.a {
    public final ConstraintLayout a;
    public final ImageView b;
    public final TextView c;
    public final ConstraintLayout d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final View h;
    public final TextView i;
    public final TextView j;
    public final ImageView k;
    public final TextView l;

    public N2(ConstraintLayout constraintLayout, ImageView imageView, TextView textView, ConstraintLayout constraintLayout2, TextView textView2, TextView textView3, TextView textView4, View view, TextView textView5, TextView textView6, ImageView imageView2, TextView textView7) {
        this.a = constraintLayout;
        this.b = imageView;
        this.c = textView;
        this.d = constraintLayout2;
        this.e = textView2;
        this.f = textView3;
        this.g = textView4;
        this.h = view;
        this.i = textView5;
        this.j = textView6;
        this.k = imageView2;
        this.l = textView7;
    }

    public static N2 a(View view) {
        int i = 2131362381;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362381);
        if (imageView != null) {
            i = 2131362398;
            TextView textView = (TextView) H5.b.a(view, 2131362398);
            if (textView != null) {
                i = 2131362937;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362937);
                if (constraintLayoutA != null) {
                    i = 2131363178;
                    TextView textView2 = (TextView) H5.b.a(view, 2131363178);
                    if (textView2 != null) {
                        i = 2131363179;
                        TextView textView3 = (TextView) H5.b.a(view, 2131363179);
                        if (textView3 != null) {
                            i = 2131363180;
                            TextView textView4 = (TextView) H5.b.a(view, 2131363180);
                            if (textView4 != null) {
                                i = 2131363264;
                                View viewA = H5.b.a(view, 2131363264);
                                if (viewA != null) {
                                    i = 2131363293;
                                    TextView textView5 = (TextView) H5.b.a(view, 2131363293);
                                    if (textView5 != null) {
                                        i = 2131363294;
                                        TextView textView6 = (TextView) H5.b.a(view, 2131363294);
                                        if (textView6 != null) {
                                            i = 2131364074;
                                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131364074);
                                            if (imageView2 != null) {
                                                i = 2131367154;
                                                TextView textView7 = (TextView) H5.b.a(view, 2131367154);
                                                if (textView7 != null) {
                                                    return new N2((ConstraintLayout) view, imageView, textView, constraintLayoutA, textView2, textView3, textView4, viewA, textView5, textView6, imageView2, textView7);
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

    public static N2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static N2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559313, viewGroup, false);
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
