package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: LayoutLocationAgreementItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class I8 implements H5.a {
    public final ConstraintLayout a;
    public final TextView b;
    public final TextView c;

    public I8(ConstraintLayout constraintLayout, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = textView;
        this.c = textView2;
    }

    public static I8 a(View view) {
        int i = 2131367543;
        TextView textView = (TextView) H5.b.a(view, 2131367543);
        if (textView != null) {
            i = 2131367570;
            TextView textView2 = (TextView) H5.b.a(view, 2131367570);
            if (textView2 != null) {
                return new I8((ConstraintLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static I8 c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static I8 d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560282, viewGroup, false);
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
