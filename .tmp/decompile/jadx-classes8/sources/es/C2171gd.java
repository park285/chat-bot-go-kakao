package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.plusfriend.view.ProfileTextView;
import com.kakao.talk.widget.ProfileView;
import com.kakao.talk.widget.SafeViewPager;

/* JADX INFO: renamed from: es.gd, reason: case insensitive filesystem */
/* JADX INFO: compiled from: PlusHomeProfileBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2171gd implements H5.a {
    public final LinearLayout a;
    public final ImageView b;
    public final ImageView c;
    public final ImageView d;
    public final TextView e;
    public final ConstraintLayout f;
    public final ProfileTextView g;
    public final LinearLayout h;
    public final ProfileView i;
    public final FrameLayout j;
    public final FrameLayout k;
    public final SafeViewPager l;
    public final TextView m;
    public final TextView n;

    public C2171gd(LinearLayout linearLayout, ImageView imageView, ImageView imageView2, ImageView imageView3, TextView textView, ConstraintLayout constraintLayout, ProfileTextView profileTextView, LinearLayout linearLayout2, ProfileView profileView, FrameLayout frameLayout, FrameLayout frameLayout2, SafeViewPager safeViewPager, TextView textView2, TextView textView3) {
        this.a = linearLayout;
        this.b = imageView;
        this.c = imageView2;
        this.d = imageView3;
        this.e = textView;
        this.f = constraintLayout;
        this.g = profileTextView;
        this.h = linearLayout2;
        this.i = profileView;
        this.j = frameLayout;
        this.k = frameLayout2;
        this.l = safeViewPager;
        this.m = textView2;
        this.n = textView3;
    }

    public static C2171gd a(View view) {
        int i = 2131362384;
        ImageView imageView = (ImageView) H5.b.a(view, 2131362384);
        if (imageView != null) {
            i = 2131362423;
            ImageView imageView2 = (ImageView) H5.b.a(view, 2131362423);
            if (imageView2 != null) {
                i = 2131362565;
                ImageView imageView3 = (ImageView) H5.b.a(view, 2131362565);
                if (imageView3 != null) {
                    i = 2131363973;
                    TextView textView = (TextView) H5.b.a(view, 2131363973);
                    if (textView != null) {
                        i = 2131364807;
                        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364807);
                        if (constraintLayoutA != null) {
                            i = 2131365411;
                            ProfileTextView profileTextViewA = H5.b.a(view, 2131365411);
                            if (profileTextViewA != null) {
                                LinearLayout linearLayout = (LinearLayout) view;
                                i = 2131365925;
                                ProfileView profileViewA = H5.b.a(view, 2131365925);
                                if (profileViewA != null) {
                                    i = 2131365931;
                                    FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131365931);
                                    if (frameLayout != null) {
                                        i = 2131365938;
                                        FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, 2131365938);
                                        if (frameLayout2 != null) {
                                            i = 2131365939;
                                            SafeViewPager safeViewPagerA = H5.b.a(view, 2131365939);
                                            if (safeViewPagerA != null) {
                                                i = 2131367308;
                                                TextView textView2 = (TextView) H5.b.a(view, 2131367308);
                                                if (textView2 != null) {
                                                    i = 2131367563;
                                                    TextView textView3 = (TextView) H5.b.a(view, 2131367563);
                                                    if (textView3 != null) {
                                                        return new C2171gd(linearLayout, imageView, imageView2, imageView3, textView, constraintLayoutA, profileTextViewA, linearLayout, profileViewA, frameLayout, frameLayout2, safeViewPagerA, textView2, textView3);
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

    public static C2171gd c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560761, viewGroup, false);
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
