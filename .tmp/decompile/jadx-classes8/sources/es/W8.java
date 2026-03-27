package es;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: LayoutProfileActionListContainerBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class W8 implements H5.a {
    public final RecyclerView a;

    public W8(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public static W8 a(View view) {
        if (view != null) {
            return new W8((RecyclerView) view);
        }
        throw new NullPointerException("rootView");
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RecyclerView getRoot() {
        return this.a;
    }
}
