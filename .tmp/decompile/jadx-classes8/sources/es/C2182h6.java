package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: renamed from: es.h6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendTabFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2182h6 implements H5.a {
    public final ProtectionLayout a;
    public final AppBarLayout b;
    public final ThemeLinearLayout c;
    public final TdChip d;
    public final TdChip e;
    public final LinearLayout f;
    public final CoordinatorLayout g;
    public final View h;
    public final ViewPager2 i;
    public final ProtectionLayout j;
    public final ThemeBGView k;
    public final TdAppBar l;
    public final TopShadow m;

    public C2182h6(ProtectionLayout protectionLayout, AppBarLayout appBarLayout, ThemeLinearLayout themeLinearLayout, TdChip tdChip, TdChip tdChip2, LinearLayout linearLayout, CoordinatorLayout coordinatorLayout, View view, ViewPager2 viewPager2, ProtectionLayout protectionLayout2, ThemeBGView themeBGView, TdAppBar tdAppBar, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = appBarLayout;
        this.c = themeLinearLayout;
        this.d = tdChip;
        this.e = tdChip2;
        this.f = linearLayout;
        this.g = coordinatorLayout;
        this.h = view;
        this.i = viewPager2;
        this.j = protectionLayout2;
        this.k = themeBGView;
        this.l = tdAppBar;
        this.m = topShadow;
    }

    public static C2182h6 a(View view) {
        int i = 2131362082;
        AppBarLayout appBarLayoutA = H5.b.a(view, 2131362082);
        if (appBarLayoutA != null) {
            i = 2131362089;
            ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131362089);
            if (themeLinearLayoutA != null) {
                i = 2131362800;
                TdChip tdChip = (TdChip) H5.b.a(view, 2131362800);
                if (tdChip != null) {
                    i = 2131362801;
                    TdChip tdChip2 = (TdChip) H5.b.a(view, 2131362801);
                    if (tdChip2 != null) {
                        i = 2131362803;
                        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362803);
                        if (linearLayout != null) {
                            i = 2131363019;
                            CoordinatorLayout coordinatorLayoutA = H5.b.a(view, 2131363019);
                            if (coordinatorLayoutA != null) {
                                i = 2131363981;
                                View viewA = H5.b.a(view, 2131363981);
                                if (viewA != null) {
                                    i = 2131365670;
                                    ViewPager2 viewPager2A = H5.b.a(view, 2131365670);
                                    if (viewPager2A != null) {
                                        ProtectionLayout protectionLayout = (ProtectionLayout) view;
                                        i = 2131366266;
                                        ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
                                        if (themeBGViewA != null) {
                                            i = 2131367184;
                                            TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                                            if (tdAppBar != null) {
                                                i = 2131367240;
                                                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                                                if (topShadow != null) {
                                                    return new C2182h6(protectionLayout, appBarLayoutA, themeLinearLayoutA, tdChip, tdChip2, linearLayout, coordinatorLayoutA, viewA, viewPager2A, protectionLayout, themeBGViewA, tdAppBar, topShadow);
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

    public static C2182h6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559594, viewGroup, false);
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
