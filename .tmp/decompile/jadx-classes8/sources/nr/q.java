package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutTdDialogButtonsBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class q implements H5.a {
    public final ConstraintLayout a;
    public final Button b;
    public final Button c;
    public final Button d;
    public final LinearLayout e;

    public q(ConstraintLayout constraintLayout, Button button, Button button2, Button button3, LinearLayout linearLayout) {
        this.a = constraintLayout;
        this.b = button;
        this.c = button2;
        this.d = button3;
        this.e = linearLayout;
    }

    public static q a(View view) {
        int i = S2.m.o;
        Button button = (Button) H5.b.a(view, i);
        if (button != null) {
            i = S2.m.p;
            Button button2 = (Button) H5.b.a(view, i);
            if (button2 != null) {
                i = S2.m.q;
                Button button3 = (Button) H5.b.a(view, i);
                if (button3 != null) {
                    i = S2.m.J;
                    LinearLayout linearLayout = (LinearLayout) H5.b.a(view, i);
                    if (linearLayout != null) {
                        return new q((ConstraintLayout) view, button, button2, button3, linearLayout);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static q c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.s, viewGroup, false);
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
