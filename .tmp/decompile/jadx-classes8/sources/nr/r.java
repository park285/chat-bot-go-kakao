package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;

/* JADX INFO: compiled from: LayoutTdDialogButtonsVerticalBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class r implements H5.a {
    public final LinearLayout a;
    public final Button b;
    public final Button c;
    public final Button d;

    public r(LinearLayout linearLayout, Button button, Button button2, Button button3) {
        this.a = linearLayout;
        this.b = button;
        this.c = button2;
        this.d = button3;
    }

    public static r a(View view) {
        int i = S2.m.o;
        Button button = (Button) H5.b.a(view, i);
        if (button != null) {
            i = S2.m.p;
            Button button2 = (Button) H5.b.a(view, i);
            if (button2 != null) {
                i = S2.m.q;
                Button button3 = (Button) H5.b.a(view, i);
                if (button3 != null) {
                    return new r((LinearLayout) view, button, button2, button3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static r c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.t, viewGroup, false);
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
