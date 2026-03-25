package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: compiled from: ItemFriendManageSearchEmptyResultBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U6 implements H5.a {
    public final FrameLayout a;
    public final TdEmptyView b;

    public U6(FrameLayout frameLayout, TdEmptyView tdEmptyView) {
        this.a = frameLayout;
        this.b = tdEmptyView;
    }

    public static U6 a(View view) {
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131366947);
        if (tdEmptyView != null) {
            return new U6((FrameLayout) view, tdEmptyView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366947)));
    }

    public static U6 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559980, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public FrameLayout getRoot() {
        return this.a;
    }
}
