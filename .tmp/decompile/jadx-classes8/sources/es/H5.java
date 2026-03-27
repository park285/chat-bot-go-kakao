package es;

import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: FriendFeedLayoutTagAreaBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class H5 implements H5.a {
    public final LinearLayout a;
    public final LinearLayout b;
    public final RecyclerView c;

    public H5(LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView) {
        this.a = linearLayout;
        this.b = linearLayout2;
        this.c = recyclerView;
    }

    public static H5 a(View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366893);
        if (recyclerViewA != null) {
            return new H5(linearLayout, linearLayout, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366893)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
