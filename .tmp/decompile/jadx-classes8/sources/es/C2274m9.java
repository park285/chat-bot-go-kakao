package es;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: renamed from: es.m9, reason: case insensitive filesystem */
/* JADX INFO: compiled from: LayoutVerificationGuideItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2274m9 implements H5.a {
    public final ConstraintLayout a;
    public final Guideline b;
    public final TextView c;
    public final TextView d;

    public C2274m9(ConstraintLayout constraintLayout, Guideline guideline, TextView textView, TextView textView2) {
        this.a = constraintLayout;
        this.b = guideline;
        this.c = textView;
        this.d = textView2;
    }

    public static C2274m9 a(View view) {
        int i = 2131364085;
        Guideline guidelineA = H5.b.a(view, 2131364085);
        if (guidelineA != null) {
            i = 2131367403;
            TextView textView = (TextView) H5.b.a(view, 2131367403);
            if (textView != null) {
                i = 2131367459;
                TextView textView2 = (TextView) H5.b.a(view, 2131367459);
                if (textView2 != null) {
                    return new C2274m9((ConstraintLayout) view, guidelineA, textView, textView2);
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
