package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.core.ui.widget.topshadow.TopShadow;

/* JADX INFO: compiled from: PlusFriendActivityManageHistoryBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Nb implements H5.a {
    public final ProtectionLayout a;
    public final TdEmptyView b;
    public final RecyclerView c;
    public final TopShadow d;

    public Nb(ProtectionLayout protectionLayout, TdEmptyView tdEmptyView, RecyclerView recyclerView, TopShadow topShadow) {
        this.a = protectionLayout;
        this.b = tdEmptyView;
        this.c = recyclerView;
        this.d = topShadow;
    }

    public static Nb a(View view) {
        int i = 2131363469;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            i = 2131366282;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366282);
            if (recyclerViewA != null) {
                i = 2131367240;
                TopShadow topShadow = (TopShadow) H5.b.a(view, 2131367240);
                if (topShadow != null) {
                    return new Nb((ProtectionLayout) view, tdEmptyView, recyclerViewA, topShadow);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Nb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Nb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560656, viewGroup, false);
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
