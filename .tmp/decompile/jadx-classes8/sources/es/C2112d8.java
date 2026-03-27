package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.d8, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ItemViewChatToolMediaHeaderBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2112d8 implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final TextView c;
    public final TextView d;
    public final TextView e;

    public C2112d8(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = textView;
        this.d = textView2;
        this.e = textView3;
    }

    public static C2112d8 a(View view) {
        int i = 2131362476;
        ConstraintLayout constraintLayoutA = H5.b.a(view, 2131362476);
        if (constraintLayoutA != null) {
            i = 2131367463;
            TextView textView = (TextView) H5.b.a(view, 2131367463);
            if (textView != null) {
                i = 2131367465;
                TextView textView2 = (TextView) H5.b.a(view, 2131367465);
                if (textView2 != null) {
                    i = 2131367504;
                    TextView textView3 = (TextView) H5.b.a(view, 2131367504);
                    if (textView3 != null) {
                        return new C2112d8((ConstraintLayout) view, constraintLayoutA, textView, textView2, textView3);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2112d8 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560082, viewGroup, false);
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
