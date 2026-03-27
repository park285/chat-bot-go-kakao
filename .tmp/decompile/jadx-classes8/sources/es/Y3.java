package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeBGView;

/* JADX INFO: compiled from: FragmentCallTabBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Y3 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final TdEmptyView c;
    public final ProtectionLayout d;
    public final ThemeBGView e;
    public final RecyclerView f;
    public final TdAppBar g;
    public final TopShadow h;

    public Y3(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, TdEmptyView tdEmptyView, ProtectionLayout protectionLayout2, ThemeBGView themeBGView, RecyclerView recyclerView, TdAppBar tdAppBar, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = tdEmptyView;
        this.d = protectionLayout2;
        this.e = themeBGView;
        this.f = recyclerView;
        this.g = tdAppBar;
        this.h = topShadow;
    }

    public static Y3 a(View view) {
        int i = 2131362088;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362088);
        if (mainTabAppBarLayoutA != null) {
            i = 2131363469;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
            if (tdEmptyView != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                i = 2131366266;
                ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
                if (themeBGViewA != null) {
                    i = 2131366283;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366283);
                    if (recyclerViewA != null) {
                        i = 2131367184;
                        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                        if (tdAppBar != null) {
                            i = 2131367240;
                            TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                            if (topShadow != null) {
                                return new Y3(protectionLayout, mainTabAppBarLayoutA, tdEmptyView, protectionLayout, themeBGViewA, recyclerViewA, tdAppBar, topShadow);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Y3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559461, viewGroup, false);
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
