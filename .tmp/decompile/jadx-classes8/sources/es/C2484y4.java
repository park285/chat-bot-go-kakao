package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import eightbitlab.com.blurview.BlurView;

/* JADX INFO: renamed from: es.y4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentMainTabNowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2484y4 implements H5.a {
    public final ProtectionLayout a;
    public final TdAppBar b;
    public final AppBarLayout c;
    public final ThemeLinearLayout d;
    public final BlurView e;
    public final ImageButton f;
    public final LinearLayout g;
    public final TdChip h;
    public final TdChip i;
    public final HorizontalScrollView j;
    public final ConstraintLayout k;
    public final ProtectionLayout l;
    public final ThemeBGView m;
    public final ViewPager2 n;

    public C2484y4(ProtectionLayout protectionLayout, TdAppBar tdAppBar, AppBarLayout appBarLayout, ThemeLinearLayout themeLinearLayout, BlurView blurView, ImageButton imageButton, LinearLayout linearLayout, TdChip tdChip, TdChip tdChip2, HorizontalScrollView horizontalScrollView, ConstraintLayout constraintLayout, ProtectionLayout protectionLayout2, ThemeBGView themeBGView, ViewPager2 viewPager2) {
        this.a = protectionLayout;
        this.b = tdAppBar;
        this.c = appBarLayout;
        this.d = themeLinearLayout;
        this.e = blurView;
        this.f = imageButton;
        this.g = linearLayout;
        this.h = tdChip;
        this.i = tdChip2;
        this.j = horizontalScrollView;
        this.k = constraintLayout;
        this.l = protectionLayout2;
        this.m = themeBGView;
        this.n = viewPager2;
    }

    public static C2484y4 a(View view) {
        int i = 2131362077;
        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131362077);
        if (tdAppBar != null) {
            i = 2131362087;
            AppBarLayout appBarLayoutA = H5.b.a(view, 2131362087);
            if (appBarLayoutA != null) {
                i = 2131362089;
                ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131362089);
                if (themeLinearLayoutA != null) {
                    i = 2131362259;
                    BlurView blurViewA = H5.b.a(view, 2131362259);
                    if (blurViewA != null) {
                        i = 2131362371;
                        ImageButton imageButton = (ImageButton) H5.b.a(view, 2131362371);
                        if (imageButton != null) {
                            i = 2131362803;
                            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362803);
                            if (linearLayout != null) {
                                i = 2131362807;
                                TdChip tdChip = (TdChip) H5.b.a(view, 2131362807);
                                if (tdChip != null) {
                                    i = 2131362809;
                                    TdChip tdChip2 = (TdChip) H5.b.a(view, 2131362809);
                                    if (tdChip2 != null) {
                                        i = 2131364170;
                                        HorizontalScrollView horizontalScrollView = (HorizontalScrollView) H5.b.a(view, 2131364170);
                                        if (horizontalScrollView != null) {
                                            i = 2131364197;
                                            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131364197);
                                            if (constraintLayoutA != null) {
                                                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                                                i = 2131366266;
                                                ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
                                                if (themeBGViewA != null) {
                                                    i = 2131367765;
                                                    ViewPager2 viewPager2A = H5.b.a(view, 2131367765);
                                                    if (viewPager2A != null) {
                                                        return new C2484y4(protectionLayout, tdAppBar, appBarLayoutA, themeLinearLayoutA, blurViewA, imageButton, linearLayout, tdChip, tdChip2, horizontalScrollView, constraintLayoutA, protectionLayout, themeBGViewA, viewPager2A);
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

    public static C2484y4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2484y4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559489, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
