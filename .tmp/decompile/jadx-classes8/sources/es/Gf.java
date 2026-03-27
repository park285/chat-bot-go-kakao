package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;
import com.kakao.talk.theme.widget.ThemeBGView;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: compiled from: SettingFriendListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Gf implements H5.a {
    public final ThemeFrameLayout a;
    public final TdEmptyView b;
    public final ThemeFrameLayout c;
    public final RecyclerView d;
    public final ThemeBGView e;
    public final TopShadow f;

    public Gf(ThemeFrameLayout themeFrameLayout, TdEmptyView tdEmptyView, ThemeFrameLayout themeFrameLayout2, RecyclerView recyclerView, ThemeBGView themeBGView, TopShadow topShadow) {
        this.a = themeFrameLayout;
        this.b = tdEmptyView;
        this.c = themeFrameLayout2;
        this.d = recyclerView;
        this.e = themeBGView;
        this.f = topShadow;
    }

    public static Gf a(View view) {
        int i = 2131363470;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363470);
        if (tdEmptyView != null) {
            ThemeFrameLayout themeFrameLayout = (ThemeFrameLayout) view;
            i = 2131366152;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
            if (recyclerViewA != null) {
                i = 2131366266;
                ThemeBGView themeBGViewA = H5.b.a(view, 2131366266);
                if (themeBGViewA != null) {
                    i = 2131367240;
                    TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                    if (topShadow != null) {
                        return new Gf(themeFrameLayout, tdEmptyView, themeFrameLayout, recyclerViewA, themeBGViewA, topShadow);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Gf c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Gf d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561519, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeFrameLayout getRoot() {
        return this.a;
    }
}
