package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: PlusFriendActivityStoreLinkBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Tb implements H5.a {
    public final NestedScrollView a;
    public final RecyclerView b;
    public final LinearLayout c;
    public final TextView d;

    public Tb(NestedScrollView nestedScrollView, RecyclerView recyclerView, LinearLayout linearLayout, TextView textView) {
        this.a = nestedScrollView;
        this.b = recyclerView;
        this.c = linearLayout;
        this.d = textView;
    }

    public static Tb a(View view) {
        int i = 2131366152;
        RecyclerView recyclerViewA = H5.b.a(view, 2131366152);
        if (recyclerViewA != null) {
            i = 2131366773;
            LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131366773);
            if (linearLayout != null) {
                i = 2131366776;
                TextView textView = (TextView) H5.b.a(view, 2131366776);
                if (textView != null) {
                    return new Tb((NestedScrollView) view, recyclerViewA, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Tb c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static Tb d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560662, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NestedScrollView getRoot() {
        return this.a;
    }
}
