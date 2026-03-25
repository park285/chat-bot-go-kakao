package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: compiled from: LayoutPlusCouponListEmptyBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class T8 implements H5.a {
    public final ConstraintLayout a;
    public final TdEmptyView b;

    public T8(ConstraintLayout constraintLayout, TdEmptyView tdEmptyView) {
        this.a = constraintLayout;
        this.b = tdEmptyView;
    }

    public static T8 a(View view) {
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            return new T8((ConstraintLayout) view, tdEmptyView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363469)));
    }

    public static T8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static T8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560298, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
