package es;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.airbnb.lottie.LottieAnimationView;
import com.kakao.talk.profile.ui.home.viewer.view.ProfileHomeMainMenuLayout;

/* JADX INFO: compiled from: ProfileHomeMainMenuBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ve implements H5.a {
    public final ProfileHomeMainMenuLayout a;
    public final ConstraintLayout b;
    public final View c;
    public final ImageView d;
    public final TextView e;
    public final Guideline f;
    public final View g;
    public final ConstraintLayout h;
    public final ImageView i;
    public final TextView j;
    public final ConstraintLayout k;
    public final ImageView l;
    public final LottieAnimationView m;
    public final TextView n;

    public Ve(ProfileHomeMainMenuLayout profileHomeMainMenuLayout, ConstraintLayout constraintLayout, View view, ImageView imageView, TextView textView, Guideline guideline, View view2, ConstraintLayout constraintLayout2, ImageView imageView2, TextView textView2, ConstraintLayout constraintLayout3, ImageView imageView3, LottieAnimationView lottieAnimationView, TextView textView3) {
        this.a = profileHomeMainMenuLayout;
        this.b = constraintLayout;
        this.c = view;
        this.d = imageView;
        this.e = textView;
        this.f = guideline;
        this.g = view2;
        this.h = constraintLayout2;
        this.i = imageView2;
        this.j = textView2;
        this.k = constraintLayout3;
        this.l = imageView3;
        this.m = lottieAnimationView;
        this.n = textView3;
    }

    public static Ve a(View view) {
        int i = 2131362228;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362228);
        if (constraintLayoutA != null) {
            i = 2131362229;
            View viewA = H5.b.a(view, 2131362229);
            if (viewA != null) {
                i = 2131362232;
                ImageView imageView = (ImageView) H5.b.a(view, 2131362232);
                if (imageView != null) {
                    i = 2131362234;
                    TextView textView = (TextView) H5.b.a(view, 2131362234);
                    if (textView != null) {
                        i = 2131364098;
                        Guideline guidelineA = H5.b.a(view, 2131364098);
                        if (guidelineA != null) {
                            i = 2131365163;
                            View viewA2 = H5.b.a(view, 2131365163);
                            if (viewA2 != null) {
                                i = 2131365164;
                                ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131365164);
                                if (constraintLayoutA2 != null) {
                                    i = 2131365165;
                                    ImageView imageView2 = (ImageView) H5.b.a(view, 2131365165);
                                    if (imageView2 != null) {
                                        i = 2131365166;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131365166);
                                        if (textView2 != null) {
                                            i = 2131365167;
                                            ConstraintLayout constraintLayoutA3 = H5.b.a(view, 2131365167);
                                            if (constraintLayoutA3 != null) {
                                                i = 2131365168;
                                                ImageView imageView3 = (ImageView) H5.b.a(view, 2131365168);
                                                if (imageView3 != null) {
                                                    i = 2131365169;
                                                    LottieAnimationView lottieAnimationViewA = H5.b.a(view, 2131365169);
                                                    if (lottieAnimationViewA != null) {
                                                        i = 2131365170;
                                                        TextView textView3 = (TextView) H5.b.a(view, 2131365170);
                                                        if (textView3 != null) {
                                                            return new Ve((ProfileHomeMainMenuLayout) view, constraintLayoutA, viewA, imageView, textView, guidelineA, viewA2, constraintLayoutA2, imageView2, textView2, constraintLayoutA3, imageView3, lottieAnimationViewA, textView3);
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
    public ProfileHomeMainMenuLayout getRoot() {
        return this.a;
    }
}
