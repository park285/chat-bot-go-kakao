package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.appbar.AppBarLayout;

/* JADX INFO: compiled from: MultiProfileChatMemberActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ba implements H5.a {
    public final CoordinatorLayout a;
    public final AppBarLayout b;
    public final ViewPager2 c;
    public final RecyclerView d;

    public Ba(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, ViewPager2 viewPager2, RecyclerView recyclerView) {
        this.a = coordinatorLayout;
        this.b = appBarLayout;
        this.c = viewPager2;
        this.d = recyclerView;
    }

    public static Ba a(View view) {
        int i = 2131362082;
        AppBarLayout appBarLayoutA = H5.b.a(view, 2131362082);
        if (appBarLayoutA != null) {
            i = 2131365672;
            ViewPager2 viewPager2A = H5.b.a(view, 2131365672);
            if (viewPager2A != null) {
                i = 2131366295;
                RecyclerView recyclerViewA = H5.b.a(view, 2131366295);
                if (recyclerViewA != null) {
                    return new Ba((CoordinatorLayout) view, appBarLayoutA, viewPager2A, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Ba c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Ba d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560504, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CoordinatorLayout getRoot() {
        return this.a;
    }
}
