package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: PlusFriendStoreIntroLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Pc implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final ImageView h;
    public final TextView i;
    public final TextView j;
    public final ImageView k;
    public final TextView l;
    public final TextView m;
    public final ImageView n;
    public final TextView o;
    public final TextView p;
    public final ImageView q;
    public final TextView r;
    public final TextView s;
    public final ScrollView t;
    public final View u;

    public Pc(ConstraintLayout constraintLayout, FrameLayout frameLayout, TextView textView, TextView textView2, TextView textView3, TextView textView4, TextView textView5, ImageView imageView, TextView textView6, TextView textView7, ImageView imageView2, TextView textView8, TextView textView9, ImageView imageView3, TextView textView10, TextView textView11, ImageView imageView4, TextView textView12, TextView textView13, ScrollView scrollView, View view) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
        this.f = textView4;
        this.g = textView5;
        this.h = imageView;
        this.i = textView6;
        this.j = textView7;
        this.k = imageView2;
        this.l = textView8;
        this.m = textView9;
        this.n = imageView3;
        this.o = textView10;
        this.p = textView11;
        this.q = imageView4;
        this.r = textView12;
        this.s = textView13;
        this.t = scrollView;
        this.u = view;
    }

    public static Pc a(View view) {
        int i = 2131363893;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363893);
        if (frameLayout != null) {
            i = 2131364067;
            TextView textView = (TextView) H5.b.a(view, 2131364067);
            if (textView != null) {
                i = 2131365057;
                TextView textView2 = (TextView) H5.b.a(view, 2131365057);
                if (textView2 != null) {
                    i = 2131365575;
                    TextView textView3 = (TextView) H5.b.a(view, 2131365575);
                    if (textView3 != null) {
                        i = 2131365576;
                        TextView textView4 = (TextView) H5.b.a(view, 2131365576);
                        if (textView4 != null) {
                            i = 2131366063;
                            TextView textView5 = (TextView) H5.b.a(view, 2131366063);
                            if (textView5 != null) {
                                i = 2131366757;
                                ImageView imageView = (ImageView) H5.b.a(view, 2131366757);
                                if (imageView != null) {
                                    i = 2131366758;
                                    TextView textView6 = (TextView) H5.b.a(view, 2131366758);
                                    if (textView6 != null) {
                                        i = 2131366759;
                                        TextView textView7 = (TextView) H5.b.a(view, 2131366759);
                                        if (textView7 != null) {
                                            i = 2131366760;
                                            ImageView imageView2 = (ImageView) H5.b.a(view, 2131366760);
                                            if (imageView2 != null) {
                                                i = 2131366761;
                                                TextView textView8 = (TextView) H5.b.a(view, 2131366761);
                                                if (textView8 != null) {
                                                    i = 2131366762;
                                                    TextView textView9 = (TextView) H5.b.a(view, 2131366762);
                                                    if (textView9 != null) {
                                                        i = 2131366763;
                                                        ImageView imageView3 = (ImageView) H5.b.a(view, 2131366763);
                                                        if (imageView3 != null) {
                                                            i = 2131366764;
                                                            TextView textView10 = (TextView) H5.b.a(view, 2131366764);
                                                            if (textView10 != null) {
                                                                i = 2131366765;
                                                                TextView textView11 = (TextView) H5.b.a(view, 2131366765);
                                                                if (textView11 != null) {
                                                                    i = 2131366766;
                                                                    ImageView imageView4 = (ImageView) H5.b.a(view, 2131366766);
                                                                    if (imageView4 != null) {
                                                                        i = 2131366767;
                                                                        TextView textView12 = (TextView) H5.b.a(view, 2131366767);
                                                                        if (textView12 != null) {
                                                                            i = 2131366768;
                                                                            TextView textView13 = (TextView) H5.b.a(view, 2131366768);
                                                                            if (textView13 != null) {
                                                                                i = 2131366769;
                                                                                ScrollView scrollView = (ScrollView) H5.b.a(view, 2131366769);
                                                                                if (scrollView != null) {
                                                                                    i = 2131367174;
                                                                                    View viewA = H5.b.a(view, 2131367174);
                                                                                    if (viewA != null) {
                                                                                        return new Pc((ConstraintLayout) view, frameLayout, textView, textView2, textView3, textView4, textView5, imageView, textView6, textView7, imageView2, textView8, textView9, imageView3, textView10, textView11, imageView4, textView12, textView13, scrollView, viewA);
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
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Pc c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Pc d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560745, viewGroup, false);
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
