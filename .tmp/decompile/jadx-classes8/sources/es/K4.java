package es;

import android.view.View;
import androidx.core.view.insets.ProtectionLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: compiled from: FragmentProfileBookmarkPageBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class K4 implements H5.a {
    public final ProtectionLayout a;
    public final TdEmptyView b;
    public final TdCircleProgressIndicator c;
    public final RecyclerView d;

    public K4(ProtectionLayout protectionLayout, TdEmptyView tdEmptyView, TdCircleProgressIndicator tdCircleProgressIndicator, RecyclerView recyclerView) {
        this.a = protectionLayout;
        this.b = tdEmptyView;
        this.c = tdCircleProgressIndicator;
        this.d = recyclerView;
    }

    public static K4 a(View view) {
        int i = 2131363469;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            i = 2131366047;
            TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131366047);
            if (tdCircleProgressIndicator != null) {
                i = 2131366152;
                RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
                if (recyclerViewA != null) {
                    return new K4((ProtectionLayout) view, tdEmptyView, tdCircleProgressIndicator, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ProtectionLayout getRoot() {
        return this.a;
    }
}
