package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.uc, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusFriendFullViewPlayerSettingsViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2420uc implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final View c;
    public final ImageView d;
    public final ImageView e;
    public final ImageView f;
    public final ImageView g;
    public final ImageView h;
    public final ConstraintLayout i;
    public final ConstraintLayout j;
    public final ConstraintLayout k;
    public final TextView l;
    public final TextView m;
    public final TextView n;

    public C2420uc(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, ImageView imageView, ImageView imageView2, ImageView imageView3, ImageView imageView4, ImageView imageView5, ConstraintLayout constraintLayout3, ConstraintLayout constraintLayout4, ConstraintLayout constraintLayout5, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = view;
        this.d = imageView;
        this.e = imageView2;
        this.f = imageView3;
        this.g = imageView4;
        this.h = imageView5;
        this.i = constraintLayout3;
        this.j = constraintLayout4;
        this.k = constraintLayout5;
        this.l = textView;
        this.m = textView2;
        this.n = textView3;
    }

    public static C2420uc a(View view) {
        int i = 2131362947;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362947);
        if (constraintLayoutA != null) {
            i = 2131363264;
            View viewA = H5.b.a(view, 2131363264);
            if (viewA != null) {
                i = 2131364175;
                ImageView imageView = (ImageView) H5.b.a(view, 2131364175);
                if (imageView != null) {
                    i = 2131364176;
                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131364176);
                    if (imageView2 != null) {
                        i = 2131364177;
                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131364177);
                        if (imageView3 != null) {
                            i = 2131364178;
                            ImageView imageView4 = (ImageView) H5.b.a(view, 2131364178);
                            if (imageView4 != null) {
                                i = 2131364179;
                                ImageView imageView5 = (ImageView) H5.b.a(view, 2131364179);
                                if (imageView5 != null) {
                                    i = 2131364810;
                                    ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364810);
                                    if (constraintLayoutA2 != null) {
                                        i = 2131364815;
                                        ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131364815);
                                        if (constraintLayoutA3 != null) {
                                            i = 2131364833;
                                            ConstraintLayout constraintLayoutA4 = H5.b.a(view, 2131364833);
                                            if (constraintLayoutA4 != null) {
                                                i = 2131367320;
                                                TextView textView = (TextView) H5.b.a(view, 2131367320);
                                                if (textView != null) {
                                                    i = 2131367332;
                                                    TextView textView2 = (TextView) H5.b.a(view, 2131367332);
                                                    if (textView2 != null) {
                                                        i = 2131367454;
                                                        TextView textView3 = (TextView) H5.b.a(view, 2131367454);
                                                        if (textView3 != null) {
                                                            return new C2420uc((ConstraintLayout) view, constraintLayoutA, viewA, imageView, imageView2, imageView3, imageView4, imageView5, constraintLayoutA2, constraintLayoutA3, constraintLayoutA4, textView, textView2, textView3);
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

    public static C2420uc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560705, viewGroup, false);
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
