package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.kakao.talk.core.ui.widget.TdBadgeView;
import com.kakao.talk.widget.tab.SlidingTabItemThemeRelativeLayout;

/* JADX INFO: renamed from: es.dg, reason: case insensitive filesystem */
/* JADX INFO: compiled from: TabItemLayoutBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2120dg implements H5.a {
    public final SlidingTabItemThemeRelativeLayout a;
    public final View b;
    public final TdBadgeView c;
    public final TdBadgeView d;
    public final ImageView e;

    public C2120dg(SlidingTabItemThemeRelativeLayout slidingTabItemThemeRelativeLayout, View view, TdBadgeView tdBadgeView, TdBadgeView tdBadgeView2, ImageView imageView) {
        this.a = slidingTabItemThemeRelativeLayout;
        this.b = view;
        this.c = tdBadgeView;
        this.d = tdBadgeView2;
        this.e = imageView;
    }

    public static C2120dg a(View view) {
        int i = 2131362614;
        View viewA = H5.b.a(view, 2131362614);
        if (viewA != null) {
            i = 2131364565;
            TdBadgeView tdBadgeView = (TdBadgeView) H5.b.a(view, 2131364565);
            if (tdBadgeView != null) {
                i = 2131364566;
                TdBadgeView tdBadgeView2 = (TdBadgeView) H5.b.a(view, 2131364566);
                if (tdBadgeView2 != null) {
                    i = 2131364567;
                    ImageView imageView = (ImageView) H5.b.a(view, 2131364567);
                    if (imageView != null) {
                        return new C2120dg((SlidingTabItemThemeRelativeLayout) view, viewA, tdBadgeView, tdBadgeView2, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2120dg c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2120dg d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131561573, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SlidingTabItemThemeRelativeLayout getRoot() {
        return this.a;
    }
}
