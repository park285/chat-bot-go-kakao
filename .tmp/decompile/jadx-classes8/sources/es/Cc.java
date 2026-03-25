package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.kakao.talk.widget.ProfileView;

/* JADX INFO: compiled from: PlusFriendHomeToolbarBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Cc implements H5.a {
    public final LinearLayout a;
    public final RelativeLayout b;
    public final AppCompatImageView c;
    public final AppCompatImageView d;
    public final ImageView e;
    public final AppCompatImageView f;
    public final AppCompatImageView g;
    public final CheckBox h;
    public final TextView i;
    public final TextView j;
    public final FrameLayout k;
    public final AppCompatImageView l;
    public final TextView m;
    public final ProfileView n;
    public final ProfileView o;
    public final ImageView p;
    public final FrameLayout q;
    public final AppCompatImageView r;
    public final AppCompatImageView s;
    public final LinearLayout t;
    public final View u;
    public final LinearLayout v;

    public Cc(LinearLayout linearLayout, RelativeLayout relativeLayout, AppCompatImageView appCompatImageView, AppCompatImageView appCompatImageView2, ImageView imageView, AppCompatImageView appCompatImageView3, AppCompatImageView appCompatImageView4, CheckBox checkBox, TextView textView, TextView textView2, FrameLayout frameLayout, AppCompatImageView appCompatImageView5, TextView textView3, ProfileView profileView, ProfileView profileView2, ImageView imageView2, FrameLayout frameLayout2, AppCompatImageView appCompatImageView6, AppCompatImageView appCompatImageView7, LinearLayout linearLayout2, View view, LinearLayout linearLayout3) {
        this.a = linearLayout;
        this.b = relativeLayout;
        this.c = appCompatImageView;
        this.d = appCompatImageView2;
        this.e = imageView;
        this.f = appCompatImageView3;
        this.g = appCompatImageView4;
        this.h = checkBox;
        this.i = textView;
        this.j = textView2;
        this.k = frameLayout;
        this.l = appCompatImageView5;
        this.m = textView3;
        this.n = profileView;
        this.o = profileView2;
        this.p = imageView2;
        this.q = frameLayout2;
        this.r = appCompatImageView6;
        this.s = appCompatImageView7;
        this.t = linearLayout2;
        this.u = view;
        this.v = linearLayout3;
    }

    public static Cc a(View view) {
        int i = 2131361893;
        RelativeLayout relativeLayout = (RelativeLayout) H5.b.a(view, 2131361893);
        if (relativeLayout != null) {
            i = 2131361975;
            AppCompatImageView appCompatImageViewA = H5.b.a(view, 2131361975);
            if (appCompatImageViewA != null) {
                i = 2131362140;
                AppCompatImageView appCompatImageViewA2 = H5.b.a(view, 2131362140);
                if (appCompatImageViewA2 != null) {
                    i = 2131362164;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131362164);
                    if (imageView != null) {
                        i = 2131362852;
                        AppCompatImageView appCompatImageViewA3 = H5.b.a(view, 2131362852);
                        if (appCompatImageViewA3 != null) {
                            i = 2131363107;
                            AppCompatImageView appCompatImageViewA4 = H5.b.a(view, 2131363107);
                            if (appCompatImageViewA4 != null) {
                                i = 2131363619;
                                CheckBox checkBox = (CheckBox) H5.b.a(view, 2131363619);
                                if (checkBox != null) {
                                    i = 2131363973;
                                    TextView textView = (TextView) H5.b.a(view, 2131363973);
                                    if (textView != null) {
                                        i = 2131364164;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131364164);
                                        if (textView2 != null) {
                                            i = 2131364165;
                                            FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131364165);
                                            if (frameLayout != null) {
                                                i = 2131365338;
                                                AppCompatImageView appCompatImageViewA5 = H5.b.a(view, 2131365338);
                                                if (appCompatImageViewA5 != null) {
                                                    i = 2131365411;
                                                    TextView textView3 = (TextView) H5.b.a(view, 2131365411);
                                                    if (textView3 != null) {
                                                        i = 2131365925;
                                                        ProfileView profileViewA = H5.b.a(view, 2131365925);
                                                        if (profileViewA != null) {
                                                            i = 2131366007;
                                                            ProfileView profileViewA2 = H5.b.a(view, 2131366007);
                                                            if (profileViewA2 != null) {
                                                                i = 2131366158;
                                                                ImageView imageView2 = (ImageView) H5.b.a(view, 2131366158);
                                                                if (imageView2 != null) {
                                                                    i = 2131366245;
                                                                    FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131366245);
                                                                    if (frameLayout2 != null) {
                                                                        i = 2131366575;
                                                                        AppCompatImageView appCompatImageViewA6 = H5.b.a(view, 2131366575);
                                                                        if (appCompatImageViewA6 != null) {
                                                                            i = 2131366618;
                                                                            AppCompatImageView appCompatImageViewA7 = H5.b.a(view, 2131366618);
                                                                            if (appCompatImageViewA7 != null) {
                                                                                LinearLayout linearLayout = (LinearLayout) view;
                                                                                i = 2131367171;
                                                                                View viewA = H5.b.a(view, 2131367171);
                                                                                if (viewA != null) {
                                                                                    i = 2131367805;
                                                                                    LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131367805);
                                                                                    if (linearLayout2 != null) {
                                                                                        return new Cc(linearLayout, relativeLayout, appCompatImageViewA, appCompatImageViewA2, imageView, appCompatImageViewA3, appCompatImageViewA4, checkBox, textView, textView2, frameLayout, appCompatImageViewA5, textView3, profileViewA, profileViewA2, imageView2, frameLayout2, appCompatImageViewA6, appCompatImageViewA7, linearLayout, viewA, linearLayout2);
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

    public static Cc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560714, viewGroup, false);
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
