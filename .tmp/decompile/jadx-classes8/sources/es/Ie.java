package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.kakao.talk.core.ui.widget.TdCircleProgressIndicator;

/* JADX INFO: compiled from: ProfileFeedLoadingItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Ie implements H5.a {
    public final ConstraintLayout a;
    public final TdCircleProgressIndicator b;

    public Ie(ConstraintLayout constraintLayout, TdCircleProgressIndicator tdCircleProgressIndicator) {
        this.a = constraintLayout;
        this.b = tdCircleProgressIndicator;
    }

    public static Ie a(View view) {
        TdCircleProgressIndicator tdCircleProgressIndicator = (TdCircleProgressIndicator) H5.b.a(view, 2131366047);
        if (tdCircleProgressIndicator != null) {
            return new Ie((ConstraintLayout) view, tdCircleProgressIndicator);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366047)));
    }

    public static Ie c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560873, viewGroup, false);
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
