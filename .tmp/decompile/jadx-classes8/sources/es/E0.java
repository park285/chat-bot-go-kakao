package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: AuthenticatorDebugViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class E0 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;
    public final TextView d;

    public E0(ConstraintLayout constraintLayout, TextView textView, TextView textView2, TextView textView3) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
        this.d = textView3;
    }

    public static E0 a(View view) {
        int i = 2131363149;
        TextView textView = (TextView) H5.b.a(view, 2131363149);
        if (textView != null) {
            i = 2131363898;
            TextView textView2 = (TextView) H5.b.a(view, 2131363898);
            if (textView2 != null) {
                i = 2131365780;
                TextView textView3 = (TextView) H5.b.a(view, 2131365780);
                if (textView3 != null) {
                    return new E0((ConstraintLayout) view, textView, textView2, textView3);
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
