package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.kakao.talk.widget.SquareFrameLayout;

/* JADX INFO: compiled from: PlusFriendReportItemImageAddButtonBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Lc implements H5.a {
    public final SquareFrameLayout a;

    public Lc(SquareFrameLayout squareFrameLayout) {
        this.a = squareFrameLayout;
    }

    public static Lc a(View view) {
        if (view != null) {
            return new Lc((SquareFrameLayout) view);
        }
        throw new NullPointerException("rootView");
    }

    public static Lc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560741, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public SquareFrameLayout getRoot() {
        return this.a;
    }
}
