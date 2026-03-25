package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.widget.PlusSwipeRefreshLayout;

/* JADX INFO: compiled from: FragmentTchCouponCollectionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class U4 implements H5.a {
    public final ConstraintLayout a;
    public final TdEmptyView b;
    public final FragmentContainerView c;
    public final PlusSwipeRefreshLayout d;

    public U4(ConstraintLayout constraintLayout, TdEmptyView tdEmptyView, FragmentContainerView fragmentContainerView, PlusSwipeRefreshLayout plusSwipeRefreshLayout) {
        this.a = constraintLayout;
        this.b = tdEmptyView;
        this.c = fragmentContainerView;
        this.d = plusSwipeRefreshLayout;
    }

    public static U4 a(View view) {
        int i = 2131363511;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363511);
        if (tdEmptyView != null) {
            i = 2131363959;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363959);
            if (fragmentContainerViewA != null) {
                i = 2131366859;
                PlusSwipeRefreshLayout plusSwipeRefreshLayoutA = H5.b.a(view, 2131366859);
                if (plusSwipeRefreshLayoutA != null) {
                    return new U4((ConstraintLayout) view, tdEmptyView, fragmentContainerViewA, plusSwipeRefreshLayoutA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
