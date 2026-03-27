package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.plusfriend.view.PlusHomeToolbar;
import com.kakao.talk.plusfriend.view.PlusHomeWebLayout;

/* JADX INFO: compiled from: PlusFriendHomeWebBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Dc implements H5.a {
    public final LinearLayout a;
    public final AppBarLayout b;
    public final ImageView c;
    public final LinearLayout d;
    public final LinearLayout e;
    public final ProgressBar f;
    public final TdEmptyView g;
    public final PlusHomeToolbar h;
    public final TextView i;
    public final TextView j;
    public final TextView k;
    public final LinearLayout l;
    public final TextView m;
    public final PlusHomeWebLayout n;
    public final FrameLayout o;

    public Dc(LinearLayout linearLayout, AppBarLayout appBarLayout, ImageView imageView, LinearLayout linearLayout2, LinearLayout linearLayout3, ProgressBar progressBar, TdEmptyView tdEmptyView, PlusHomeToolbar plusHomeToolbar, TextView textView, TextView textView2, TextView textView3, LinearLayout linearLayout4, TextView textView4, PlusHomeWebLayout plusHomeWebLayout, FrameLayout frameLayout) {
        this.a = linearLayout;
        this.b = appBarLayout;
        this.c = imageView;
        this.d = linearLayout2;
        this.e = linearLayout3;
        this.f = progressBar;
        this.g = tdEmptyView;
        this.h = plusHomeToolbar;
        this.i = textView;
        this.j = textView2;
        this.k = textView3;
        this.l = linearLayout4;
        this.m = textView4;
        this.n = plusHomeWebLayout;
        this.o = frameLayout;
    }

    public static Dc a(View view) {
        int i = 2131362082;
        AppBarLayout appBarLayoutA = H5.b.a(view, 2131362082);
        if (appBarLayoutA != null) {
            i = 2131364181;
            ImageView imageView = (ImageView) H5.b.a(view, 2131364181);
            if (imageView != null) {
                i = 2131365091;
                LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131365091);
                if (linearLayout != null) {
                    i = 2131365100;
                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131365100);
                    if (linearLayout2 != null) {
                        i = 2131365115;
                        ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365115);
                        if (progressBar != null) {
                            i = 2131366168;
                            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131366168);
                            if (tdEmptyView != null) {
                                i = 2131367184;
                                PlusHomeToolbar plusHomeToolbarA = H5.b.a(view, 2131367184);
                                if (plusHomeToolbarA != null) {
                                    i = 2131367323;
                                    TextView textView = (TextView) H5.b.a(view, 2131367323);
                                    if (textView != null) {
                                        i = 2131367325;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131367325);
                                        if (textView2 != null) {
                                            i = 2131367440;
                                            TextView textView3 = (TextView) H5.b.a(view, 2131367440);
                                            if (textView3 != null) {
                                                i = 2131367791;
                                                LinearLayout linearLayout3 = (LinearLayout) H5.b.a(view, 2131367791);
                                                if (linearLayout3 != null) {
                                                    i = 2131367792;
                                                    TextView textView4 = (TextView) H5.b.a(view, 2131367792);
                                                    if (textView4 != null) {
                                                        i = 2131367804;
                                                        PlusHomeWebLayout plusHomeWebLayoutA = H5.b.a(view, 2131367804);
                                                        if (plusHomeWebLayoutA != null) {
                                                            i = 2131367819;
                                                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131367819);
                                                            if (frameLayout != null) {
                                                                return new Dc((LinearLayout) view, appBarLayoutA, imageView, linearLayout, linearLayout2, progressBar, tdEmptyView, plusHomeToolbarA, textView, textView2, textView3, linearLayout3, textView4, plusHomeWebLayoutA, frameLayout);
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

    public static Dc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560715, viewGroup, false);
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
