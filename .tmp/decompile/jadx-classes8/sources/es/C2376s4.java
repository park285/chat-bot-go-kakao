package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;

/* JADX INFO: renamed from: es.s4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: FragmentKeyboardToolbarFeedbackBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class C2376s4 implements H5.a {
    public final NestedScrollView a;
    public final LinearLayout b;
    public final LinearLayout c;
    public final TextView d;

    public C2376s4(NestedScrollView nestedScrollView, LinearLayout linearLayout, LinearLayout linearLayout2, TextView textView) {
        this.a = nestedScrollView;
        this.b = linearLayout;
        this.c = linearLayout2;
        this.d = textView;
    }

    public static C2376s4 a(View view) {
        int i = 2131362417;
        LinearLayout linearLayout = (LinearLayout) H5.b.a(view, 2131362417);
        if (linearLayout != null) {
            i = 2131362418;
            LinearLayout linearLayout2 = (LinearLayout) H5.b.a(view, 2131362418);
            if (linearLayout2 != null) {
                i = 2131363625;
                TextView textView = (TextView) H5.b.a(view, 2131363625);
                if (textView != null) {
                    return new C2376s4((NestedScrollView) view, linearLayout, linearLayout2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static C2376s4 c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131559483, viewGroup, false);
        if (z) {
            viewGroup.addView(viewInflate);
        }
        return a(viewInflate);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public NestedScrollView getRoot() {
        return this.a;
    }
}
