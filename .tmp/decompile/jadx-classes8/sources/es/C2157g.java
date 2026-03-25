package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdAppBar;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ActivityChatBotManagingBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2157g implements H5.a {
    public final ProtectionLayout a;
    public final RecyclerView b;
    public final LinearLayout c;
    public final TdEmptyView d;
    public final ProtectionLayout e;
    public final TdEmptyView f;
    public final TdAppBar g;

    public C2157g(ProtectionLayout protectionLayout, RecyclerView recyclerView, LinearLayout linearLayout, TdEmptyView tdEmptyView, ProtectionLayout protectionLayout2, TdEmptyView tdEmptyView2, TdAppBar tdAppBar) {
        this.a = protectionLayout;
        this.b = recyclerView;
        this.c = linearLayout;
        this.d = tdEmptyView;
        this.e = protectionLayout2;
        this.f = tdEmptyView2;
        this.g = tdAppBar;
    }

    public static C2157g a(View view) {
        int i = 2131362630;
        RecyclerView recyclerViewA = H5.b.a(view, 2131362630);
        if (recyclerViewA != null) {
            i = 2131362670;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362670);
            if (linearLayout != null) {
                i = 2131364464;
                TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131364464);
                if (tdEmptyView != null) {
                    ProtectionLayout protectionLayout = (ProtectionLayout) view;
                    i = 2131366165;
                    TdEmptyView tdEmptyView2 = (TdEmptyView) H5.b.a(view, 2131366165);
                    if (tdEmptyView2 != null) {
                        i = 2131367184;
                        TdAppBar tdAppBar = (TdAppBar) H5.b.a(view, 2131367184);
                        if (tdAppBar != null) {
                            return new C2157g(protectionLayout, recyclerViewA, linearLayout, tdEmptyView, protectionLayout, tdEmptyView2, tdAppBar);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2157g c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C2157g d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558442, viewGroup, false);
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
