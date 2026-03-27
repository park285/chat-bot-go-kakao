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
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.widget.pager.NestedScrollableHostForViewPager2;

/* JADX INFO: compiled from: FolderChatFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class G3 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final CoordinatorLayout c;
    public final TabLayout d;
    public final ViewPager2 e;
    public final NestedScrollableHostForViewPager2 f;
    public final ProtectionLayout g;
    public final ThemeBGView h;
    public final TdAppBar i;

    public G3(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, CoordinatorLayout coordinatorLayout, TabLayout tabLayout, ViewPager2 viewPager2, NestedScrollableHostForViewPager2 nestedScrollableHostForViewPager2, ProtectionLayout protectionLayout2, ThemeBGView themeBGView, TdAppBar tdAppBar) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = coordinatorLayout;
        this.d = tabLayout;
        this.e = viewPager2;
        this.f = nestedScrollableHostForViewPager2;
        this.g = protectionLayout2;
        this.h = themeBGView;
        this.i = tdAppBar;
    }

    public static G3 a(View view) {
        int i = 2131362086;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362086);
        if (mainTabAppBarLayoutA != null) {
            i = 2131363018;
            CoordinatorLayout coordinatorLayoutA = H5.b.a(view, 2131363018);
            if (coordinatorLayoutA != null) {
                i = 2131363931;
                TabLayout tabLayoutA = H5.b.a(view, 2131363931);
                if (tabLayoutA != null) {
                    i = 2131363932;
                    ViewPager2 viewPager2A = H5.b.a(view, 2131363932);
                    if (viewPager2A != null) {
                        i = 2131365441;
                        NestedScrollableHostForViewPager2 nestedScrollableHostForViewPager2A = H5.b.a(view, 2131365441);
                        if (nestedScrollableHostForViewPager2A != null) {
                            ProtectionLayout protectionLayout = (ProtectionLayout) view;
                            i = 2131366266;
                            ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
                            if (themeBGViewA != null) {
                                i = 2131367184;
                                TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                                if (tdAppBar != null) {
                                    return new G3(protectionLayout, mainTabAppBarLayoutA, coordinatorLayoutA, tabLayoutA, viewPager2A, nestedScrollableHostForViewPager2A, protectionLayout, themeBGViewA, tdAppBar);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static G3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559437, viewGroup, false);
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
