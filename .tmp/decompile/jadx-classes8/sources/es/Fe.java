package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdSwipeRefreshLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: ProfileFeedFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Fe implements H5.a {
    public final ProtectionLayout a;
    public final TopShadow b;
    public final TdEmptyView c;
    public final ProtectionLayout d;
    public final TdSwipeRefreshLayout e;
    public final RecyclerView f;

    public Fe(ProtectionLayout protectionLayout, TopShadow topShadow, TdEmptyView tdEmptyView, ProtectionLayout protectionLayout2, TdSwipeRefreshLayout tdSwipeRefreshLayout, RecyclerView recyclerView) {
        this.a = protectionLayout;
        this.b = topShadow;
        this.c = tdEmptyView;
        this.d = protectionLayout2;
        this.e = tdSwipeRefreshLayout;
        this.f = recyclerView;
    }

    public static Fe a(View view) {
        int i = 2131361897;
        TopShadow topShadow = (TopShadow) H5.b.a(view, 2131361897);
        if (topShadow != null) {
            i = 2131363469;
            TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
            if (tdEmptyView != null) {
                ProtectionLayout protectionLayout = (ProtectionLayout) view;
                i = 2131366053;
                TdSwipeRefreshLayout tdSwipeRefreshLayout = (TdSwipeRefreshLayout) H5.b.a(view, 2131366053);
                if (tdSwipeRefreshLayout != null) {
                    i = 2131366150;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366150);
                    if (recyclerViewA != null) {
                        return new Fe(protectionLayout, topShadow, tdEmptyView, protectionLayout, tdSwipeRefreshLayout, recyclerViewA);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Fe c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560870, viewGroup, false);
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
