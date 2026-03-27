package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.theme.widget.ThemeLinearLayout;

/* JADX INFO: compiled from: FragmentPlusFriendUnpublishedPostListBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H4 implements H5.a {
    public final ThemeLinearLayout a;
    public final TdEmptyView b;
    public final RecyclerView c;

    public H4(ThemeLinearLayout themeLinearLayout, TdEmptyView tdEmptyView, RecyclerView recyclerView) {
        this.a = themeLinearLayout;
        this.b = tdEmptyView;
        this.c = recyclerView;
    }

    public static H4 a(View view) {
        int i = 2131363469;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            i = 2131366152;
            RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
            if (recyclerViewA != null) {
                return new H4((ThemeLinearLayout) view, tdEmptyView, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static H4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559502, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ThemeLinearLayout getRoot() {
        return this.a;
    }
}
