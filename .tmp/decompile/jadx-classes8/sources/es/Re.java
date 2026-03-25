package es;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;

/* JADX INFO: compiled from: ProfileHomeDummyPostRowBinding.java */
/* JADX INFO: loaded from: /home/kapu/gemini/chat-bot-go-kakao/.tools/dex/classes8.dex */
public final class Re implements H5.a {
    public final ConstraintLayout a;
    public final View b;
    public final View c;
    public final View d;

    public Re(ConstraintLayout constraintLayout, View view, View view2, View view3) {
        this.a = constraintLayout;
        this.b = view;
        this.c = view2;
        this.d = view3;
    }

    public static Re a(View view) {
        int i = 2131363325;
        View viewA = H5.b.a(view, 2131363325);
        if (viewA != null) {
            i = 2131363326;
            View viewA2 = H5.b.a(view, 2131363326);
            if (viewA2 != null) {
                i = 2131363327;
                View viewA3 = H5.b.a(view, 2131363327);
                if (viewA3 != null) {
                    return new Re((ConstraintLayout) view, viewA, viewA2, viewA3);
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
