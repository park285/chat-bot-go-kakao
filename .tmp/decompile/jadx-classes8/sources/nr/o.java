package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeTextView;

/* JADX INFO: compiled from: LayoutBottomSheetBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class o implements H5.a {
    public final ConstraintLayout a;
    public final FrameLayout b;
    public final FrameLayout c;
    public final ConstraintLayout d;
    public final TdEmptyView e;
    public final ConstraintLayout f;
    public final AppCompatImageButton g;
    public final AppCompatImageButton h;
    public final AppCompatImageButton i;
    public final FrameLayout j;
    public final ConstraintLayout k;
    public final FrameLayout l;
    public final ProgressBar m;
    public final ConstraintLayout n;
    public final ConstraintLayout o;
    public final FrameLayout p;
    public final ConstraintLayout q;
    public final FrameLayout r;
    public final ThemeTextView s;
    public final ThemeTextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;

    public o(ConstraintLayout constraintLayout, FrameLayout frameLayout, FrameLayout frameLayout2, ConstraintLayout constraintLayout2, TdEmptyView tdEmptyView, ConstraintLayout constraintLayout3, AppCompatImageButton appCompatImageButton, AppCompatImageButton appCompatImageButton2, AppCompatImageButton appCompatImageButton3, FrameLayout frameLayout3, ConstraintLayout constraintLayout4, FrameLayout frameLayout4, ProgressBar progressBar, ConstraintLayout constraintLayout5, ConstraintLayout constraintLayout6, FrameLayout frameLayout5, ConstraintLayout constraintLayout7, FrameLayout frameLayout6, ThemeTextView themeTextView, ThemeTextView themeTextView2, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = frameLayout;
        this.c = frameLayout2;
        this.d = constraintLayout2;
        this.e = tdEmptyView;
        this.f = constraintLayout3;
        this.g = appCompatImageButton;
        this.h = appCompatImageButton2;
        this.i = appCompatImageButton3;
        this.j = frameLayout3;
        this.k = constraintLayout4;
        this.l = frameLayout4;
        this.m = progressBar;
        this.n = constraintLayout5;
        this.o = constraintLayout6;
        this.p = frameLayout5;
        this.q = constraintLayout7;
        this.r = frameLayout6;
        this.s = themeTextView;
        this.t = themeTextView2;
        this.u = textView;
        this.v = textView2;
        this.w = textView3;
    }

    public static o a(View view) {
        ConstraintLayout constraintLayoutA;
        ConstraintLayout constraintLayoutA2;
        AppCompatImageButton appCompatImageButtonA;
        AppCompatImageButton appCompatImageButtonA2;
        AppCompatImageButton appCompatImageButtonA3;
        ConstraintLayout constraintLayoutA3;
        ConstraintLayout constraintLayoutA4;
        ConstraintLayout constraintLayoutA5;
        ConstraintLayout constraintLayoutA6;
        ThemeTextView themeTextViewA;
        ThemeTextView themeTextViewA2;
        int i = S2.m.h;
        FrameLayout frameLayout = (FrameLayout) H5.b.a(view, i);
        if (frameLayout != null) {
            i = S2.m.C;
            FrameLayout frameLayout2 = (FrameLayout) H5.b.a(view, i);
            if (frameLayout2 != null && (constraintLayoutA = H5.b.a(view, (i = S2.m.H))) != null) {
                i = S2.m.I;
                TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, i);
                if (tdEmptyView != null && (constraintLayoutA2 = H5.b.a(view, (i = S2.m.U))) != null && (appCompatImageButtonA = H5.b.a(view, (i = S2.m.b0))) != null && (appCompatImageButtonA2 = H5.b.a(view, (i = S2.m.c0))) != null && (appCompatImageButtonA3 = H5.b.a(view, (i = S2.m.d0))) != null) {
                    i = S2.m.k0;
                    FrameLayout frameLayout3 = (FrameLayout) H5.b.a(view, i);
                    if (frameLayout3 != null && (constraintLayoutA3 = H5.b.a(view, (i = S2.m.w0))) != null) {
                        i = S2.m.x0;
                        FrameLayout frameLayout4 = (FrameLayout) H5.b.a(view, i);
                        if (frameLayout4 != null) {
                            i = S2.m.y0;
                            ProgressBar progressBar = (ProgressBar) H5.b.a(view, i);
                            if (progressBar != null && (constraintLayoutA4 = H5.b.a(view, (i = S2.m.C0))) != null && (constraintLayoutA5 = H5.b.a(view, (i = S2.m.D0))) != null) {
                                i = S2.m.J0;
                                FrameLayout frameLayout5 = (FrameLayout) H5.b.a(view, i);
                                if (frameLayout5 != null && (constraintLayoutA6 = H5.b.a(view, (i = S2.m.R0))) != null) {
                                    i = S2.m.o1;
                                    FrameLayout frameLayout6 = (FrameLayout) H5.b.a(view, i);
                                    if (frameLayout6 != null && (themeTextViewA = H5.b.a(view, (i = S2.m.v1))) != null && (themeTextViewA2 = H5.b.a(view, (i = S2.m.B1))) != null) {
                                        i = S2.m.C1;
                                        TextView textView = (TextView) H5.b.a(view, i);
                                        if (textView != null) {
                                            i = S2.m.D1;
                                            TextView textView2 = (TextView) H5.b.a(view, i);
                                            if (textView2 != null) {
                                                i = S2.m.E1;
                                                TextView textView3 = (TextView) H5.b.a(view, i);
                                                if (textView3 != null) {
                                                    return new o((ConstraintLayout) view, frameLayout, frameLayout2, constraintLayoutA, tdEmptyView, constraintLayoutA2, appCompatImageButtonA, appCompatImageButtonA2, appCompatImageButtonA3, frameLayout3, constraintLayoutA3, frameLayout4, progressBar, constraintLayoutA4, constraintLayoutA5, frameLayout5, constraintLayoutA6, frameLayout6, themeTextViewA, themeTextViewA2, textView, textView2, textView3);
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

    public static o c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.q, viewGroup, false);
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
