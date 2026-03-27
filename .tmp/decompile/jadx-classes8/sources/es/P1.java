package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: compiled from: ChatRoomListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class P1 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final ThemeFrameLayout c;
    public final CoordinatorLayout d;
    public final ProtectionLayout e;
    public final RecyclerView f;
    public final TdAppBar g;
    public final TopShadow h;

    public P1(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, ThemeFrameLayout themeFrameLayout, CoordinatorLayout coordinatorLayout, ProtectionLayout protectionLayout2, RecyclerView recyclerView, TdAppBar tdAppBar, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = themeFrameLayout;
        this.d = coordinatorLayout;
        this.e = protectionLayout2;
        this.f = recyclerView;
        this.g = tdAppBar;
        this.h = topShadow;
    }

    public static P1 a(View view) {
        int i = 2131362086;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362086);
        if (mainTabAppBarLayoutA != null) {
            i = 2131362651;
            ThemeFrameLayout themeFrameLayoutA = H5.b.a(view, 2131362651);
            if (themeFrameLayoutA != null) {
                i = 2131362705;
                CoordinatorLayout coordinatorLayoutA = H5.b.a(view, 2131362705);
                if (coordinatorLayoutA != null) {
                    ProtectionLayout protectionLayout = (ProtectionLayout) view;
                    i = 2131366152;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                    if (recyclerViewA != null) {
                        i = 2131367184;
                        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                        if (tdAppBar != null) {
                            i = 2131367240;
                            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                            if (topShadow != null) {
                                return new P1(protectionLayout, mainTabAppBarLayoutA, themeFrameLayoutA, coordinatorLayoutA, protectionLayout, recyclerViewA, tdAppBar, topShadow);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static P1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559138, viewGroup, false);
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
