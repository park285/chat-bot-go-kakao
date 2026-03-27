package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.cardview.widget.CardView;

/* JADX INFO: compiled from: DialogAddedCompletePlusfriendBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class S2 implements H5.a {
    public final CardView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public S2(CardView cardView, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        this.a = cardView;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
        this.e = textView4;
    }

    public static S2 a(View view) {
        int i = 2131362451;
        TextView textView = (TextView) H5.b.a(view, 2131362451);
        if (textView != null) {
            i = 2131367300;
            TextView textView2 = (TextView) H5.b.a(view, 2131367300);
            if (textView2 != null) {
                i = 2131367356;
                TextView textView3 = (TextView) H5.b.a(view, 2131367356);
                if (textView3 != null) {
                    i = 2131367400;
                    TextView textView4 = (TextView) H5.b.a(view, 2131367400);
                    if (textView4 != null) {
                        return new S2((CardView) view, textView, textView2, textView3, textView4);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static S2 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559346, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public CardView getRoot() {
        return this.a;
    }
}
