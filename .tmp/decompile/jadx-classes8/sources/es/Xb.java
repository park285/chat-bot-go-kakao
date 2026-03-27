package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: PlusFriendCardVisualizationFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Xb implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final TdSquareButton c;
    public final TdSquareButton d;
    public final ConstraintLayout e;
    public final RecyclerView f;

    public Xb(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, TdSquareButton tdSquareButton3, ConstraintLayout constraintLayout2, RecyclerView recyclerView) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = tdSquareButton2;
        this.d = tdSquareButton3;
        this.e = constraintLayout2;
        this.f = recyclerView;
    }

    public static Xb a(View view) {
        int i = 2131362369;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362369);
        if (tdSquareButton != null) {
            i = 2131362413;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131362413);
            if (tdSquareButton2 != null) {
                i = 2131362489;
                TdSquareButton tdSquareButton3 = (TdSquareButton) H5.b.a(view, 2131362489);
                if (tdSquareButton3 != null) {
                    i = 2131362832;
                    ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362832);
                    if (constraintLayoutA != null) {
                        i = 2131366284;
                        RecyclerView recyclerViewA = H5.b.a(view, 2131366284);
                        if (recyclerViewA != null) {
                            return new Xb((ConstraintLayout) view, tdSquareButton, tdSquareButton2, tdSquareButton3, constraintLayoutA, recyclerViewA);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
