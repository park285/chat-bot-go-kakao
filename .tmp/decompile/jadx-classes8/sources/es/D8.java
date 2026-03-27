package es;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutForDdayType19Binding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class D8 implements H5.a {
    public final ConstraintLayout a;
    public final LinearLayout b;
    public final TextView c;
    public final ConstraintLayout d;

    public D8(ConstraintLayout constraintLayout, LinearLayout linearLayout, TextView textView, ConstraintLayout constraintLayout2) {
        this.a = constraintLayout;
        this.b = linearLayout;
        this.c = textView;
        this.d = constraintLayout2;
    }

    public static D8 a(View view) {
        int i = 2131363133;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131363133);
        if (linearLayout != null) {
            i = 2131367349;
            TextView textView = (TextView) H5.b.a(view, 2131367349);
            if (textView != null) {
                ConstraintLayout constraintLayout = (ConstraintLayout) view;
                return new D8(constraintLayout, linearLayout, textView, constraintLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public ConstraintLayout getRoot() {
        return this.a;
    }
}
