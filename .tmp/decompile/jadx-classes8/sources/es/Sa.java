package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;

/* JADX INFO: compiled from: MyPlusFriendsListActivityBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Sa implements H5.a {
    public final ProtectionLayout a;
    public final View b;
    public final TabLayout c;
    public final TdAppBar d;
    public final ViewPager2 e;

    public Sa(ProtectionLayout protectionLayout, View view, TabLayout tabLayout, TdAppBar tdAppBar, ViewPager2 viewPager2) {
        this.a = protectionLayout;
        this.b = view;
        this.c = tabLayout;
        this.d = tdAppBar;
        this.e = viewPager2;
    }

    public static Sa a(View view) {
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131366879;
            TabLayout tabLayoutA = H5.b.a(view, 2131366879);
            if (tabLayoutA != null) {
                i = 2131367184;
                TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                if (tdAppBar != null) {
                    i = 2131367745;
                    ViewPager2 viewPager2A = H5.b.a(view, 2131367745);
                    if (viewPager2A != null) {
                        return new Sa((ProtectionLayout) view, viewA, tabLayoutA, tdAppBar, viewPager2A);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Sa c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Sa d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560529, viewGroup, false);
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
