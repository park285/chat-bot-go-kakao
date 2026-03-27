package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;

/* JADX INFO: renamed from: es.q3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: EmptySearchResultForPickerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2340q3 implements H5.a {
    public final ConstraintLayout a;
    public final TdEmptyView b;

    public C2340q3(ConstraintLayout constraintLayout, TdEmptyView tdEmptyView) {
        this.a = constraintLayout;
        this.b = tdEmptyView;
    }

    public static C2340q3 a(View view) {
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363469);
        if (tdEmptyView != null) {
            return new C2340q3((ConstraintLayout) view, tdEmptyView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131363469)));
    }

    public static C2340q3 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559400, viewGroup, false);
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
