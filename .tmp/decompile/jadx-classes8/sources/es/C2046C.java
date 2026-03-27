package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;

/* JADX INFO: renamed from: es.C, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityPlusFriendUnpublishedPostListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2046C implements H5.a {
    public final LinearLayout a;
    public final TabLayout b;
    public final ViewPager2 c;

    public C2046C(LinearLayout linearLayout, TabLayout tabLayout, ViewPager2 viewPager2) {
        this.a = linearLayout;
        this.b = tabLayout;
        this.c = viewPager2;
    }

    public static C2046C a(View view) {
        int i = 2131364923;
        TabLayout tabLayoutA = H5.b.a(view, 2131364923);
        if (tabLayoutA != null) {
            i = 2131367745;
            ViewPager2 viewPager2A = H5.b.a(view, 2131367745);
            if (viewPager2A != null) {
                return new C2046C((LinearLayout) view, tabLayoutA, viewPager2A);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2046C c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2046C d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558479, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
