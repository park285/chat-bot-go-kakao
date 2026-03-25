package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.bf, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ProfileSearchSettingsHeaderItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2083bf implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final TextView c;
    public final TextView d;

    public C2083bf(ConstraintLayout constraintLayout, View view, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = view;
        this.c = textView;
        this.d = textView2;
    }

    public static C2083bf a(View view) {
        int i = 2131364117;
        View viewA = H5.b.a(view, 2131364117);
        if (viewA != null) {
            i = 2131364119;
            TextView textView = (TextView) H5.b.a(view, 2131364119);
            if (textView != null) {
                i = 2131364120;
                TextView textView2 = (TextView) H5.b.a(view, 2131364120);
                if (textView2 != null) {
                    return new C2083bf((ConstraintLayout) view, viewA, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2083bf c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560895, viewGroup, false);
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
