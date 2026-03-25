package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.insets.ProtectionLayout;
import androidx.fragment.app.FragmentContainerView;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.plusfriend.view.TchCardSystemToolbar;
import com.kakao.talk.widget.PlusSwipeRefreshLayout;

/* JADX INFO: compiled from: ActivityTchCouponArchiveBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class V implements H5.a {
    public final ProtectionLayout a;
    public final TdEmptyView b;
    public final FragmentContainerView c;
    public final ConstraintLayout d;
    public final PlusSwipeRefreshLayout e;
    public final TchCardSystemToolbar f;

    public V(ProtectionLayout protectionLayout, TdEmptyView tdEmptyView, FragmentContainerView fragmentContainerView, ConstraintLayout constraintLayout, PlusSwipeRefreshLayout plusSwipeRefreshLayout, TchCardSystemToolbar tchCardSystemToolbar) {
        this.a = protectionLayout;
        this.b = tdEmptyView;
        this.c = fragmentContainerView;
        this.d = constraintLayout;
        this.e = plusSwipeRefreshLayout;
        this.f = tchCardSystemToolbar;
    }

    public static V a(View view) {
        int i = 2131363511;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363511);
        if (tdEmptyView != null) {
            i = 2131363959;
            FragmentContainerView fragmentContainerViewA = H5.b.a(view, 2131363959);
            if (fragmentContainerViewA != null) {
                i = 2131365161;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131365161);
                if (constraintLayoutA != null) {
                    i = 2131366859;
                    PlusSwipeRefreshLayout plusSwipeRefreshLayoutA = H5.b.a(view, 2131366859);
                    if (plusSwipeRefreshLayoutA != null) {
                        i = 2131367184;
                        TchCardSystemToolbar tchCardSystemToolbarA = H5.b.a(view, 2131367184);
                        if (tchCardSystemToolbarA != null) {
                            return new V((ProtectionLayout) view, tdEmptyView, fragmentContainerViewA, constraintLayoutA, plusSwipeRefreshLayoutA, tchCardSystemToolbarA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static V c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static V d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558503, viewGroup, false);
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
