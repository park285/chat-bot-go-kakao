package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.activity.main.ad.sticky.NestedCoordinatorLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;
import com.kakao.talk.widget.SideIndexView;

/* JADX INFO: compiled from: BaseFriendListFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class F0 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final ConstraintLayout c;
    public final ViewStub d;
    public final ThemeFrameLayout e;
    public final NestedCoordinatorLayout f;
    public final ProtectionLayout g;
    public final RecyclerView h;
    public final ThemeBGView i;
    public final SideIndexView j;
    public final TdAppBar k;
    public final TopShadow l;
    public final TopShadow m;

    public F0(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, ConstraintLayout constraintLayout, ViewStub viewStub, ThemeFrameLayout themeFrameLayout, NestedCoordinatorLayout nestedCoordinatorLayout, ProtectionLayout protectionLayout2, RecyclerView recyclerView, ThemeBGView themeBGView, SideIndexView sideIndexView, TdAppBar tdAppBar, TopShadow topShadow, TopShadow topShadow2) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = constraintLayout;
        this.d = viewStub;
        this.e = themeFrameLayout;
        this.f = nestedCoordinatorLayout;
        this.g = protectionLayout2;
        this.h = recyclerView;
        this.i = themeBGView;
        this.j = sideIndexView;
        this.k = tdAppBar;
        this.l = topShadow;
        this.m = topShadow2;
    }

    public static F0 a(View view) {
        int i = 2131362086;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362086);
        if (mainTabAppBarLayoutA != null) {
            i = 2131362986;
            ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362986);
            if (constraintLayoutA != null) {
                i = 2131363472;
                ViewStub viewStub = (ViewStub) H5.b.a(view, 2131363472);
                if (viewStub != null) {
                    i = 2131363984;
                    ThemeFrameLayout themeFrameLayoutA = H5.b.a(view, 2131363984);
                    if (themeFrameLayoutA != null) {
                        i = 2131365439;
                        NestedCoordinatorLayout nestedCoordinatorLayoutA = H5.b.a(view, 2131365439);
                        if (nestedCoordinatorLayoutA != null) {
                            ProtectionLayout protectionLayout = (ProtectionLayout) view;
                            i = 2131366152;
                            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                            if (recyclerViewA != null) {
                                i = 2131366266;
                                ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
                                if (themeBGViewA != null) {
                                    i = 2131366576;
                                    SideIndexView sideIndexViewA = H5.b.a(view, 2131366576);
                                    if (sideIndexViewA != null) {
                                        i = 2131367184;
                                        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                                        if (tdAppBar != null) {
                                            i = 2131367240;
                                            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                                            if (topShadow != null) {
                                                i = 2131367242;
                                                TopShadow topShadow2 = (TopShadow) H5.b.a(view, 2131367242);
                                                if (topShadow2 != null) {
                                                    return new F0(protectionLayout, mainTabAppBarLayoutA, constraintLayoutA, viewStub, themeFrameLayoutA, nestedCoordinatorLayoutA, protectionLayout, recyclerViewA, themeBGViewA, sideIndexViewA, tdAppBar, topShadow, topShadow2);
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

    public static F0 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static F0 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558561, viewGroup, false);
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
