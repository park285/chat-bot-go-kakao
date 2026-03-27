package es;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.media.audio.RippleBackground;
import com.kakao.talk.theme.widget.ThemeButton;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: WalkietalkieEasyLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class vh implements H5.a {
    public final LinearLayoutCompat a;
    public final FrameLayout b;
    public final RecyclerView c;
    public final ThemeButton d;
    public final ThemeRelativeLayout e;
    public final Guideline f;
    public final Guideline g;
    public final ThemeButton h;
    public final AppCompatImageButton i;
    public final ImageView j;
    public final RippleBackground k;
    public final ThemeTextView l;
    public final AppCompatImageButton m;
    public final ThemeButton n;
    public final ThemeTextView o;
    public final ConstraintLayout p;
    public final TextView q;
    public final ConstraintLayout r;

    public vh(LinearLayoutCompat linearLayoutCompat, FrameLayout frameLayout, RecyclerView recyclerView, ThemeButton themeButton, ThemeRelativeLayout themeRelativeLayout, Guideline guideline, Guideline guideline2, ThemeButton themeButton2, AppCompatImageButton appCompatImageButton, ImageView imageView, RippleBackground rippleBackground, ThemeTextView themeTextView, AppCompatImageButton appCompatImageButton2, ThemeButton themeButton3, ThemeTextView themeTextView2, ConstraintLayout constraintLayout, TextView textView, ConstraintLayout constraintLayout2) {
        this.a = linearLayoutCompat;
        this.b = frameLayout;
        this.c = recyclerView;
        this.d = themeButton;
        this.e = themeRelativeLayout;
        this.f = guideline;
        this.g = guideline2;
        this.h = themeButton2;
        this.i = appCompatImageButton;
        this.j = imageView;
        this.k = rippleBackground;
        this.l = themeTextView;
        this.m = appCompatImageButton2;
        this.n = themeButton3;
        this.o = themeTextView2;
        this.p = constraintLayout;
        this.q = textView;
        this.r = constraintLayout2;
    }

    public static vh a(View view) {
        int i = 2131362059;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131362059);
        if (frameLayout != null) {
            i = 2131362060;
            RecyclerView recyclerViewA = H5.b.a(view, 2131362060);
            if (recyclerViewA != null) {
                i = 2131362567;
                ThemeButton themeButtonA = H5.b.a(view, 2131362567);
                if (themeButtonA != null) {
                    i = 2131363015;
                    ThemeRelativeLayout themeRelativeLayoutA = H5.b.a(view, 2131363015);
                    if (themeRelativeLayoutA != null) {
                        i = 2131364090;
                        Guideline guidelineA = H5.b.a(view, 2131364090);
                        if (guidelineA != null) {
                            i = 2131364097;
                            Guideline guidelineA2 = H5.b.a(view, 2131364097);
                            if (guidelineA2 != null) {
                                i = 2131365819;
                                ThemeButton themeButtonA2 = H5.b.a(view, 2131365819);
                                if (themeButtonA2 != null) {
                                    i = 2131366142;
                                    AppCompatImageButton appCompatImageButtonA = H5.b.a(view, 2131366142);
                                    if (appCompatImageButtonA != null) {
                                        i = 2131366143;
                                        ImageView imageView = (ImageView) H5.b.a(view, 2131366143);
                                        if (imageView != null) {
                                            i = 2131366144;
                                            RippleBackground rippleBackgroundA = H5.b.a(view, 2131366144);
                                            if (rippleBackgroundA != null) {
                                                i = 2131366145;
                                                ThemeTextView themeTextViewA = H5.b.a(view, 2131366145);
                                                if (themeTextViewA != null) {
                                                    i = 2131366146;
                                                    AppCompatImageButton appCompatImageButtonA2 = H5.b.a(view, 2131366146);
                                                    if (appCompatImageButtonA2 != null) {
                                                        i = 2131366445;
                                                        ThemeButton themeButtonA3 = H5.b.a(view, 2131366445);
                                                        if (themeButtonA3 != null) {
                                                            i = 2131366677;
                                                            ThemeTextView themeTextViewA2 = H5.b.a(view, 2131366677);
                                                            if (themeTextViewA2 != null) {
                                                                i = 2131367255;
                                                                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131367255);
                                                                if (constraintLayoutA != null) {
                                                                    i = 2131367505;
                                                                    TextView textView = (TextView) H5.b.a(view, 2131367505);
                                                                    if (textView != null) {
                                                                        i = 2131367779;
                                                                        ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131367779);
                                                                        if (constraintLayoutA2 != null) {
                                                                            return new vh((LinearLayoutCompat) view, frameLayout, recyclerViewA, themeButtonA, themeRelativeLayoutA, guidelineA, guidelineA2, themeButtonA2, appCompatImageButtonA, imageView, rippleBackgroundA, themeTextViewA, appCompatImageButtonA2, themeButtonA3, themeTextViewA2, constraintLayoutA, textView, constraintLayoutA2);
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

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayoutCompat getRoot() {
        return this.a;
    }
}
