package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.activity.main.MainTabAppBarLayout;
import com.kakao.talk.activity.main.ad.sticky.NestedCoordinatorLayout;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: renamed from: es.o4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentGlobalMoreTabBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2305o4 implements H5.a {
    public final ProtectionLayout a;
    public final MainTabAppBarLayout b;
    public final NestedCoordinatorLayout c;
    public final ProtectionLayout d;
    public final RecyclerView e;
    public final TdAppBar f;
    public final TopShadow g;

    public C2305o4(ProtectionLayout protectionLayout, MainTabAppBarLayout mainTabAppBarLayout, NestedCoordinatorLayout nestedCoordinatorLayout, ProtectionLayout protectionLayout2, RecyclerView recyclerView, TdAppBar tdAppBar, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = mainTabAppBarLayout;
        this.c = nestedCoordinatorLayout;
        this.d = protectionLayout2;
        this.e = recyclerView;
        this.f = tdAppBar;
        this.g = topShadow;
    }

    public static C2305o4 a(View view) {
        int i = 2131362086;
        MainTabAppBarLayout mainTabAppBarLayoutA = H5.b.a(view, 2131362086);
        if (mainTabAppBarLayoutA != null) {
            i = 2131365439;
            NestedCoordinatorLayout nestedCoordinatorLayoutA = H5.b.a(view, 2131365439);
            if (nestedCoordinatorLayoutA != null) {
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
                            return new C2305o4(protectionLayout, mainTabAppBarLayoutA, nestedCoordinatorLayoutA, protectionLayout, recyclerViewA, tdAppBar, topShadow);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2305o4 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2305o4 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559479, viewGroup, false);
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
