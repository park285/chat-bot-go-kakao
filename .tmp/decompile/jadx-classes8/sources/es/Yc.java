package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: PlusFriendVisualizationInputEnumFieldItemBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Yc implements H5.a {
    public final ConstraintLayout a;
    public final AppCompatSpinner b;
    public final TextView c;

    public Yc(ConstraintLayout constraintLayout, AppCompatSpinner appCompatSpinner, TextView textView) {
        this.a = constraintLayout;
        this.b = appCompatSpinner;
        this.c = textView;
    }

    public static Yc a(View view) {
        int i = 2131366645;
        AppCompatSpinner appCompatSpinnerA = H5.b.a(view, 2131366645);
        if (appCompatSpinnerA != null) {
            i = 2131367379;
            TextView textView = (TextView) H5.b.a(view, 2131367379);
            if (textView != null) {
                return new Yc((ConstraintLayout) view, appCompatSpinnerA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Yc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560754, viewGroup, false);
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
