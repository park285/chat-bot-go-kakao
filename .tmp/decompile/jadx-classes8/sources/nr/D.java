package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.RoundedConstraintLayout;

/* JADX INFO: compiled from: TdPopupWindowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D implements H5.a {
    public final RoundedConstraintLayout a;
    public final LinearLayout b;
    public final LinearLayout c;
    public final RecyclerView d;

    public D(RoundedConstraintLayout roundedConstraintLayout, LinearLayout linearLayout, LinearLayout linearLayout2, RecyclerView recyclerView) {
        this.a = roundedConstraintLayout;
        this.b = linearLayout;
        this.c = linearLayout2;
        this.d = recyclerView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static D a(View view) {
        RecyclerView recyclerViewA;
        int i = S2.m.h;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
        if (linearLayout != null) {
            i = S2.m.C;
            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, i);
            if (linearLayout2 != null && (recyclerViewA = H5.b.a(view, (i = S2.m.B0))) != null) {
                return new D((RoundedConstraintLayout) view, linearLayout, linearLayout2, recyclerViewA);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static D c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.F, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public RoundedConstraintLayout getRoot() {
        return this.a;
    }
}
