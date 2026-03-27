package nr;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* JADX INFO: renamed from: nr.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: DialogProgressViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C3007e implements H5.a {
    public final ConstraintLayout a;
    public final LinearProgressIndicator b;
    public final TextView c;

    public C3007e(ConstraintLayout constraintLayout, LinearProgressIndicator linearProgressIndicator, TextView textView) {
        this.a = constraintLayout;
        this.b = linearProgressIndicator;
        this.c = textView;
    }

    public static C3007e a(View view) {
        int i = S2.m.v0;
        LinearProgressIndicator linearProgressIndicatorA = H5.b.a(view, i);
        if (linearProgressIndicatorA != null) {
            i = S2.m.y1;
            TextView textView = (TextView) H5.b.a(view, i);
            if (textView != null) {
                return new C3007e((ConstraintLayout) view, linearProgressIndicatorA, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C3007e c(LayoutInflater layoutInflater) {
        return d(layoutInflater, null, false);
    }

    public static C3007e d(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(S2.n.g, viewGroup, false);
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
