package es;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;

/* JADX INFO: compiled from: PlusFriendPlayerNetworkAlertViewBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Gc implements H5.a {
    public final ConstraintLayout a;
    public final ConstraintLayout b;
    public final View c;
    public final Guideline d;
    public final TextView e;

    public Gc(ConstraintLayout constraintLayout, ConstraintLayout constraintLayout2, View view, Guideline guideline, TextView textView) {
        this.a = constraintLayout;
        this.b = constraintLayout2;
        this.c = view;
        this.d = guideline;
        this.e = textView;
    }

    public static Gc a(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view;
        int i = 2131364046;
        View viewA = H5.b.a(view, 2131364046);
        if (viewA != null) {
            i = 2131364085;
            Guideline guidelineA = H5.b.a(view, 2131364085);
            if (guidelineA != null) {
                i = 2131367303;
                TextView textView = (TextView) H5.b.a(view, 2131367303);
                if (textView != null) {
                    return new Gc(constraintLayout, constraintLayout, viewA, guidelineA, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i)));
    }

    public static Gc c(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z) {
        View viewInflate = layoutInflater.inflate(2131560722, viewGroup, false);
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
