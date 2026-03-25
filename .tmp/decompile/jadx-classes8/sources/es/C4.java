package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeLinearLayout;
import com.kakao.talk.theme.widget.ThemeTextView;
import com.kakao.talk.widget.pager.NestedScrollableHostForViewPager2;

/* JADX INFO: compiled from: FragmentMoreTabPagerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C4 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final ThemeLinearLayout c;
    public final ThemeTextView d;
    public final ThemeTextView e;
    public final CoordinatorLayout f;
    public final NestedScrollableHostForViewPager2 g;
    public final ProtectionLayout h;
    public final TabLayout i;
    public final ThemeLinearLayout j;
    public final TdAppBar k;
    public final TopShadow l;
    public final ViewPager2 m;

    public C4(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, ThemeLinearLayout themeLinearLayout, ThemeTextView themeTextView, ThemeTextView themeTextView2, CoordinatorLayout coordinatorLayout, NestedScrollableHostForViewPager2 nestedScrollableHostForViewPager2, ProtectionLayout protectionLayout2, TabLayout tabLayout, ThemeLinearLayout themeLinearLayout2, TdAppBar tdAppBar, TopShadow topShadow, ViewPager2 viewPager2) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = themeLinearLayout;
        this.d = themeTextView;
        this.e = themeTextView2;
        this.f = coordinatorLayout;
        this.g = nestedScrollableHostForViewPager2;
        this.h = protectionLayout2;
        this.i = tabLayout;
        this.j = themeLinearLayout2;
        this.k = tdAppBar;
        this.l = topShadow;
        this.m = viewPager2;
    }

    public static C4 a(View view) {
        int i = 2131362086;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362086);
        if (mainTabAppBarLayoutA != null) {
            i = 2131363144;
            ThemeLinearLayout themeLinearLayoutA = H5.b.a(view, 2131363144);
            if (themeLinearLayoutA != null) {
                i = 2131363147;
                ThemeTextView themeTextViewA = H5.b.a(view, 2131363147);
                if (themeTextViewA != null) {
                    i = 2131363148;
                    ThemeTextView themeTextViewA2 = H5.b.a(view, 2131363148);
                    if (themeTextViewA2 != null) {
                        i = 2131365439;
                        CoordinatorLayout coordinatorLayoutA = H5.b.a(view, 2131365439);
                        if (coordinatorLayoutA != null) {
                            i = 2131365441;
                            NestedScrollableHostForViewPager2 nestedScrollableHostForViewPager2A = H5.b.a(view, 2131365441);
                            if (nestedScrollableHostForViewPager2A != null) {
                                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                                i = 2131366879;
                                TabLayout tabLayoutA = H5.b.a(view, 2131366879);
                                if (tabLayoutA != null) {
                                    i = 2131366880;
                                    ThemeLinearLayout themeLinearLayoutA2 = H5.b.a(view, 2131366880);
                                    if (themeLinearLayoutA2 != null) {
                                        i = 2131367184;
                                        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                                        if (tdAppBar != null) {
                                            i = 2131367240;
                                            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                                            if (topShadow != null) {
                                                i = 2131367745;
                                                ViewPager2 viewPager2A = H5.b.a(view, 2131367745);
                                                if (viewPager2A != null) {
                                                    return new C4(protectionLayout, mainTabAppBarLayoutA, themeLinearLayoutA, themeTextViewA, themeTextViewA2, coordinatorLayoutA, nestedScrollableHostForViewPager2A, protectionLayout, tabLayoutA, themeLinearLayoutA2, tdAppBar, topShadow, viewPager2A);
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

    public static C4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559495, viewGroup, false);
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
