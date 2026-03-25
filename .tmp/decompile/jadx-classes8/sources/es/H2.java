package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.emptyview.TdEmptyView;
import com.kakao.talk.web.EasyWebLayout;

/* JADX INFO: compiled from: ContentMiniGameWebBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H2 implements H5.a {
    public final ConstraintLayout a;
    public final TdEmptyView b;
    public final EasyWebLayout c;

    public H2(ConstraintLayout constraintLayout, TdEmptyView tdEmptyView, EasyWebLayout easyWebLayout) {
        this.a = constraintLayout;
        this.b = tdEmptyView;
        this.c = easyWebLayout;
    }

    public static H2 a(View view) {
        int i = 2131363504;
        TdEmptyView tdEmptyView = (TdEmptyView) H5.b.a(view, 2131363504);
        if (tdEmptyView != null) {
            i = 2131365299;
            EasyWebLayout easyWebLayoutA = H5.b.a(view, 2131365299);
            if (easyWebLayoutA != null) {
                return new H2((ConstraintLayout) view, tdEmptyView, easyWebLayoutA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static H2 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static H2 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559306, viewGroup, false);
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
