package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: renamed from: es.h1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: ChatBotListSectionBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2177h1 implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final TextView c;

    public C2177h1(ConstraintLayout constraintLayout, View view, TextView textView) {
        this.a = constraintLayout;
        this.b = view;
        this.c = textView;
    }

    public static C2177h1 a(View view) {
        int i = 2131363264;
        View viewA = H5.b.a(view, 2131363264);
        if (viewA != null) {
            i = 2131367154;
            TextView textView = (TextView) H5.b.a(view, 2131367154);
            if (textView != null) {
                return new C2177h1((ConstraintLayout) view, viewA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2177h1 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131558817, viewGroup, false);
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
