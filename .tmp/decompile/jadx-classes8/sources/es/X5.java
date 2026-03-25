package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeRelativeLayout;
import com.kakao.talk.widget.pager.NestedScrollableHostForViewPager2;

/* JADX INFO: compiled from: FriendPickerFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class X5 implements H5.a {
    public final ThemeRelativeLayout a;
    public final C2507z9 b;
    public final ImageView c;
    public final ImageView d;
    public final ConstraintLayout e;
    public final TdEmptyView f;
    public final TdEmptyView g;
    public final FrameLayout h;
    public final ThemeRelativeLayout i;
    public final TextView j;
    public final TextView k;
    public final ConstraintLayout l;
    public final ProgressBar m;
    public final RecyclerView n;
    public final NestedScrollableHostForViewPager2 o;
    public final RecyclerView p;

    public X5(ThemeRelativeLayout themeRelativeLayout, C2507z9 c2507z9, ImageView imageView, ImageView imageView2, ConstraintLayout constraintLayout, TdEmptyView tdEmptyView, TdEmptyView tdEmptyView2, FrameLayout frameLayout, ThemeRelativeLayout themeRelativeLayout2, TextView textView, TextView textView2, ConstraintLayout constraintLayout2, ProgressBar progressBar, RecyclerView recyclerView, NestedScrollableHostForViewPager2 nestedScrollableHostForViewPager2, RecyclerView recyclerView2) {
        this.a = themeRelativeLayout;
        this.b = c2507z9;
        this.c = imageView;
        this.d = imageView2;
        this.e = constraintLayout;
        this.f = tdEmptyView;
        this.g = tdEmptyView2;
        this.h = frameLayout;
        this.i = themeRelativeLayout2;
        this.j = textView;
        this.k = textView2;
        this.l = constraintLayout2;
        this.m = progressBar;
        this.n = recyclerView;
        this.o = nestedScrollableHostForViewPager2;
        this.p = recyclerView2;
    }

    public static X5 a(View view) {
        int i = 2131361946;
        View viewA = H5.b.a(view, 2131361946);
        if (viewA != null) {
            C2507z9 c2507z9A = C2507z9.a(viewA);
            i = 2131362095;
            ImageView imageView = (ImageView) H5.b.a(view, 2131362095);
            if (imageView != null) {
                i = 2131362640;
                ImageView imageView2 = (ImageView) H5.b.a(view, 2131362640);
                if (imageView2 != null) {
                    i = 2131363000;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363000);
                    if (constraintLayoutA != null) {
                        i = 2131363470;
                        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363470);
                        if (tdEmptyView != null) {
                            i = 2131363471;
                            TdEmptyView tdEmptyView2 = (TdEmptyView) H5.b.a(view, 2131363471);
                            if (tdEmptyView2 != null) {
                                i = 2131363985;
                                FrameLayout frameLayout = (FrameLayout) H5.b.a(view, 2131363985);
                                if (frameLayout != null) {
                                    ThemeRelativeLayout themeRelativeLayout = (ThemeRelativeLayout) view;
                                    i = 2131364472;
                                    TextView textView = (TextView) H5.b.a(view, 2131364472);
                                    if (textView != null) {
                                        i = 2131364473;
                                        TextView textView2 = (TextView) H5.b.a(view, 2131364473);
                                        if (textView2 != null) {
                                            i = 2131364474;
                                            ConstraintLayout constraintLayoutA2 = H5.b.a(view, 2131364474);
                                            if (constraintLayoutA2 != null) {
                                                i = 2131365109;
                                                ProgressBar progressBar = (ProgressBar) H5.b.a(view, 2131365109);
                                                if (progressBar != null) {
                                                    i = 2131366152;
                                                    RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                                                    if (recyclerViewA != null) {
                                                        i = 2131366430;
                                                        NestedScrollableHostForViewPager2 nestedScrollableHostForViewPager2A = H5.b.a(view, 2131366430);
                                                        if (nestedScrollableHostForViewPager2A != null) {
                                                            i = 2131366431;
                                                            RecyclerView recyclerViewA2 = H5.b.a(view, 2131366431);
                                                            if (recyclerViewA2 != null) {
                                                                return new X5(themeRelativeLayout, c2507z9A, imageView, imageView2, constraintLayoutA, tdEmptyView, tdEmptyView2, frameLayout, themeRelativeLayout, textView, textView2, constraintLayoutA2, progressBar, recyclerViewA, nestedScrollableHostForViewPager2A, recyclerViewA2);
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

    public static X5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559582, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeRelativeLayout getRoot() {
        return this.a;
    }
}
