package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdSwipeRefreshLayout;
import com.kakao.talk.theme.widget.ThemeFrameLayout;

/* JADX INFO: renamed from: es.i5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2199i5 implements H5.a {
    public final ThemeFrameLayout a;
    public final ThemeFrameLayout b;
    public final RecyclerView c;
    public final TdSwipeRefreshLayout d;

    public C2199i5(ThemeFrameLayout themeFrameLayout, ThemeFrameLayout themeFrameLayout2, RecyclerView recyclerView, TdSwipeRefreshLayout tdSwipeRefreshLayout) {
        this.a = themeFrameLayout;
        this.b = themeFrameLayout2;
        this.c = recyclerView;
        this.d = tdSwipeRefreshLayout;
    }

    public static C2199i5 a(View view) {
        ThemeFrameLayout themeFrameLayout = (ThemeFrameLayout) view;
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131366859;
            TdSwipeRefreshLayout tdSwipeRefreshLayout = (TdSwipeRefreshLayout) H5.b.a(view, 2131366859);
            if (tdSwipeRefreshLayout != null) {
                return new C2199i5(themeFrameLayout, themeFrameLayout, recyclerViewA, tdSwipeRefreshLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2199i5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559537, viewGroup, false);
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
