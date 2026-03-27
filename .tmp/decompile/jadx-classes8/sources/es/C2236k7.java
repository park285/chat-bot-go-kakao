package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: renamed from: es.k7, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemProfileReactionPollBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2236k7 implements H5.a {
    public final RelativeLayout a;
    public final ConstraintLayout b;
    public final TextView c;
    public final RecyclerView d;

    public C2236k7(RelativeLayout relativeLayout, ConstraintLayout constraintLayout, TextView textView, RecyclerView recyclerView) {
        this.a = relativeLayout;
        this.b = constraintLayout;
        this.c = textView;
        this.d = recyclerView;
    }

    public static C2236k7 a(View view) {
        int i = 2131363451;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131363451);
        if (constraintLayoutA != null) {
            i = 2131366059;
            TextView textView = (TextView) H5.b.a(view, 2131366059);
            if (textView != null) {
                i = 2131366119;
                RecyclerView recyclerViewA = H5.b.a(view, 2131366119);
                if (recyclerViewA != null) {
                    return new C2236k7((RelativeLayout) view, constraintLayoutA, textView, recyclerViewA);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2236k7 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560007, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RelativeLayout getRoot() {
        return this.a;
    }
}
