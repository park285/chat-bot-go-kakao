package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.q5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FriendFeedChipSuggestBirthdayFriendListViewHolderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2342q5 implements H5.a {
    public final LinearLayout a;
    public final RecyclerView b;

    public C2342q5(LinearLayout linearLayout, RecyclerView recyclerView) {
        this.a = linearLayout;
        this.b = recyclerView;
    }

    public static C2342q5 a(View view) {
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            return new C2342q5((LinearLayout) view, recyclerViewA);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(2131366152)));
    }

    public static C2342q5 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559545, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public LinearLayout getRoot() {
        return this.a;
    }
}
