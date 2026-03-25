package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.kakao.talk.core.ui.widget.TdSquareButton;

/* JADX INFO: compiled from: PlusFriendTemplateVisualizationFragmentBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Vc implements H5.a {
    public final ConstraintLayout a;
    public final TdSquareButton b;
    public final TdSquareButton c;
    public final ConstraintLayout d;
    public final RecyclerView e;
    public final RecyclerView f;

    public Vc(ConstraintLayout constraintLayout, TdSquareButton tdSquareButton, TdSquareButton tdSquareButton2, ConstraintLayout constraintLayout2, RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.a = constraintLayout;
        this.b = tdSquareButton;
        this.c = tdSquareButton2;
        this.d = constraintLayout2;
        this.e = recyclerView;
        this.f = recyclerView2;
    }

    public static Vc a(View view) {
        int i = 2131362393;
        TdSquareButton tdSquareButton = (TdSquareButton) H5.b.a(view, 2131362393);
        if (tdSquareButton != null) {
            i = 2131362468;
            TdSquareButton tdSquareButton2 = (TdSquareButton) H5.b.a(view, 2131362468);
            if (tdSquareButton2 != null) {
                i = 2131362832;
                ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362832);
                if (constraintLayoutA != null) {
                    i = 2131366296;
                    RecyclerView recyclerViewA = H5.b.a(view, 2131366296);
                    if (recyclerViewA != null) {
                        i = 2131366300;
                        RecyclerView recyclerViewA2 = H5.b.a(view, 2131366300);
                        if (recyclerViewA2 != null) {
                            return new Vc((ConstraintLayout) view, tdSquareButton, tdSquareButton2, constraintLayoutA, recyclerViewA, recyclerViewA2);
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
