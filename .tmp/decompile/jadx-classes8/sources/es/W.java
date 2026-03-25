package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.core.ui.widget.TdChip;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.widget.PlusSwipeRefreshLayout;

/* JADX INFO: compiled from: ActivityTchMyCouponListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W implements H5.a {
    public final ProtectionLayout a;
    public final TdEmptyView b;
    public final FragmentContainerView c;
    public final ProtectionLayout d;
    public final TdChip e;
    public final TdChip f;
    public final PlusSwipeRefreshLayout g;
    public final View h;
    public final HorizontalScrollView i;

    public W(ProtectionLayout protectionLayout, TdEmptyView tdEmptyView, FragmentContainerView fragmentContainerView, ProtectionLayout protectionLayout2, TdChip tdChip, TdChip tdChip2, PlusSwipeRefreshLayout plusSwipeRefreshLayout, View view, HorizontalScrollView horizontalScrollView) {
        this.a = protectionLayout;
        this.b = tdEmptyView;
        this.c = fragmentContainerView;
        this.d = protectionLayout2;
        this.e = tdChip;
        this.f = tdChip2;
        this.g = plusSwipeRefreshLayout;
        this.h = view;
        this.i = horizontalScrollView;
    }

    public static W a(View view) {
        int i = 2131363511;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363511);
        if (tdEmptyView != null) {
            i = 2131363959;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363959);
            if (fragmentContainerViewA != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                i = 2131365405;
                TdChip tdChip = (TdChip) H5.b.a(view, 2131365405);
                if (tdChip != null) {
                    i = 2131365406;
                    TdChip tdChip2 = (TdChip) H5.b.a(view, 2131365406);
                    if (tdChip2 != null) {
                        i = 2131366859;
                        PlusSwipeRefreshLayout plusSwipeRefreshLayoutA = H5.b.a(view, 2131366859);
                        if (plusSwipeRefreshLayoutA != null) {
                            i = 2131366877;
                            View viewA = H5.b.a(view, 2131366877);
                            if (viewA != null) {
                                i = 2131367231;
                                HorizontalScrollView horizontalScrollView = (HorizontalScrollView) H5.b.a(view, 2131367231);
                                if (horizontalScrollView != null) {
                                    return new W(protectionLayout, tdEmptyView, fragmentContainerViewA, protectionLayout, tdChip, tdChip2, plusSwipeRefreshLayoutA, viewA, horizontalScrollView);
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static W c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static W d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558504, viewGroup, false);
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
